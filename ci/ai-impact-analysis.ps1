<#
  Fase 9: analisis de impacto, seguridad y recomendacion de pruebas con un agente IA
  en modo headless (sin interfaz). El agente solo recibe texto por la entrada estandar:
  no se le permite ejecutar herramientas ni modificar el repositorio.

  Contexto enviado: lista de cambios y diff desde el ultimo build correcto (limitado),
  inventario de tests y resumen de resultados (JaCoCo, PIT, Newman, Playwright).
  La clave del proveedor llega en AI_API_KEY desde una credencial de Jenkins; nunca se imprime.
#>
param(
    [ValidateSet('gemini', 'claude')] [string] $Agent = 'gemini',
    [int] $MaxDiffChars = 120000,
    # Commit, tag o rama base. Vacio: ultimo build correcto (o commit anterior).
    [string] $BaseRef = ''
)
$ErrorActionPreference = 'Stop'
# PowerShell 5.1 envia y lee los procesos nativos en ASCII por defecto: forzar UTF-8.
$OutputEncoding = [System.Text.UTF8Encoding]::new($false)
[Console]::OutputEncoding = $OutputEncoding
$outDir = Join-Path $env:WORKSPACE 'reports\ai'
New-Item -ItemType Directory -Force $outDir | Out-Null

# 1. Rango de cambios: base indicada; si no, ultimo build correcto; si no, el commit anterior.
$base = $null
if ($BaseRef) {
    if ($BaseRef -notmatch '^[\w./-]+$') { throw "BaseRef no valido: $BaseRef" }
    $base = (git rev-parse --verify --quiet "$BaseRef^{commit}")
    if (-not $base) { throw "BaseRef '$BaseRef' no existe en el repositorio clonado." }
}
if (-not $base) { $base = $env:GIT_PREVIOUS_SUCCESSFUL_COMMIT }
if (-not $base) { $base = (git rev-parse HEAD~1 2>$null) }
if (-not $base) { $base = (git rev-list --max-parents=0 HEAD | Select-Object -First 1) }
$range = "$base..HEAD"
Write-Host "Rango analizado: $range"
$files = (git diff --name-status $range) -join "`n"
$diff = (git diff --unified=3 $range -- . ':(exclude)*.json' ':(exclude)docs/**') -join "`n"
if ($diff.Length -gt $MaxDiffChars) {
    $diff = $diff.Substring(0, $MaxDiffChars) + "`n[... diff truncado a $MaxDiffChars caracteres ...]"
}
$tests = (Get-ChildItem -Recurse src\test\java -Filter *.java | ForEach-Object { $_.BaseName }) -join ', '

# 2. Resumen de resultados del pipeline (solo cifras, sin secretos).
$summary = @()
if (Test-Path target\site\jacoco\jacoco.xml) {
    [xml]$j = Get-Content target\site\jacoco\jacoco.xml
    foreach ($c in $j.report.counter | Where-Object { $_.type -in 'LINE', 'BRANCH' }) {
        $total = [int]$c.missed + [int]$c.covered
        $summary += "JaCoCo $($c.type): $($c.covered)/$total"
    }
}
if (Test-Path target\pit-reports\mutations.xml) {
    [xml]$m = Get-Content target\pit-reports\mutations.xml
    $all = @($m.mutations.mutation)
    $killed = @($all | Where-Object { $_.status -in 'KILLED', 'TIMED_OUT' }).Count
    $survived = @($all | Where-Object { $_.status -eq 'SURVIVED' }).Count
    $noCov = @($all | Where-Object { $_.status -eq 'NO_COVERAGE' }).Count
    $summary += "PIT: $($all.Count) mutantes; $killed eliminados, $survived supervivientes (cubiertos por tests pero no detectados), $noCov sin cobertura (ningun test los ejecuta)"
    $summary += "Primeros supervivientes:"
    $survivors = $all | Where-Object { $_.status -eq 'SURVIVED' } | Select-Object -First 15 |
        ForEach-Object { "  - $($_.mutatedClass).$($_.mutatedMethod) linea $($_.lineNumber): $($_.description)" }
    $summary += $survivors
}
foreach ($r in 'newman-junit.xml', 'playwright-junit.xml') {
    $path = Join-Path 'tests\reports' $r
    if (Test-Path $path) {
        [xml]$x = Get-Content $path
        $root = if ($x.testsuites) { $x.testsuites } else { $x.testsuite }
        $summary += "$r : tests=$($root.tests) failures=$($root.failures) errors=$($root.errors)"
    }
}

$prompt = @"
Actua como Quality Engineer senior. Analiza los cambios del backend Spring PetClinic REST
(Java 21, Spring Boot 3.5, perfiles JDBC/JPA/Spring Data JPA, frontend Angular separado).
No inventes ficheros ni resultados: basate solo en el contexto. Si falta informacion, dilo.

Responde en espanol, en Markdown, con estas secciones:
1. Resumen del cambio.
2. Funcionalidades potencialmente afectadas.
3. Componentes con mas riesgo de regresion (tabla: componente, riesgo alto/medio/bajo, motivo).
4. Tests existentes que conviene volver a ejecutar (usa los nombres del inventario).
5. Tests nuevos recomendados (tabla: prueba, nivel unitario/API/E2E, prioridad P1-P3, riesgo cubierto).
6. Analisis de seguridad: riesgos observables en el diff y en la configuracion (autenticacion,
   validacion de entradas, CORS/CSRF, secretos, dependencias), indicando que es una revision
   estatica limitada y no una auditoria.
7. Interpretacion de los resultados del pipeline y mutantes supervivientes relevantes.

## Rango analizado
$range

## Ficheros cambiados
$files

## Inventario de tests
$tests

## Resultados del pipeline
$($summary -join "`n")

## Diff
$diff
"@

$promptFile = Join-Path $outDir 'prompt.md'
Set-Content -Path $promptFile -Value $prompt -Encoding utf8
$report = Join-Path $outDir 'ai-impact-analysis.md'

# 3. Invocacion headless. La clave se pasa por variable de entorno, no por argumentos.
#    Los avisos del agente (stderr) van a un log aparte: en PowerShell 5.1 una linea en
#    stderr de un proceso nativo se convierte en error y abortaria el script.
$agentLog = Join-Path $outDir 'agent-stderr.log'
$ErrorActionPreference = 'Continue'
switch ($Agent) {
    'gemini' {
        $env:GEMINI_API_KEY = $env:AI_API_KEY
        # Gemini CLI solo se ejecuta en headless dentro de carpetas de confianza. El workspace
        # es el checkout del propio pipeline y el modo plan es de solo lectura.
        $env:GEMINI_CLI_TRUST_WORKSPACE = 'true'
        $cli = Join-Path $env:AI_CLI_DIR 'gemini.cmd'
        Get-Content $promptFile -Raw | & $cli -p 'Sigue las instrucciones recibidas por la entrada estandar.' --approval-mode plan --output-format text 2> $agentLog |
            Set-Content -Path $report -Encoding utf8
    }
    'claude' {
        $env:ANTHROPIC_API_KEY = $env:AI_API_KEY
        $cli = Join-Path $env:AI_CLI_DIR 'claude.cmd'
        Get-Content $promptFile -Raw | & $cli -p --output-format text --disallowedTools 'Bash,Edit,Write' 2> $agentLog |
            Set-Content -Path $report -Encoding utf8
    }
}
$exitCode = $LASTEXITCODE
$ErrorActionPreference = 'Stop'
if ($exitCode -ne 0) {
    Get-Content $agentLog -Tail 20 -ErrorAction SilentlyContinue
    throw "El agente $Agent termino con codigo $exitCode."
}
if (-not (Test-Path $report) -or (Get-Item $report).Length -eq 0) { throw 'El agente no genero informe.' }
Write-Host "Informe IA generado: $report"
