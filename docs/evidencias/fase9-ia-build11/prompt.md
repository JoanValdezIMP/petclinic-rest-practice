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
3517691633b6ab0f4281cf86dc4fcf281f131bb5..HEAD

## Ficheros cambiados
M	.gitignore
A	Jenkinsfile
A	README
A	ci/ai-impact-analysis.ps1
A	ci/start-service.ps1
A	ci/stop-service.ps1
M	pom.xml
A	src/test/java/org/springframework/samples/petclinic/mapper/PetclinicMapperTests.java
A	src/test/java/org/springframework/samples/petclinic/model/OwnerBehaviorTests.java
A	src/test/java/org/springframework/samples/petclinic/model/PetBehaviorTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/advice/ExceptionControllerAdviceTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/controller/BindingErrorsResponseTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/controller/OwnerRestControllerUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/controller/PetRestControllerUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/controller/PetTypeRestControllerUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/controller/SpecialtyRestControllerUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/controller/VetRestControllerUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/rest/controller/VisitRestControllerUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/service/ClinicServiceDelegationUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/service/ClinicServiceUnitTests.java
A	src/test/java/org/springframework/samples/petclinic/service/UserServiceUnitTests.java
M	src/test/java/org/springframework/samples/petclinic/service/clinicService/AbstractClinicServiceTests.java
M	src/test/java/org/springframework/samples/petclinic/service/clinicService/ClinicServiceJdbcTests.java
A	src/test/java/org/springframework/samples/petclinic/util/CallMonitoringAspectTests.java
A	tests/.gitignore
A	tests/api/jenkins.postman_environment.json
A	tests/api/petclinic.postman_collection.json
A	tests/e2e/playwright.config.ts
A	tests/e2e/smoke.spec.ts
A	tests/package-lock.json
A	tests/package.json

## Inventario de tests
SpringConfigTests, PetclinicMapperTests, OwnerBehaviorTests, PetBehaviorTests, ValidatorTests, ExceptionControllerAdviceTests, BindingErrorsResponseTests, OwnerRestControllerUnitTests, PetRestControllerUnitTests, PetTypeRestControllerUnitTests, SpecialtyRestControllerUnitTests, VetRestControllerTests, VetRestControllerUnitTests, VisitRestControllerUnitTests, ClinicServiceDelegationUnitTests, ClinicServiceUnitTests, UserServiceUnitTests, AbstractClinicServiceTests, ApplicationTestConfig, ClinicServiceJdbcTests, ClinicServiceJpaTests, ClinicServiceSpringDataJpaTests, CallMonitoringAspectTests

## Resultados del pipeline
JaCoCo BRANCH: 284/346
JaCoCo LINE: 1318/1448
PIT: 495 mutantes; 447 eliminados, 17 supervivientes (cubiertos por tests pero no detectados), 31 sin cobertura (ningun test los ejecuta)
Primeros supervivientes:
  - org.springframework.samples.petclinic.mapper.PetMapperImpl.toPetType linea 129: removed call to org/springframework/samples/petclinic/model/PetType::setName
  - org.springframework.samples.petclinic.mapper.UserMapperImpl.roleDtoListToRoleSet linea 112: Replaced float division with multiplication
  - org.springframework.samples.petclinic.mapper.UserMapperImpl.roleDtoListToRoleSet linea 112: Replaced integer addition with subtraction
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVet linea 34: removed call to org/springframework/samples/petclinic/model/Vet::setLastName
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVet linea 48: removed call to org/springframework/samples/petclinic/model/Vet::setFirstName
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVet linea 49: removed call to org/springframework/samples/petclinic/model/Vet::setLastName
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVetDto linea 64: removed call to org/springframework/samples/petclinic/rest/dto/VetDto::setLastName
  - org.springframework.samples.petclinic.mapper.VisitMapperImpl.toVisit linea 27: removed call to org/springframework/samples/petclinic/model/Visit::setId
  - org.springframework.samples.petclinic.mapper.VisitMapperImpl.toVisit linea 29: removed call to org/springframework/samples/petclinic/model/Visit::setDescription
  - org.springframework.samples.petclinic.rest.controller.BindingErrorsResponse.addAllErrors linea 76: removed call to org/springframework/samples/petclinic/rest/controller/BindingErrorsResponse$BindingError::setFieldValue
  - org.springframework.samples.petclinic.util.CallMonitoringAspect.invoke linea 89: Replaced long addition with subtraction
  - org.springframework.samples.petclinic.util.CallMonitoringAspect.invoke linea 86: removed call to org/springframework/util/StopWatch::stop
  - org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice.handleMethodArgumentNotValidException linea 107: removed call to org/springframework/samples/petclinic/rest/controller/BindingErrorsResponse::addAllErrors
  - org.springframework.samples.petclinic.model.User.getEnabled linea 50: replaced Boolean return with False for org/springframework/samples/petclinic/model/User::getEnabled
  - org.springframework.samples.petclinic.model.User.getEnabled linea 50: replaced Boolean return with True for org/springframework/samples/petclinic/model/User::getEnabled
newman-junit.xml : tests=18 failures= errors=
playwright-junit.xml : tests=2 failures=0 errors=0

## Diff
diff --git a/.gitignore b/.gitignore
index a2d8a41..585c79b 100644
--- a/.gitignore
+++ b/.gitignore
@@ -24,3 +24,10 @@ springboot-petclinic-server/
 
 # newman reports
 ./src/test/postman/reports/
+
+# Resultados locales de escaneres y pipeline
+.sonar/
+.scannerwork/
+ci-logs/
+reports/
+frontend/
diff --git a/Jenkinsfile b/Jenkinsfile
new file mode 100644
index 0000000..aa8e0d7
--- /dev/null
+++ b/Jenkinsfile
@@ -0,0 +1,184 @@
+// Pipeline de Quality Engineering y Continuous Testing para Spring PetClinic.
+// Agente: Windows (bat/powershell). Las credenciales se leen de Jenkins: nunca se escriben aqui.
+//
+// Flujo: Checkout -> Build + tests + JaCoCo (>= 90 %) -> SonarQube -> Quality Gate (bloqueante)
+//        -> Mutation testing -> Backend + health check -> Newman -> Frontend + health check
+//        -> Playwright smoke -> Analisis de impacto con IA (headless) -> Informes
+pipeline {
+    agent any
+
+    tools {
+        jdk 'JDK 21'
+    }
+
+    triggers {
+        // Lo activa el webhook de GitHub (evento push) a traves de /github-webhook/.
+        githubPush()
+    }
+
+    parameters {
+        booleanParam(name: 'RUN_AI_ANALYSIS', defaultValue: false,
+            description: 'Envia el diff y un resumen de resultados al agente IA externo elegido. Activar solo si se acepta compartir ese codigo con el proveedor.')
+        choice(name: 'AI_AGENT', choices: ['gemini', 'claude'],
+            description: 'CLI del agente IA en modo headless.')
+        string(name: 'AI_BASE_REF', defaultValue: '', trim: true,
+            description: 'Commit base del analisis IA. Vacio: cambios desde el ultimo build correcto. 3517691 = proyecto original, antes de la practica.')
+    }
+
+    options {
+        disableConcurrentBuilds()
+        timestamps()
+        buildDiscarder(logRotator(numToKeepStr: '20'))
+    }
+
+    environment {
+        BACKEND_URL       = 'http://127.0.0.1:9966/petclinic'
+        FRONTEND_URL      = 'http://127.0.0.1:4200'
+        FRONTEND_REPO     = 'https://github.com/JoanValdezIMP/spring-petclinic-angular.git'
+        // Angular 16 necesita Node 18; el resto de herramientas usan el Node del sistema.
+        NODE18_HOME       = 'C:\\Users\\valde\\curseforge\\Downloads\\node-v18.20.8-win-x64\\node-v18.20.8-win-x64'
+        PLAYWRIGHT_BROWSERS_PATH = 'C:\\Users\\valde\\AppData\\Local\\ms-playwright'
+        AI_CLI_DIR        = 'C:\\Users\\valde\\AppData\\Roaming\\npm'
+    }
+
+    stages {
+        stage('Checkout') {
+            steps {
+                checkout scm
+                bat 'git log -1 --oneline'
+            }
+        }
+
+        stage('Build, unit tests y JaCoCo') {
+            steps {
+                // verify ejecuta los tests, genera JaCoCo y aplica jacoco:check (lineas >= 90 %, ramas >= 80 %).
+                bat 'call mvnw.cmd -B clean verify'
+            }
+            post {
+                always {
+                    junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: true
+                }
+            }
+        }
+
+        stage('SonarQube analysis') {
+            steps {
+                withSonarQubeEnv('SonarQube-local') {
+                    bat '''
+                        @echo off
+                        set "SONAR_TOKEN=%SONAR_AUTH_TOKEN%"
+                        call mvnw.cmd -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar "-Dsonar.projectKey=petclinic-backend" "-Dsonar.host.url=%SONAR_HOST_URL%"
+                    '''
+                }
+            }
+        }
+
+        stage('Quality Gate') {
+            steps {
+                // Bloqueante: si el gate no es OK, el pipeline falla y no continua.
+                timeout(time: 10, unit: 'MINUTES') {
+                    waitForQualityGate abortPipeline: true, webhookSecretId: 'sonarqube-webhook-secret'
+                }
+            }
+        }
+
+        stage('Mutation testing (PIT)') {
+            steps {
+                // Falla si el mutation score baja del 70 % (mutationThreshold en pom.xml).
+                bat 'call mvnw.cmd -B org.pitest:pitest-maven:mutationCoverage'
+            }
+        }
+
+        stage('Arrancar backend') {
+            steps {
+                powershell '''
+                    $jar = Get-ChildItem target\\*.jar | Where-Object { $_.Name -notlike '*plain*' } | Select-Object -First 1
+                    if (-not $jar) { throw 'No se encontro el JAR del backend.' }
+                    $java = Join-Path $env:JAVA_HOME 'bin\\java.exe'
+                    & .\\ci\\start-service.ps1 -Name backend `
+                        -Command "`"$java`" -jar `"$($jar.FullName)`"" `
+                        -HealthUrl "$env:BACKEND_URL/actuator/health" -TimeoutSeconds 180
+                '''
+            }
+        }
+
+        stage('Instalar herramientas de test') {
+            steps {
+                dir('tests') {
+                    bat 'npm ci --no-audit --no-fund'
+                    bat 'npx playwright install chromium'
+                }
+            }
+        }
+
+        stage('API tests (Newman)') {
+            steps {
+                dir('tests') {
+                    bat 'npx newman run api/petclinic.postman_collection.json -e api/jenkins.postman_environment.json -r cli,htmlextra,junit --reporter-htmlextra-export reports/newman-report.html --reporter-junit-export reports/newman-junit.xml --timeout-request 10000'
+                }
+            }
+        }
+
+        stage('Arrancar frontend') {
+            steps {
+                dir('frontend') {
+                    git url: env.FRONTEND_REPO, branch: 'master', changelog: false, poll: false
+                    bat '''
+                        set "PATH=%NODE18_HOME%;%PATH%"
+                        node --version
+                        call npm ci --no-audit --no-fund
+                    '''
+                    powershell '''
+                        # El proceso WMI no hereda el PATH del paso: se antepone Node 18 en el comando.
+                        $ng = Join-Path (Get-Location) 'node_modules\\.bin\\ng.cmd'
+                        & ..\\ci\\start-service.ps1 -Name frontend `
+                            -Command "set `"PATH=$env:NODE18_HOME;%PATH%`" && `"$ng`" serve --port 4200 --host 127.0.0.1" `
+                            -HealthUrl "$env:FRONTEND_URL/" -TimeoutSeconds 300
+                    '''
+                }
+            }
+        }
+
+        stage('Smoke E2E (Playwright)') {
+            steps {
+                dir('tests') {
+                    bat 'npx playwright test --config e2e/playwright.config.ts'
+                }
+            }
+        }
+
+        stage('Impact analysis IA (headless)') {
+            when { expression { params.RUN_AI_ANALYSIS } }
+            steps {
+                withCredentials([string(credentialsId: 'ai-agent-api-key', variable: 'AI_API_KEY')]) {
+                    powershell '.\\ci\\ai-impact-analysis.ps1 -Agent $env:AI_AGENT -BaseRef "$env:AI_BASE_REF"'
+                }
+            }
+        }
+    }
+
+    post {
+        always {
+            powershell '''
+                & .\\ci\\stop-service.ps1 -Name frontend
+                & .\\ci\\stop-service.ps1 -Name backend
+            '''
+            junit testResults: 'tests/reports/*-junit.xml', allowEmptyResults: true
+            archiveArtifacts allowEmptyArchive: true, artifacts: [
+                'target/site/jacoco/**',
+                'target/pit-reports/**',
+                'tests/reports/**',
+                'reports/ai/**',
+                'ci-logs/*.log'
+            ].join(',')
+            publishHTML([reportName: 'JaCoCo', reportDir: 'target/site/jacoco', reportFiles: 'index.html',
+                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
+            publishHTML([reportName: 'PIT', reportDir: 'target/pit-reports', reportFiles: 'index.html',
+                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
+            publishHTML([reportName: 'Newman', reportDir: 'tests/reports', reportFiles: 'newman-report.html',
+                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
+            publishHTML([reportName: 'Playwright', reportDir: 'tests/reports/playwright-html', reportFiles: 'index.html',
+                         keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
+        }
+    }
+}
diff --git a/README b/README
new file mode 100644
index 0000000..38c98d9
--- /dev/null
+++ b/README
@@ -0,0 +1 @@
+test-2
diff --git a/ci/ai-impact-analysis.ps1 b/ci/ai-impact-analysis.ps1
new file mode 100644
index 0000000..22fc58b
--- /dev/null
+++ b/ci/ai-impact-analysis.ps1
@@ -0,0 +1,137 @@
+<#
+  Fase 9: analisis de impacto, seguridad y recomendacion de pruebas con un agente IA
+  en modo headless (sin interfaz). El agente solo recibe texto por la entrada estandar:
+  no se le permite ejecutar herramientas ni modificar el repositorio.
+
+  Contexto enviado: lista de cambios y diff desde el ultimo build correcto (limitado),
+  inventario de tests y resumen de resultados (JaCoCo, PIT, Newman, Playwright).
+  La clave del proveedor llega en AI_API_KEY desde una credencial de Jenkins; nunca se imprime.
+#>
+param(
+    [ValidateSet('gemini', 'claude')] [string] $Agent = 'gemini',
+    [int] $MaxDiffChars = 120000,
+    # Commit, tag o rama base. Vacio: ultimo build correcto (o commit anterior).
+    [string] $BaseRef = ''
+)
+$ErrorActionPreference = 'Stop'
+# PowerShell 5.1 envia y lee los procesos nativos en ASCII por defecto: forzar UTF-8.
+$OutputEncoding = [System.Text.UTF8Encoding]::new($false)
+[Console]::OutputEncoding = $OutputEncoding
+$outDir = Join-Path $env:WORKSPACE 'reports\ai'
+New-Item -ItemType Directory -Force $outDir | Out-Null
+
+# 1. Rango de cambios: base indicada; si no, ultimo build correcto; si no, el commit anterior.
+$base = $null
+if ($BaseRef) {
+    if ($BaseRef -notmatch '^[\w./-]+$') { throw "BaseRef no valido: $BaseRef" }
+    $base = (git rev-parse --verify --quiet "$BaseRef^{commit}")
+    if (-not $base) { throw "BaseRef '$BaseRef' no existe en el repositorio clonado." }
+}
+if (-not $base) { $base = $env:GIT_PREVIOUS_SUCCESSFUL_COMMIT }
+if (-not $base) { $base = (git rev-parse HEAD~1 2>$null) }
+if (-not $base) { $base = (git rev-list --max-parents=0 HEAD | Select-Object -First 1) }
+$range = "$base..HEAD"
+Write-Host "Rango analizado: $range"
+$files = (git diff --name-status $range) -join "`n"
+$diff = (git diff --unified=3 $range -- . ':(exclude)*.json' ':(exclude)docs/**') -join "`n"
+if ($diff.Length -gt $MaxDiffChars) {
+    $diff = $diff.Substring(0, $MaxDiffChars) + "`n[... diff truncado a $MaxDiffChars caracteres ...]"
+}
+$tests = (Get-ChildItem -Recurse src\test\java -Filter *.java | ForEach-Object { $_.BaseName }) -join ', '
+
+# 2. Resumen de resultados del pipeline (solo cifras, sin secretos).
+$summary = @()
+if (Test-Path target\site\jacoco\jacoco.xml) {
+    [xml]$j = Get-Content target\site\jacoco\jacoco.xml
+    foreach ($c in $j.report.counter | Where-Object { $_.type -in 'LINE', 'BRANCH' }) {
+        $total = [int]$c.missed + [int]$c.covered
+        $summary += "JaCoCo $($c.type): $($c.covered)/$total"
+    }
+}
+if (Test-Path target\pit-reports\mutations.xml) {
+    [xml]$m = Get-Content target\pit-reports\mutations.xml
+    $all = @($m.mutations.mutation)
+    $killed = @($all | Where-Object { $_.status -in 'KILLED', 'TIMED_OUT' }).Count
+    $survived = @($all | Where-Object { $_.status -eq 'SURVIVED' }).Count
+    $noCov = @($all | Where-Object { $_.status -eq 'NO_COVERAGE' }).Count
+    $summary += "PIT: $($all.Count) mutantes; $killed eliminados, $survived supervivientes (cubiertos por tests pero no detectados), $noCov sin cobertura (ningun test los ejecuta)"
+    $summary += "Primeros supervivientes:"
+    $survivors = $all | Where-Object { $_.status -eq 'SURVIVED' } | Select-Object -First 15 |
+        ForEach-Object { "  - $($_.mutatedClass).$($_.mutatedMethod) linea $($_.lineNumber): $($_.description)" }
+    $summary += $survivors
+}
+foreach ($r in 'newman-junit.xml', 'playwright-junit.xml') {
+    $path = Join-Path 'tests\reports' $r
+    if (Test-Path $path) {
+        [xml]$x = Get-Content $path
+        $root = if ($x.testsuites) { $x.testsuites } else { $x.testsuite }
+        $summary += "$r : tests=$($root.tests) failures=$($root.failures) errors=$($root.errors)"
+    }
+}
+
+$prompt = @"
+Actua como Quality Engineer senior. Analiza los cambios del backend Spring PetClinic REST
+(Java 21, Spring Boot 3.5, perfiles JDBC/JPA/Spring Data JPA, frontend Angular separado).
+No inventes ficheros ni resultados: basate solo en el contexto. Si falta informacion, dilo.
+
+Responde en espanol, en Markdown, con estas secciones:
+1. Resumen del cambio.
+2. Funcionalidades potencialmente afectadas.
+3. Componentes con mas riesgo de regresion (tabla: componente, riesgo alto/medio/bajo, motivo).
+4. Tests existentes que conviene volver a ejecutar (usa los nombres del inventario).
+5. Tests nuevos recomendados (tabla: prueba, nivel unitario/API/E2E, prioridad P1-P3, riesgo cubierto).
+6. Analisis de seguridad: riesgos observables en el diff y en la configuracion (autenticacion,
+   validacion de entradas, CORS/CSRF, secretos, dependencias), indicando que es una revision
+   estatica limitada y no una auditoria.
+7. Interpretacion de los resultados del pipeline y mutantes supervivientes relevantes.
+
+## Rango analizado
+$range
+
+## Ficheros cambiados
+$files
+
+## Inventario de tests
+$tests
+
+## Resultados del pipeline
+$($summary -join "`n")
+
+## Diff
+$diff
+"@
+
+$promptFile = Join-Path $outDir 'prompt.md'
+Set-Content -Path $promptFile -Value $prompt -Encoding utf8
+$report = Join-Path $outDir 'ai-impact-analysis.md'
+
+# 3. Invocacion headless. La clave se pasa por variable de entorno, no por argumentos.
+#    Los avisos del agente (stderr) van a un log aparte: en PowerShell 5.1 una linea en
+#    stderr de un proceso nativo se convierte en error y abortaria el script.
+$agentLog = Join-Path $outDir 'agent-stderr.log'
+$ErrorActionPreference = 'Continue'
+switch ($Agent) {
+    'gemini' {
+        $env:GEMINI_API_KEY = $env:AI_API_KEY
+        # Gemini CLI solo se ejecuta en headless dentro de carpetas de confianza. El workspace
+        # es el checkout del propio pipeline y el modo plan es de solo lectura.
+        $env:GEMINI_CLI_TRUST_WORKSPACE = 'true'
+        $cli = Join-Path $env:AI_CLI_DIR 'gemini.cmd'
+        Get-Content $promptFile -Raw | & $cli -p 'Sigue las instrucciones recibidas por la entrada estandar.' --approval-mode plan --output-format text 2> $agentLog |
+            Set-Content -Path $report -Encoding utf8
+    }
+    'claude' {
+        $env:ANTHROPIC_API_KEY = $env:AI_API_KEY
+        $cli = Join-Path $env:AI_CLI_DIR 'claude.cmd'
+        Get-Content $promptFile -Raw | & $cli -p --output-format text --disallowedTools 'Bash,Edit,Write' 2> $agentLog |
+            Set-Content -Path $report -Encoding utf8
+    }
+}
+$exitCode = $LASTEXITCODE
+$ErrorActionPreference = 'Stop'
+if ($exitCode -ne 0) {
+    Get-Content $agentLog -Tail 20 -ErrorAction SilentlyContinue
+    throw "El agente $Agent termino con codigo $exitCode."
+}
+if (-not (Test-Path $report) -or (Get-Item $report).Length -eq 0) { throw 'El agente no genero informe.' }
+Write-Host "Informe IA generado: $report"
diff --git a/ci/start-service.ps1 b/ci/start-service.ps1
new file mode 100644
index 0000000..7cb266a
--- /dev/null
+++ b/ci/start-service.ps1
@@ -0,0 +1,53 @@
+<#
+  Arranca un servicio en segundo plano y espera a que una URL responda HTTP 200.
+  No usa una espera fija: consulta la URL cada 2 s hasta el limite indicado y
+  falla antes si el proceso termina. Guarda el PID para poder detenerlo despues.
+
+  El proceso se crea mediante WMI (Win32_Process.Create) y no con Start-Process:
+  en Jenkins para Windows, un hijo creado con Start-Process hereda los handles de
+  salida del paso y Jenkins espera a que se cierren, por lo que el paso no termina
+  nunca mientras el servicio siga vivo. Con WMI el proceso no hereda nada.
+  Consecuencia: no hereda las variables del paso; todo lo necesario va en -Command
+  (rutas absolutas y, si hace falta, un "set PATH=..." previo).
+#>
+param(
+    [Parameter(Mandatory)] [string] $Name,
+    [Parameter(Mandatory)] [string] $Command,
+    [string] $WorkingDirectory = (Get-Location).Path,
+    [Parameter(Mandatory)] [string] $HealthUrl,
+    [int] $TimeoutSeconds = 180
+)
+$ErrorActionPreference = 'Stop'
+$logDir = Join-Path $env:WORKSPACE 'ci-logs'
+New-Item -ItemType Directory -Force $logDir | Out-Null
+$out = Join-Path $logDir "$Name.out.log"
+$err = Join-Path $logDir "$Name.err.log"
+
+$commandLine = "cmd.exe /d /c `"$Command > `"$out`" 2> `"$err`"`""
+$result = Invoke-CimMethod -ClassName Win32_Process -MethodName Create -Arguments @{
+    CommandLine = $commandLine; CurrentDirectory = $WorkingDirectory
+}
+if ($result.ReturnValue -ne 0) { throw "No se pudo crear el proceso $Name (codigo WMI $($result.ReturnValue))." }
+$processId = $result.ProcessId
+Set-Content -Path (Join-Path $logDir "$Name.pid") -Value $processId
+Write-Host "$Name iniciado con PID $processId; comprobando $HealthUrl"
+
+$deadline = (Get-Date).AddSeconds($TimeoutSeconds)
+while ((Get-Date) -lt $deadline) {
+    if (-not (Get-Process -Id $processId -ErrorAction SilentlyContinue)) {
+        Get-Content $out, $err -Tail 40 -ErrorAction SilentlyContinue
+        throw "$Name termino antes de estar disponible."
+    }
+    try {
+        $response = Invoke-WebRequest -Uri $HealthUrl -UseBasicParsing -TimeoutSec 5
+        if ($response.StatusCode -eq 200) {
+            Write-Host "$Name disponible: HTTP 200 en $HealthUrl"
+            exit 0
+        }
+    } catch {
+        # Todavia no responde: se vuelve a consultar.
+    }
+    Start-Sleep -Seconds 2
+}
+Get-Content $out, $err -Tail 40 -ErrorAction SilentlyContinue
+throw "$Name no respondio HTTP 200 en $TimeoutSeconds s."
diff --git a/ci/stop-service.ps1 b/ci/stop-service.ps1
new file mode 100644
index 0000000..e2b71ea
--- /dev/null
+++ b/ci/stop-service.ps1
@@ -0,0 +1,11 @@
+# Detiene el arbol de procesos iniciado por start-service.ps1, si existe.
+param([Parameter(Mandatory)] [string] $Name)
+$pidFile = Join-Path $env:WORKSPACE "ci-logs\$Name.pid"
+if (Test-Path $pidFile) {
+    $id = Get-Content $pidFile
+    & taskkill.exe /PID $id /T /F 2>$null | Out-Null
+    Remove-Item $pidFile -Force
+    Write-Host "$Name detenido (PID $id)."
+} else {
+    Write-Host "$Name no estaba iniciado."
+}
diff --git a/pom.xml b/pom.xml
index c647e98..5bf3b1f 100644
--- a/pom.xml
+++ b/pom.xml
@@ -296,12 +296,12 @@
                                         <limit>
                                             <counter>LINE</counter>
                                             <value>COVEREDRATIO</value>
-                                            <minimum>0.20</minimum>
+                                            <minimum>0.90</minimum>
                                         </limit>
                                         <limit>
                                             <counter>BRANCH</counter>
                                             <value>COVEREDRATIO</value>
-                                            <minimum>0.10</minimum>
+                                            <minimum>0.80</minimum>
                                         </limit>
                                     </limits>
                                 </rule>
@@ -323,6 +323,48 @@
                 </executions>
             </plugin>
 
+            <!-- Fase 10: mutation testing con PIT sobre las pruebas unitarias.
+                 Ejecutar: mvnw test-compile org.pitest:pitest-maven:mutationCoverage -->
+            <plugin>
+                <groupId>org.pitest</groupId>
+                <artifactId>pitest-maven</artifactId>
+                <version>1.31.0</version>
+                <dependencies>
+                    <dependency>
+                        <groupId>org.pitest</groupId>
+                        <artifactId>pitest-junit5-plugin</artifactId>
+                        <version>1.2.3</version>
+                    </dependency>
+                </dependencies>
+                <configuration>
+                    <targetClasses>
+                        <param>org.springframework.samples.petclinic.rest.controller.*</param>
+                        <param>org.springframework.samples.petclinic.rest.advice.*</param>
+                        <param>org.springframework.samples.petclinic.service.ClinicServiceImpl</param>
+                        <param>org.springframework.samples.petclinic.service.UserServiceImpl</param>
+                        <param>org.springframework.samples.petclinic.mapper.*</param>
+                        <param>org.springframework.samples.petclinic.model.*</param>
+                        <param>org.springframework.samples.petclinic.util.*</param>
+                    </targetClasses>
+                    <targetTests>
+                        <param>*UnitTests</param>
+                        <param>org.springframework.samples.petclinic.mapper.PetclinicMapperTests</param>
+                        <param>org.springframework.samples.petclinic.model.OwnerBehaviorTests</param>
+                        <param>org.springframework.samples.petclinic.model.PetBehaviorTests</param>
+                        <param>org.springframework.samples.petclinic.rest.controller.BindingErrorsResponseTests</param>
+                        <param>org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdviceTests</param>
+                        <param>org.springframework.samples.petclinic.util.CallMonitoringAspectTests</param>
+                    </targetTests>
+                    <outputFormats>
+                        <param>HTML</param>
+                        <param>XML</param>
+                    </outputFormats>
+                    <timestampedReports>false</timestampedReports>
+                    <threads>4</threads>
+                    <mutationThreshold>70</mutationThreshold>
+                </configuration>
+            </plugin>
+
             <!-- Generación del informe HTML de tests en verify -->
             <plugin>
                 <groupId>org.apache.maven.plugins</groupId>
diff --git a/src/test/java/org/springframework/samples/petclinic/mapper/PetclinicMapperTests.java b/src/test/java/org/springframework/samples/petclinic/mapper/PetclinicMapperTests.java
new file mode 100644
index 0000000..137d846
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/mapper/PetclinicMapperTests.java
@@ -0,0 +1,270 @@
+package org.springframework.samples.petclinic.mapper;
+
+import java.time.LocalDate;
+import java.util.List;
+
+import org.junit.jupiter.api.BeforeEach;
+import org.junit.jupiter.api.Test;
+import org.springframework.samples.petclinic.model.Owner;
+import org.springframework.samples.petclinic.model.Pet;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.model.Role;
+import org.springframework.samples.petclinic.model.Specialty;
+import org.springframework.samples.petclinic.model.User;
+import org.springframework.samples.petclinic.model.Vet;
+import org.springframework.samples.petclinic.model.Visit;
+import org.springframework.samples.petclinic.rest.dto.OwnerDto;
+import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
+import org.springframework.samples.petclinic.rest.dto.PetDto;
+import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
+import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
+import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
+import org.springframework.samples.petclinic.rest.dto.RoleDto;
+import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
+import org.springframework.samples.petclinic.rest.dto.UserDto;
+import org.springframework.samples.petclinic.rest.dto.VetDto;
+import org.springframework.samples.petclinic.rest.dto.VetFieldsDto;
+import org.springframework.samples.petclinic.rest.dto.VisitDto;
+import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
+import org.springframework.test.util.ReflectionTestUtils;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertNull;
+
+class PetclinicMapperTests {
+    private final VisitMapper visitMapper = new VisitMapperImpl();
+    private final PetMapper petMapper = new PetMapperImpl();
+    private final OwnerMapper ownerMapper = new OwnerMapperImpl();
+
+    @BeforeEach
+    void connectMappers() {
+        ReflectionTestUtils.setField(petMapper, "visitMapper", visitMapper);
+        ReflectionTestUtils.setField(ownerMapper, "petMapper", petMapper);
+    }
+
+    @Test
+    void ownerWithPetAndVisitMapsIdsAndFieldsBothWays() {
+        Owner owner = new Owner();
+        owner.setId(7);
+        owner.setFirstName("Ana");
+        owner.setLastName("Garcia");
+        owner.setCity("Vic");
+        owner.setAddress("Main 1");
+        owner.setTelephone("1234567890");
+        PetType type = new PetType();
+        type.setId(2);
+        type.setName("dog");
+        Pet pet = new Pet();
+        pet.setId(8);
+        pet.setName("Milo");
+        pet.setBirthDate(LocalDate.of(2020, 5, 6));
+        pet.setType(type);
+        owner.addPet(pet);
+        Visit visit = new Visit();
+        visit.setId(9);
+        visit.setDate(LocalDate.of(2026, 12, 20));
+        visit.setDescription("Check-up");
+        pet.addVisit(visit);
+
+        OwnerDto dto = ownerMapper.toOwnerDto(owner);
+
+        assertEquals(7, dto.getId());
+        assertEquals("Ana", dto.getFirstName());
+        assertEquals("Garcia", dto.getLastName());
+        assertEquals("Main 1", dto.getAddress());
+        assertEquals("Vic", dto.getCity());
+        PetDto petDto = dto.getPets().get(0);
+        assertEquals(8, petDto.getId());
+        assertEquals(7, petDto.getOwnerId());
+        assertEquals("Milo", petDto.getName());
+        assertEquals("dog", petDto.getType().getName());
+        VisitDto visitDto = petDto.getVisits().get(0);
+        assertEquals(9, visitDto.getId());
+        assertEquals(8, visitDto.getPetId());
+        assertEquals("Check-up", visitDto.getDescription());
+
+        Owner mappedBack = ownerMapper.toOwner(dto);
+        Pet mappedPet = mappedBack.getPets().get(0);
+        assertEquals(owner.getId(), mappedBack.getId());
+        assertEquals("Ana", mappedBack.getFirstName());
+        assertEquals("Garcia", mappedBack.getLastName());
+        assertEquals("Main 1", mappedBack.getAddress());
+        assertEquals("Vic", mappedBack.getCity());
+        assertEquals(owner.getTelephone(), mappedBack.getTelephone());
+        assertEquals(8, mappedPet.getId());
+        assertEquals("Milo", mappedPet.getName());
+        assertEquals(pet.getBirthDate(), mappedPet.getBirthDate());
+        assertEquals(7, mappedPet.getOwner().getId());
+        assertEquals(2, mappedPet.getType().getId());
+        assertEquals(8, mappedPet.getVisits().get(0).getPet().getId());
+        assertEquals(visit.getDate(), mappedPet.getVisits().get(0).getDate());
+    }
+
+    @Test
+    void creationFieldsMapWithoutInventingIdentifiersOrRelationships() {
+        OwnerFieldsDto ownerFields = new OwnerFieldsDto("Ana", "Garcia", "Main 1", "Vic", "1234567890");
+        PetTypeDto type = new PetTypeDto();
+        type.setId(2);
+        type.setName("dog");
+        PetFieldsDto petFields = new PetFieldsDto("Milo", LocalDate.of(2020, 5, 6), type);
+        VisitFieldsDto visitFields = new VisitFieldsDto();
+        // Fecha pasada, distinta del valor por defecto de Visit (hoy).
+        visitFields.setDate(LocalDate.of(2019, 3, 4));
+        visitFields.setDescription("Check-up");
+
+        Owner owner = ownerMapper.toOwner(ownerFields);
+        Pet pet = petMapper.toPet(petFields);
+        Visit visit = visitMapper.toVisit(visitFields);
+
+        assertNull(owner.getId());
+        assertEquals("Ana", owner.getFirstName());
+        assertEquals("Garcia", owner.getLastName());
+        assertEquals("Main 1", owner.getAddress());
+        assertEquals("Vic", owner.getCity());
+        assertEquals("1234567890", owner.getTelephone());
+        assertNull(pet.getId());
+        assertEquals("Milo", pet.getName());
+        assertEquals(LocalDate.of(2020, 5, 6), pet.getBirthDate());
+        assertNull(pet.getOwner());
+        assertEquals(2, pet.getType().getId());
+        assertNull(visit.getId());
+        assertNull(visit.getPet());
+        assertEquals(LocalDate.of(2019, 3, 4), visit.getDate());
+        assertEquals("Check-up", visit.getDescription());
+    }
+
+    @Test
+    void mappingNullObjectsAndCollectionsReturnsNull() {
+        assertNull(ownerMapper.toOwnerDto(null));
+        assertNull(ownerMapper.toOwner((OwnerDto) null));
+        assertNull(petMapper.toPetDto(null));
+        assertNull(petMapper.toPet((PetDto) null));
+        assertNull(visitMapper.toVisitDto(null));
+        assertNull(visitMapper.toVisit((VisitDto) null));
+        assertNull(ownerMapper.toOwnerDtoCollection(null));
+        assertNull(petMapper.toPetsDto(null));
+        assertNull(visitMapper.toVisitsDto(null));
+    }
+
+    @Test
+    void mappingCollectionsPreservesTheirMembers() {
+        Owner owner = new Owner();
+        owner.setId(7);
+        owner.setFirstName("Ana");
+        Pet pet = new Pet();
+        pet.setId(8);
+        pet.setName("Milo");
+        owner.addPet(pet);
+
+        List<OwnerDto> dtos = ownerMapper.toOwnerDtoCollection(List.of(owner));
+
+        assertEquals(1, dtos.size());
+        assertEquals(7, dtos.get(0).getId());
+        assertEquals(8, dtos.get(0).getPets().get(0).getId());
+        assertEquals(1, ownerMapper.toOwners(dtos).size());
+        assertEquals(1, petMapper.toPets(petMapper.toPetsDto(List.of(pet))).size());
+    }
+
+    @Test
+    void userAndRolesMapBothWays() {
+        User user = new User();
+        user.setUsername("test-user");
+        user.setPassword("test-only-value");
+        user.setEnabled(true);
+        user.addRole("ROLE_OWNER_ADMIN");
+        UserMapper mapper = new UserMapperImpl();
+
+        UserDto dto = mapper.toUserDto(user);
+        User result = mapper.toUser(dto);
+
+        assertEquals("test-user", dto.getUsername());
+        assertEquals("ROLE_OWNER_ADMIN", dto.getRoles().get(0).getName());
+        assertEquals(user.getUsername(), result.getUsername());
+        assertEquals(user.getPassword(), result.getPassword());
+        assertEquals(user.getEnabled(), result.getEnabled());
+        assertEquals("ROLE_OWNER_ADMIN", result.getRoles().iterator().next().getName());
+        assertEquals(1, mapper.toRoles(dto.getRoles()).size());
+        assertEquals(1, mapper.toRoleDtos(user.getRoles()).size());
+    }
+
+    @Test
+    void userMapperAcceptsMissingValues() {
+        UserMapper mapper = new UserMapperImpl();
+        assertNull(mapper.toUser(null));
+        assertNull(mapper.toUserDto(null));
+        assertNull(mapper.toRole((RoleDto) null));
+        assertNull(mapper.toRoleDto((Role) null));
+        assertNull(mapper.toRoles(null));
+        assertNull(mapper.toRoleDtos(null));
+    }
+
+    @Test
+    void petTypeMapperPreservesIdAndNameAndIgnoresIdForCreation() {
+        PetTypeMapper mapper = new PetTypeMapperImpl();
+        PetType type = new PetType();
+        type.setId(3);
+        type.setName("dog");
+
+        PetTypeDto dto = mapper.toPetTypeDto(type);
+        PetType restored = mapper.toPetType(dto);
+        PetType created = mapper.toPetType(new PetTypeFieldsDto("cat"));
+
+        assertEquals(3, dto.getId());
+        assertEquals("dog", restored.getName());
+        assertEquals(3, restored.getId());
+        assertEquals("dog", mapper.toPetTypeFieldsDto(type).getName());
+        assertEquals("cat", created.getName());
+        assertNull(created.getId());
+        assertEquals(1, mapper.toPetTypeDtos(List.of(type)).size());
+        assertNull(mapper.toPetTypeDto(null));
+        assertNull(mapper.toPetTypeDtos(null));
+    }
+
+    @Test
+    void specialtyMapperPreservesValuesAcrossCollections() {
+        SpecialtyMapper mapper = new SpecialtyMapperImpl();
+        Specialty specialty = new Specialty();
+        specialty.setId(4);
+        specialty.setName("surgery");
+
+        SpecialtyDto dto = mapper.toSpecialtyDto(specialty);
+        Specialty restored = mapper.toSpecialty(dto);
+
+        assertEquals(4, restored.getId());
+        assertEquals("surgery", restored.getName());
+        assertEquals(1, mapper.toSpecialtyDtos(List.of(specialty)).size());
+        assertEquals(1, mapper.toSpecialtys(List.of(dto)).size());
+        assertNull(mapper.toSpecialtyDto(null));
+        assertNull(mapper.toSpecialty(null));
+        assertNull(mapper.toSpecialtyDtos(null));
+        assertNull(mapper.toSpecialtys(null));
+    }
+
+    @Test
+    void vetMapperPreservesSpecialtiesAndCreationFields() {
+        VetMapper mapper = new VetMapperImpl();
+        ReflectionTestUtils.setField(mapper, "specialtyMapper", new SpecialtyMapperImpl());
+        Specialty specialty = new Specialty();
+        specialty.setId(4);
+        specialty.setName("surgery");
+        Vet vet = new Vet();
+        vet.setId(6);
+        vet.setFirstName("Ana");
+        vet.setLastName("Garcia");
+        vet.addSpecialty(specialty);
+
+        VetDto dto = mapper.toVetDto(vet);
+        Vet restored = mapper.toVet(dto);
+        Vet created = mapper.toVet(new VetFieldsDto("Ana", "Garcia", dto.getSpecialties()));
+
+        assertEquals(6, restored.getId());
+        assertEquals("Ana", restored.getFirstName());
+        assertEquals("surgery", restored.getSpecialties().get(0).getName());
+        assertNull(created.getId());
+        assertEquals(4, created.getSpecialties().get(0).getId());
+        assertEquals(1, mapper.toVetDtos(List.of(vet)).size());
+        assertNull(mapper.toVetDto(null));
+        assertNull(mapper.toVet((VetDto) null));
+        assertNull(mapper.toVetDtos(null));
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/model/OwnerBehaviorTests.java b/src/test/java/org/springframework/samples/petclinic/model/OwnerBehaviorTests.java
new file mode 100644
index 0000000..201aa7f
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/model/OwnerBehaviorTests.java
@@ -0,0 +1,48 @@
+package org.springframework.samples.petclinic.model;
+
+import java.util.List;
+
+import org.junit.jupiter.api.Test;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertNull;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.junit.jupiter.api.Assertions.assertThrows;
+
+class OwnerBehaviorTests {
+    @Test
+    void nameLookupIgnoresCaseAndCanExcludeNewPets() {
+        Owner owner = new Owner();
+        Pet existing = new Pet();
+        existing.setId(1);
+        existing.setName("Milo");
+        Pet newPet = new Pet();
+        newPet.setName("Luna");
+        owner.addPet(existing);
+        owner.addPet(newPet);
+
+        assertSame(existing, owner.getPet("mIlO"));
+        assertSame(newPet, owner.getPet("LUNA"));
+        assertNull(owner.getPet("luna", true));
+        assertSame(existing, owner.getPet("MILO", true));
+        assertNull(owner.getPet("unknown"));
+        assertSame(owner, existing.getOwner());
+    }
+
+    @Test
+    void petListIsSortedAndCannotBeModifiedByCaller() {
+        Owner owner = new Owner();
+        // Varias mascotas en orden inverso: con solo dos, el orden del HashSet podia
+        // coincidir por azar y el mutante que elimina la ordenacion sobrevivia.
+        List<String> names = List.of("Zelda", "Yoshi", "Max", "Luna", "Coco", "Amber");
+        for (String name : names) {
+            Pet pet = new Pet();
+            pet.setName(name);
+            owner.addPet(pet);
+        }
+
+        List<String> sorted = owner.getPets().stream().map(Pet::getName).toList();
+        assertEquals(List.of("Amber", "Coco", "Luna", "Max", "Yoshi", "Zelda"), sorted);
+        assertThrows(UnsupportedOperationException.class, () -> owner.getPets().clear());
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/model/PetBehaviorTests.java b/src/test/java/org/springframework/samples/petclinic/model/PetBehaviorTests.java
new file mode 100644
index 0000000..65d820b
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/model/PetBehaviorTests.java
@@ -0,0 +1,28 @@
+package org.springframework.samples.petclinic.model;
+
+import java.time.LocalDate;
+
+import org.junit.jupiter.api.Test;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.junit.jupiter.api.Assertions.assertThrows;
+
+class PetBehaviorTests {
+    @Test
+    void visitsAreLinkedSortedNewestFirstAndProtectedFromModification() {
+        Pet pet = new Pet();
+        Visit older = new Visit();
+        older.setDate(LocalDate.of(2024, 1, 1));
+        Visit newer = new Visit();
+        newer.setDate(LocalDate.of(2025, 1, 1));
+        pet.addVisit(older);
+        pet.addVisit(newer);
+
+        assertSame(pet, older.getPet());
+        assertSame(pet, newer.getPet());
+        assertEquals(newer, pet.getVisits().get(0));
+        assertEquals(older, pet.getVisits().get(1));
+        assertThrows(UnsupportedOperationException.class, () -> pet.getVisits().clear());
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/advice/ExceptionControllerAdviceTests.java b/src/test/java/org/springframework/samples/petclinic/rest/advice/ExceptionControllerAdviceTests.java
new file mode 100644
index 0000000..a51d0f4
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/advice/ExceptionControllerAdviceTests.java
@@ -0,0 +1,77 @@
+package org.springframework.samples.petclinic.rest.advice;
+
+import java.net.URI;
+
+import org.junit.jupiter.api.Test;
+import org.springframework.core.MethodParameter;
+import org.springframework.dao.DataIntegrityViolationException;
+import org.springframework.http.HttpStatus;
+import org.springframework.http.ProblemDetail;
+import org.springframework.http.ResponseEntity;
+import org.springframework.mock.web.MockHttpServletRequest;
+import org.springframework.samples.petclinic.rest.controller.PetRestController;
+import org.springframework.samples.petclinic.rest.dto.PetDto;
+import org.springframework.validation.BeanPropertyBindingResult;
+import org.springframework.validation.BindingResult;
+import org.springframework.validation.FieldError;
+import org.springframework.web.bind.MethodArgumentNotValidException;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertNotNull;
+import static org.junit.jupiter.api.Assertions.assertNull;
+
+class ExceptionControllerAdviceTests {
+    private final ExceptionControllerAdvice advice = new ExceptionControllerAdvice();
+    private final MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/pets/1");
+
+    @Test
+    void generalExceptionProducesProblemDetailWithServerError() {
+        ResponseEntity<ProblemDetail> response =
+            advice.handleGeneralException(new IllegalStateException("test failure"), request);
+
+        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
+        assertNotNull(response.getBody());
+        assertEquals("IllegalStateException", response.getBody().getTitle());
+        assertEquals("test failure", response.getBody().getDetail());
+        assertEquals(URI.create(request.getRequestURL().toString()), response.getBody().getType());
+        assertNotNull(response.getBody().getProperties().get("timestamp"));
+    }
+
+    @Test
+    void dataIntegrityFailureProducesNotFoundProblem() {
+        ResponseEntity<ProblemDetail> response =
+            advice.handleDataIntegrityViolationException(new DataIntegrityViolationException("test failure"), request);
+
+        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
+        assertNotNull(response.getBody());
+        assertEquals("DataIntegrityViolationException", response.getBody().getTitle());
+    }
+
+    @Test
+    void invalidArgumentsWithErrorsProduceBadRequestProblem() throws Exception {
+        BindingResult errors = new BeanPropertyBindingResult(new Object(), "pet");
+        errors.addError(new FieldError("pet", "name", "must not be empty"));
+
+        ResponseEntity<ProblemDetail> response = advice.handleMethodArgumentNotValidException(
+            new MethodArgumentNotValidException(petParameter(), errors), request);
+
+        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
+        assertNotNull(response.getBody());
+        assertEquals("MethodArgumentNotValidException", response.getBody().getTitle());
+    }
+
+    @Test
+    void invalidArgumentsWithoutBindingErrorsProduceEmptyBadRequest() throws Exception {
+        BindingResult errors = new BeanPropertyBindingResult(new Object(), "pet");
+
+        ResponseEntity<ProblemDetail> response = advice.handleMethodArgumentNotValidException(
+            new MethodArgumentNotValidException(petParameter(), errors), request);
+
+        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
+        assertNull(response.getBody());
+    }
+
+    private MethodParameter petParameter() throws NoSuchMethodException {
+        return new MethodParameter(PetRestController.class.getMethod("updatePet", Integer.class, PetDto.class), 1);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/controller/BindingErrorsResponseTests.java b/src/test/java/org/springframework/samples/petclinic/rest/controller/BindingErrorsResponseTests.java
new file mode 100644
index 0000000..ed01deb
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/controller/BindingErrorsResponseTests.java
@@ -0,0 +1,56 @@
+package org.springframework.samples.petclinic.rest.controller;
+
+import com.fasterxml.jackson.databind.JsonNode;
+import com.fasterxml.jackson.databind.ObjectMapper;
+import org.junit.jupiter.api.Test;
+import org.springframework.validation.BeanPropertyBindingResult;
+import org.springframework.validation.BindingResult;
+import org.springframework.validation.FieldError;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertTrue;
+
+class BindingErrorsResponseTests {
+    private final ObjectMapper objectMapper = new ObjectMapper();
+
+    @Test
+    void bodyIdMismatchIsReportedInJson() throws Exception {
+        BindingErrorsResponse response = new BindingErrorsResponse(3, 4);
+
+        JsonNode errors = objectMapper.readTree(response.toJSON());
+
+        assertEquals(1, errors.size());
+        assertEquals("body", errors.get(0).get("objectName").asText());
+        assertEquals("id", errors.get(0).get("fieldName").asText());
+        assertEquals("4", errors.get(0).get("fieldValue").asText());
+        assertEquals("does not match pathId: 3", errors.get(0).get("errorMessage").asText());
+    }
+
+    @Test
+    void bodyIdIsRejectedWhenOnlyBodyIdIsSpecified() throws Exception {
+        JsonNode errors = objectMapper.readTree(new BindingErrorsResponse(4).toJSON());
+
+        assertEquals(1, errors.size());
+        assertEquals("must not be specified", errors.get(0).get("errorMessage").asText());
+    }
+
+    @Test
+    void matchingIdsProduceNoErrors() throws Exception {
+        assertTrue(objectMapper.readTree(new BindingErrorsResponse(3, 3).toJSON()).isEmpty());
+    }
+
+    @Test
+    void fieldValidationErrorsRetainFieldValueAndMessage() throws Exception {
+        BindingResult result = new BeanPropertyBindingResult(new Object(), "pet");
+        result.addError(new FieldError("pet", "name", "", false, null, null, "must not be empty"));
+        BindingErrorsResponse response = new BindingErrorsResponse();
+        response.addAllErrors(result);
+
+        JsonNode error = objectMapper.readTree(response.toJSON()).get(0);
+
+        assertEquals("pet", error.get("objectName").asText());
+        assertEquals("name", error.get("fieldName").asText());
+        assertEquals("", error.get("fieldValue").asText());
+        assertEquals("must not be empty", error.get("errorMessage").asText());
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/controller/OwnerRestControllerUnitTests.java b/src/test/java/org/springframework/samples/petclinic/rest/controller/OwnerRestControllerUnitTests.java
new file mode 100644
index 0000000..1c4fcb5
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/controller/OwnerRestControllerUnitTests.java
@@ -0,0 +1,285 @@
+package org.springframework.samples.petclinic.rest.controller;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.http.HttpStatus;
+import org.springframework.http.ResponseEntity;
+import org.springframework.samples.petclinic.mapper.OwnerMapper;
+import org.springframework.samples.petclinic.mapper.PetMapper;
+import org.springframework.samples.petclinic.mapper.VisitMapper;
+import org.springframework.samples.petclinic.model.Owner;
+import org.springframework.samples.petclinic.model.Pet;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.model.Visit;
+import org.springframework.samples.petclinic.rest.dto.OwnerDto;
+import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
+import org.springframework.samples.petclinic.rest.dto.PetDto;
+import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
+import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
+import org.springframework.samples.petclinic.rest.dto.VisitDto;
+import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
+import org.springframework.samples.petclinic.service.ClinicService;
+
+import java.net.URI;
+import java.time.LocalDate;
+import java.util.List;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertNull;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.ArgumentMatchers.anyInt;
+import static org.mockito.ArgumentMatchers.anyString;
+import static org.mockito.Mockito.doAnswer;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.verifyNoInteractions;
+import static org.mockito.Mockito.when;
+
+@ExtendWith(MockitoExtension.class)
+class OwnerRestControllerUnitTests {
+
+    @Mock
+    private ClinicService clinicService;
+
+    @Mock
+    private OwnerMapper ownerMapper;
+
+    @Mock
+    private PetMapper petMapper;
+
+    @Mock
+    private VisitMapper visitMapper;
+
+    @InjectMocks
+    private OwnerRestController controller;
+
+    @Test
+    void listOwnersWithoutFilterReturnsNotFoundForEmptyResults() {
+        when(clinicService.findAllOwners()).thenReturn(List.of());
+
+        ResponseEntity<List<OwnerDto>> result = controller.listOwners(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
+        verifyNoInteractions(ownerMapper);
+        verify(clinicService, never()).findOwnerByLastName(anyString());
+    }
+
+    @Test
+    void listOwnersFiltersByLastNameAndMapsResults() {
+        Owner owner = new Owner();
+        OwnerDto dto = new OwnerDto();
+        List<Owner> owners = List.of(owner);
+        List<OwnerDto> dtos = List.of(dto);
+        when(clinicService.findOwnerByLastName("Garcia")).thenReturn(owners);
+        when(ownerMapper.toOwnerDtoCollection(owners)).thenReturn(dtos);
+
+        ResponseEntity<List<OwnerDto>> result = controller.listOwners("Garcia");
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertSame(dtos, result.getBody());
+        verify(clinicService, never()).findAllOwners();
+    }
+
+    @Test
+    void getOwnerReturnsNotFoundWhenOwnerDoesNotExist() {
+        when(clinicService.findOwnerById(99)).thenReturn(null);
+
+        ResponseEntity<OwnerDto> result = controller.getOwner(99);
+
+        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
+        assertNull(result.getBody());
+        verifyNoInteractions(ownerMapper);
+    }
+
+    @Test
+    void getOwnerReturnsMappedOwnerWhenFound() {
+        Owner owner = new Owner();
+        OwnerDto dto = new OwnerDto();
+        when(clinicService.findOwnerById(1)).thenReturn(owner);
+        when(ownerMapper.toOwnerDto(owner)).thenReturn(dto);
+
+        ResponseEntity<OwnerDto> result = controller.getOwner(1);
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertSame(dto, result.getBody());
+    }
+
+    @Test
+    void addOwnerReturnsLocationOfSavedOwner() {
+        OwnerFieldsDto fields = new OwnerFieldsDto();
+        Owner owner = new Owner();
+        OwnerDto dto = new OwnerDto();
+        when(ownerMapper.toOwner(fields)).thenReturn(owner);
+        doAnswer(invocation -> {
+            owner.setId(17);
+            return null;
+        }).when(clinicService).saveOwner(owner);
+        when(ownerMapper.toOwnerDto(owner)).thenReturn(dto);
+
+        ResponseEntity<OwnerDto> result = controller.addOwner(fields);
+
+        assertEquals(HttpStatus.CREATED, result.getStatusCode());
+        assertEquals(URI.create("/api/owners/17"), result.getHeaders().getLocation());
+        assertSame(dto, result.getBody());
+        verify(clinicService).saveOwner(owner);
+    }
+
+    @Test
+    void updateOwnerDoesNotSaveWhenOwnerDoesNotExist() {
+        when(clinicService.findOwnerById(99)).thenReturn(null);
+
+        ResponseEntity<OwnerDto> result = controller.updateOwner(99, new OwnerFieldsDto());
+
+        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
+        verify(clinicService, never()).saveOwner(any());
+        verifyNoInteractions(ownerMapper);
+    }
+
+    @Test
+    void updateOwnerCopiesFieldsAndSavesExistingOwner() {
+        Owner owner = new Owner();
+        OwnerDto dto = new OwnerDto();
+        OwnerFieldsDto fields = new OwnerFieldsDto("Ana", "Garcia", "Main 1", "Vic", "1234567890");
+        when(clinicService.findOwnerById(1)).thenReturn(owner);
+        when(ownerMapper.toOwnerDto(owner)).thenReturn(dto);
+
+        ResponseEntity<OwnerDto> result = controller.updateOwner(1, fields);
+
+        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
+        assertSame(dto, result.getBody());
+        assertEquals("Ana", owner.getFirstName());
+        assertEquals("Garcia", owner.getLastName());
+        assertEquals("Main 1", owner.getAddress());
+        assertEquals("Vic", owner.getCity());
+        assertEquals("1234567890", owner.getTelephone());
+        verify(clinicService).saveOwner(owner);
+    }
+
+    @Test
+    void deleteOwnerDoesNotDeleteWhenOwnerDoesNotExist() {
+        when(clinicService.findOwnerById(99)).thenReturn(null);
+
+        ResponseEntity<OwnerDto> result = controller.deleteOwner(99);
+
+        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
+        verify(clinicService, never()).deleteOwner(any());
+    }
+
+    @Test
+    void deleteOwnerDeletesExistingOwner() {
+        Owner owner = new Owner();
+        when(clinicService.findOwnerById(1)).thenReturn(owner);
+
+        ResponseEntity<OwnerDto> result = controller.deleteOwner(1);
+
+        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
+        verify(clinicService).deleteOwner(owner);
+    }
+
+    @Test
+    void getOwnersPetReturnsOnlyAPetBelongingToThatOwner() {
+        Owner owner = new Owner();
+        Pet pet = new Pet();
+        pet.setId(2);
+        owner.addPet(pet);
+        PetDto dto = new PetDto();
+        when(clinicService.findOwnerById(1)).thenReturn(owner);
+        when(petMapper.toPetDto(pet)).thenReturn(dto);
+
+        ResponseEntity<PetDto> found = controller.getOwnersPet(1, 2);
+        ResponseEntity<PetDto> missing = controller.getOwnersPet(1, 3);
+
+        assertEquals(HttpStatus.OK, found.getStatusCode());
+        assertSame(dto, found.getBody());
+        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
+        verify(petMapper).toPetDto(pet);
+    }
+
+    @Test
+    void addPetAssignsOwnerAndReturnsSavedPetLocation() {
+        PetFieldsDto fields = new PetFieldsDto();
+        Pet pet = new Pet();
+        PetType type = new PetType();
+        type.setId(3);
+        type.setName("client-supplied");
+        pet.setType(type);
+        PetDto dto = new PetDto();
+        when(petMapper.toPet(fields)).thenReturn(pet);
+        doAnswer(invocation -> {
+            pet.setId(8);
+            return null;
+        }).when(clinicService).savePet(pet);
+        when(petMapper.toPetDto(pet)).thenReturn(dto);
+
+        ResponseEntity<PetDto> result = controller.addPetToOwner(7, fields);
+
+        assertEquals(HttpStatus.CREATED, result.getStatusCode());
+        assertEquals(URI.create("/api/pets/8"), result.getHeaders().getLocation());
+        assertSame(dto, result.getBody());
+        assertEquals(7, pet.getOwner().getId());
+        assertNull(pet.getType().getName());
+        verify(clinicService).savePet(pet);
+    }
+
+    @Test
+    void updateOwnersPetDoesNotLookUpOrSavePetWhenOwnerMissing() {
+        when(clinicService.findOwnerById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND,
+            controller.updateOwnersPet(99, 2, new PetFieldsDto()).getStatusCode());
+        verify(clinicService, never()).findPetById(anyInt());
+        verify(clinicService, never()).savePet(any());
+    }
+
+    @Test
+    void updateOwnersPetDoesNotSaveWhenPetMissing() {
+        when(clinicService.findOwnerById(1)).thenReturn(new Owner());
+        when(clinicService.findPetById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND,
+            controller.updateOwnersPet(1, 99, new PetFieldsDto()).getStatusCode());
+        verify(clinicService, never()).savePet(any());
+    }
+
+    @Test
+    void updateOwnersPetCopiesFieldsAndSaves() {
+        Pet pet = new Pet();
+        PetType type = new PetType();
+        PetTypeDto typeDto = new PetTypeDto();
+        PetFieldsDto fields = new PetFieldsDto("Milo", LocalDate.of(2020, 5, 6), typeDto);
+        when(clinicService.findOwnerById(1)).thenReturn(new Owner());
+        when(clinicService.findPetById(2)).thenReturn(pet);
+        when(petMapper.toPetType(typeDto)).thenReturn(type);
+
+        assertEquals(HttpStatus.NO_CONTENT, controller.updateOwnersPet(1, 2, fields).getStatusCode());
+        assertEquals("Milo", pet.getName());
+        assertEquals(fields.getBirthDate(), pet.getBirthDate());
+        assertSame(type, pet.getType());
+        verify(clinicService).savePet(pet);
+    }
+
+    @Test
+    void addVisitAssignsPetAndReturnsSavedVisitLocation() {
+        VisitFieldsDto fields = new VisitFieldsDto();
+        Visit visit = new Visit();
+        VisitDto dto = new VisitDto();
+        when(visitMapper.toVisit(fields)).thenReturn(visit);
+        doAnswer(invocation -> {
+            visit.setId(9);
+            return null;
+        }).when(clinicService).saveVisit(visit);
+        when(visitMapper.toVisitDto(visit)).thenReturn(dto);
+
+        ResponseEntity<VisitDto> result = controller.addVisitToOwner(1, 2, fields);
+
+        assertEquals(HttpStatus.CREATED, result.getStatusCode());
+        assertEquals(URI.create("/api/visits/9"), result.getHeaders().getLocation());
+        assertSame(dto, result.getBody());
+        assertEquals(2, visit.getPet().getId());
+        verify(clinicService).saveVisit(visit);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/controller/PetRestControllerUnitTests.java b/src/test/java/org/springframework/samples/petclinic/rest/controller/PetRestControllerUnitTests.java
new file mode 100644
index 0000000..0368be3
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/controller/PetRestControllerUnitTests.java
@@ -0,0 +1,126 @@
+package org.springframework.samples.petclinic.rest.controller;
+
+import java.time.LocalDate;
+import java.util.List;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.http.HttpStatus;
+import org.springframework.http.ResponseEntity;
+import org.springframework.samples.petclinic.mapper.PetMapper;
+import org.springframework.samples.petclinic.model.Pet;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.rest.dto.PetDto;
+import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
+import org.springframework.samples.petclinic.service.ClinicService;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+
+@ExtendWith(MockitoExtension.class)
+class PetRestControllerUnitTests {
+    @Mock
+    private ClinicService service;
+    @Mock
+    private PetMapper mapper;
+    @InjectMocks
+    private PetRestController controller;
+
+    @Test
+    void missingPetReturnsNotFound() {
+        when(service.findPetById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.getPet(99).getStatusCode());
+        verify(mapper).toPetDto(null);
+    }
+
+    @Test
+    void existingPetReturnsMappedValue() {
+        Pet pet = new Pet();
+        PetDto dto = new PetDto();
+        when(service.findPetById(1)).thenReturn(pet);
+        when(mapper.toPetDto(pet)).thenReturn(dto);
+
+        ResponseEntity<PetDto> result = controller.getPet(1);
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertSame(dto, result.getBody());
+    }
+
+    @Test
+    void emptyListReturnsNotFound() {
+        when(service.findAllPets()).thenReturn(List.of());
+        when(mapper.toPetsDto(List.of())).thenReturn(List.of());
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.listPets().getStatusCode());
+    }
+
+    @Test
+    void listReturnsMappedPets() {
+        Pet pet = new Pet();
+        PetDto dto = new PetDto();
+        when(service.findAllPets()).thenReturn(List.of(pet));
+        when(mapper.toPetsDto(List.of(pet))).thenReturn(List.of(dto));
+
+        ResponseEntity<List<PetDto>> result = controller.listPets();
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertEquals(List.of(dto), result.getBody());
+    }
+
+    @Test
+    void updateMissingPetDoesNotSave() {
+        when(service.findPetById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.updatePet(99, new PetDto()).getStatusCode());
+        verify(service, never()).savePet(any());
+    }
+
+    @Test
+    void updateExistingPetCopiesFieldsAndSaves() {
+        Pet pet = new Pet();
+        PetType type = new PetType();
+        PetTypeDto typeDto = new PetTypeDto();
+        PetDto input = new PetDto();
+        input.setName("Milo");
+        input.setBirthDate(LocalDate.of(2020, 5, 6));
+        input.setType(typeDto);
+        PetDto output = new PetDto();
+        when(service.findPetById(1)).thenReturn(pet);
+        when(mapper.toPetType(typeDto)).thenReturn(type);
+        when(mapper.toPetDto(pet)).thenReturn(output);
+
+        ResponseEntity<PetDto> result = controller.updatePet(1, input);
+
+        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
+        assertSame(output, result.getBody());
+        assertEquals("Milo", pet.getName());
+        assertEquals(input.getBirthDate(), pet.getBirthDate());
+        assertSame(type, pet.getType());
+        verify(service).savePet(pet);
+    }
+
+    @Test
+    void deleteMissingPetDoesNotDelete() {
+        when(service.findPetById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.deletePet(99).getStatusCode());
+        verify(service, never()).deletePet(any());
+    }
+
+    @Test
+    void deleteExistingPetReturnsNoContent() {
+        Pet pet = new Pet();
+        when(service.findPetById(1)).thenReturn(pet);
+
+        assertEquals(HttpStatus.NO_CONTENT, controller.deletePet(1).getStatusCode());
+        verify(service).deletePet(pet);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/controller/PetTypeRestControllerUnitTests.java b/src/test/java/org/springframework/samples/petclinic/rest/controller/PetTypeRestControllerUnitTests.java
new file mode 100644
index 0000000..ded9af6
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/controller/PetTypeRestControllerUnitTests.java
@@ -0,0 +1,146 @@
+package org.springframework.samples.petclinic.rest.controller;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.http.HttpStatus;
+import org.springframework.http.ResponseEntity;
+import org.springframework.samples.petclinic.mapper.PetTypeMapper;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
+import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
+import org.springframework.samples.petclinic.service.ClinicService;
+
+import java.net.URI;
+import java.util.List;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertNull;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.Mockito.doAnswer;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.verifyNoInteractions;
+import static org.mockito.Mockito.when;
+
+@ExtendWith(MockitoExtension.class)
+class PetTypeRestControllerUnitTests {
+
+    @Mock
+    private ClinicService clinicService;
+    @Mock
+    private PetTypeMapper petTypeMapper;
+    @InjectMocks
+    private PetTypeRestController controller;
+
+    @Test
+    void emptyListReturnsNotFoundWithoutMapping() {
+        when(clinicService.findAllPetTypes()).thenReturn(List.of());
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.listPetTypes().getStatusCode());
+        verifyNoInteractions(petTypeMapper);
+    }
+
+    @Test
+    void listReturnsMappedPetTypes() {
+        PetType type = new PetType();
+        PetTypeDto dto = new PetTypeDto();
+        when(clinicService.findAllPetTypes()).thenReturn(List.of(type));
+        when(petTypeMapper.toPetTypeDtos(List.of(type))).thenReturn(List.of(dto));
+
+        ResponseEntity<List<PetTypeDto>> response = controller.listPetTypes();
+
+        assertEquals(HttpStatus.OK, response.getStatusCode());
+        assertEquals(List.of(dto), response.getBody());
+    }
+
+    @Test
+    void missingPetTypeReturnsNotFoundWithoutMapping() {
+        when(clinicService.findPetTypeById(99)).thenReturn(null);
+
+        ResponseEntity<PetTypeDto> response = controller.getPetType(99);
+
+        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
+        assertNull(response.getBody());
+        verifyNoInteractions(petTypeMapper);
+    }
+
+    @Test
+    void existingPetTypeReturnsMappedValue() {
+        PetType type = new PetType();
+        PetTypeDto dto = new PetTypeDto();
+        when(clinicService.findPetTypeById(1)).thenReturn(type);
+        when(petTypeMapper.toPetTypeDto(type)).thenReturn(dto);
+
+        ResponseEntity<PetTypeDto> response = controller.getPetType(1);
+
+        assertEquals(HttpStatus.OK, response.getStatusCode());
+        assertSame(dto, response.getBody());
+    }
+
+    @Test
+    void creationReturnsLocationOfSavedPetType() {
+        PetTypeFieldsDto fields = new PetTypeFieldsDto();
+        PetType type = new PetType();
+        PetTypeDto dto = new PetTypeDto();
+        when(petTypeMapper.toPetType(fields)).thenReturn(type);
+        doAnswer(invocation -> {
+            type.setId(12);
+            return null;
+        }).when(clinicService).savePetType(type);
+        when(petTypeMapper.toPetTypeDto(type)).thenReturn(dto);
+
+        ResponseEntity<PetTypeDto> response = controller.addPetType(fields);
+
+        assertEquals(HttpStatus.CREATED, response.getStatusCode());
+        assertEquals(URI.create("/api/pettypes/12"), response.getHeaders().getLocation());
+        assertSame(dto, response.getBody());
+        verify(clinicService).savePetType(type);
+    }
+
+    @Test
+    void updateMissingPetTypeDoesNotSave() {
+        when(clinicService.findPetTypeById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.updatePetType(99, new PetTypeDto()).getStatusCode());
+        verify(clinicService, never()).savePetType(any());
+    }
+
+    @Test
+    void updateChangesNameOfExistingPetType() {
+        PetType type = new PetType();
+        type.setName("old");
+        PetTypeDto fields = new PetTypeDto();
+        fields.setName("cat");
+        PetTypeDto result = new PetTypeDto();
+        when(clinicService.findPetTypeById(1)).thenReturn(type);
+        when(petTypeMapper.toPetTypeDto(type)).thenReturn(result);
+
+        ResponseEntity<PetTypeDto> response = controller.updatePetType(1, fields);
+
+        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
+        assertEquals("cat", type.getName());
+        assertSame(result, response.getBody());
+        verify(clinicService).savePetType(type);
+    }
+
+    @Test
+    void deleteMissingPetTypeDoesNotDelete() {
+        when(clinicService.findPetTypeById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.deletePetType(99).getStatusCode());
+        verify(clinicService, never()).deletePetType(any());
+    }
+
+    @Test
+    void deleteExistingPetTypeReturnsNoContent() {
+        PetType type = new PetType();
+        when(clinicService.findPetTypeById(1)).thenReturn(type);
+
+        assertEquals(HttpStatus.NO_CONTENT, controller.deletePetType(1).getStatusCode());
+        verify(clinicService).deletePetType(type);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/controller/SpecialtyRestControllerUnitTests.java b/src/test/java/org/springframework/samples/petclinic/rest/controller/SpecialtyRestControllerUnitTests.java
new file mode 100644
index 0000000..6b0c301
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/controller/SpecialtyRestControllerUnitTests.java
@@ -0,0 +1,138 @@
+package org.springframework.samples.petclinic.rest.controller;
+
+import java.net.URI;
+import java.util.List;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.http.HttpStatus;
+import org.springframework.http.ResponseEntity;
+import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
+import org.springframework.samples.petclinic.model.Specialty;
+import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
+import org.springframework.samples.petclinic.service.ClinicService;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.Mockito.doAnswer;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+
+@ExtendWith(MockitoExtension.class)
+class SpecialtyRestControllerUnitTests {
+    @Mock
+    private ClinicService service;
+    @Mock
+    private SpecialtyMapper mapper;
+    @InjectMocks
+    private SpecialtyRestController controller;
+
+    @Test
+    void emptyListReturnsNotFound() {
+        when(service.findAllSpecialties()).thenReturn(List.of());
+        when(mapper.toSpecialtyDtos(List.of())).thenReturn(List.of());
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.listSpecialties().getStatusCode());
+    }
+
+    @Test
+    void listReturnsMappedSpecialties() {
+        Specialty specialty = new Specialty();
+        SpecialtyDto dto = new SpecialtyDto();
+        when(service.findAllSpecialties()).thenReturn(List.of(specialty));
+        when(mapper.toSpecialtyDtos(List.of(specialty))).thenReturn(List.of(dto));
+
+        ResponseEntity<List<SpecialtyDto>> result = controller.listSpecialties();
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertEquals(List.of(dto), result.getBody());
+    }
+
+    @Test
+    void missingSpecialtyReturnsNotFound() {
+        when(service.findSpecialtyById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.getSpecialty(99).getStatusCode());
+        verify(mapper, never()).toSpecialtyDto(any());
+    }
+
+    @Test
+    void existingSpecialtyReturnsMappedValue() {
+        Specialty specialty = new Specialty();
+        SpecialtyDto dto = new SpecialtyDto();
+        when(service.findSpecialtyById(1)).thenReturn(specialty);
+        when(mapper.toSpecialtyDto(specialty)).thenReturn(dto);
+
+        ResponseEntity<SpecialtyDto> result = controller.getSpecialty(1);
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertSame(dto, result.getBody());
+    }
+
+    @Test
+    void createReturnsSavedSpecialtyLocation() {
+        SpecialtyDto input = new SpecialtyDto();
+        SpecialtyDto output = new SpecialtyDto();
+        Specialty specialty = new Specialty();
+        when(mapper.toSpecialty(input)).thenReturn(specialty);
+        doAnswer(invocation -> {
+            specialty.setId(42);
+            return null;
+        }).when(service).saveSpecialty(specialty);
+        when(mapper.toSpecialtyDto(specialty)).thenReturn(output);
+
+        ResponseEntity<SpecialtyDto> result = controller.addSpecialty(input);
+
+        assertEquals(HttpStatus.CREATED, result.getStatusCode());
+        assertEquals(URI.create("/api/specialties/42"), result.getHeaders().getLocation());
+        assertSame(output, result.getBody());
+        verify(service).saveSpecialty(specialty);
+    }
+
+    @Test
+    void updateMissingSpecialtyDoesNotSave() {
+        when(service.findSpecialtyById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.updateSpecialty(99, new SpecialtyDto()).getStatusCode());
+        verify(service, never()).saveSpecialty(any());
+    }
+
+    @Test
+    void updateExistingSpecialtyChangesName() {
+        Specialty specialty = new Specialty();
+        SpecialtyDto input = new SpecialtyDto();
+        input.setName("surgery");
+        SpecialtyDto output = new SpecialtyDto();
+        when(service.findSpecialtyById(1)).thenReturn(specialty);
+        when(mapper.toSpecialtyDto(specialty)).thenReturn(output);
+
+        ResponseEntity<SpecialtyDto> result = controller.updateSpecialty(1, input);
+
+        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
+        assertEquals("surgery", specialty.getName());
+        assertSame(output, result.getBody());
+        verify(service).saveSpecialty(specialty);
+    }
+
+    @Test
+    void deleteMissingSpecialtyDoesNotDelete() {
+        when(service.findSpecialtyById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.deleteSpecialty(99).getStatusCode());
+        verify(service, never()).deleteSpecialty(any());
+    }
+
+    @Test
+    void deleteExistingSpecialtyReturnsNoContent() {
+        Specialty specialty = new Specialty();
+        when(service.findSpecialtyById(1)).thenReturn(specialty);
+
+        assertEquals(HttpStatus.NO_CONTENT, controller.deleteSpecialty(1).getStatusCode());
+        verify(service).deleteSpecialty(specialty);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/controller/VetRestControllerUnitTests.java b/src/test/java/org/springframework/samples/petclinic/rest/controller/VetRestControllerUnitTests.java
new file mode 100644
index 0000000..8b7e6d9
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/controller/VetRestControllerUnitTests.java
@@ -0,0 +1,200 @@
+package org.springframework.samples.petclinic.rest.controller;
+
+import java.util.List;
+import java.util.Set;
+
+import org.junit.jupiter.api.BeforeEach;
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.http.HttpStatus;
+import org.springframework.http.ResponseEntity;
+import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
+import org.springframework.samples.petclinic.mapper.VetMapper;
+import org.springframework.samples.petclinic.model.Specialty;
+import org.springframework.samples.petclinic.model.Vet;
+import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
+import org.springframework.samples.petclinic.rest.dto.VetDto;
+import org.springframework.samples.petclinic.service.ClinicService;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertNull;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+
+/**
+ * Pruebas unitarias de VetRestController: el controlador se invoca directamente
+ * con servicio y mapeadores simulados (sin HTTP ni seguridad de Spring).
+ */
+@ExtendWith(MockitoExtension.class)
+class VetRestControllerUnitTests {
+
+    @Mock
+    private ClinicService service;
+    @Mock
+    private VetMapper vetMapper;
+    @Mock
+    private SpecialtyMapper specialtyMapper;
+
+    private VetRestController controller;
+
+    @BeforeEach
+    void setUp() {
+        controller = new VetRestController(service, vetMapper, specialtyMapper);
+    }
+
+    private static Specialty specialty(int id, String name) {
+        Specialty specialty = new Specialty();
+        specialty.setId(id);
+        specialty.setName(name);
+        return specialty;
+    }
+
+    @Test
+    void listWithoutVetsReturnsNotFound() {
+        when(service.findAllVets()).thenReturn(List.of());
+        when(vetMapper.toVetDtos(List.of())).thenReturn(List.of());
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.listVets().getStatusCode());
+    }
+
+    @Test
+    void listWithVetsReturnsMappedVets() {
+        Vet vet = new Vet();
+        VetDto dto = new VetDto();
+        when(service.findAllVets()).thenReturn(List.of(vet));
+        when(vetMapper.toVetDtos(List.of(vet))).thenReturn(List.of(dto));
+
+        ResponseEntity<List<VetDto>> result = controller.listVets();
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertEquals(List.of(dto), result.getBody());
+    }
+
+    @Test
+    void getMissingVetReturnsNotFoundWithoutMapping() {
+        when(service.findVetById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.getVet(99).getStatusCode());
+        verify(vetMapper, never()).toVetDto(any());
+    }
+
+    @Test
+    void getExistingVetReturnsMappedVet() {
+        Vet vet = new Vet();
+        VetDto dto = new VetDto();
+        when(service.findVetById(1)).thenReturn(vet);
+        when(vetMapper.toVetDto(vet)).thenReturn(dto);
+
+        ResponseEntity<VetDto> result = controller.getVet(1);
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertSame(dto, result.getBody());
+    }
+
+    @Test
+    void addVetWithoutSpecialtiesSavesAndReturnsLocation() {
+        VetDto input = new VetDto();
+        Vet vet = new Vet();
+        vet.setId(12);
+        when(vetMapper.toVet(input)).thenReturn(vet);
+
+        ResponseEntity<VetDto> result = controller.addVet(input);
+
+        assertEquals(HttpStatus.CREATED, result.getStatusCode());
+        assertEquals("/api/vets/12", result.getHeaders().getLocation().toString());
+        verify(service, never()).findSpecialtiesByNameIn(any());
+        verify(service).saveVet(vet);
+    }
+
+    @Test
+    void addVetReplacesSpecialtiesWithStoredOnes() {
+        VetDto input = new VetDto();
+        Vet vet = new Vet();
+        vet.addSpecialty(specialty(0, "surgery"));
+        Specialty stored = specialty(3, "surgery");
+        when(vetMapper.toVet(input)).thenReturn(vet);
+        when(service.findSpecialtiesByNameIn(Set.of("surgery"))).thenReturn(List.of(stored));
+
+        controller.addVet(input);
+
+        // Riesgo: guardar especialidades sin ID crearia duplicados en lugar de enlazar las existentes.
+        assertEquals(List.of(stored), vet.getSpecialties());
+        verify(service).saveVet(vet);
+    }
+
+    @Test
+    void updateMissingVetDoesNotSave() {
+        when(service.findVetById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.updateVet(99, new VetDto()).getStatusCode());
+        verify(service, never()).saveVet(any());
+    }
+
+    @Test
+    void updateVetCopiesNamesAndResolvesSpecialties() {
+        Vet current = new Vet();
+        current.setFirstName("Old");
+        current.setLastName("Name");
+        current.addSpecialty(specialty(1, "dentistry"));
+        VetDto input = new VetDto();
+        input.setFirstName("Ana");
+        input.setLastName("Garcia");
+        SpecialtyDto radiologyDto = new SpecialtyDto();
+        radiologyDto.setName("radiology");
+        input.setSpecialties(List.of(radiologyDto));
+        Specialty stored = specialty(2, "radiology");
+        when(service.findVetById(1)).thenReturn(current);
+        when(specialtyMapper.toSpecialtys(input.getSpecialties())).thenReturn(List.of(specialty(0, "radiology")));
+        when(service.findSpecialtiesByNameIn(Set.of("radiology"))).thenReturn(List.of(stored));
+
+        ResponseEntity<VetDto> result = controller.updateVet(1, input);
+
+        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
+        assertEquals("Ana", current.getFirstName());
+        assertEquals("Garcia", current.getLastName());
+        // La especialidad anterior se elimina y solo queda la guardada en base de datos.
+        assertEquals(List.of(stored), current.getSpecialties());
+        verify(service).saveVet(current);
+    }
+
+    @Test
+    void updateVetWithoutSpecialtiesClearsThem() {
+        Vet current = new Vet();
+        current.addSpecialty(specialty(1, "dentistry"));
+        VetDto input = new VetDto();
+        input.setSpecialties(List.of());
+        when(service.findVetById(1)).thenReturn(current);
+        when(specialtyMapper.toSpecialtys(List.of())).thenReturn(List.of());
+
+        controller.updateVet(1, input);
+
+        assertEquals(0, current.getNrOfSpecialties());
+        verify(service, never()).findSpecialtiesByNameIn(any());
+        verify(service).saveVet(current);
+    }
+
+    @Test
+    void deleteMissingVetDoesNotDelete() {
+        when(service.findVetById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.deleteVet(99).getStatusCode());
+        verify(service, never()).deleteVet(any());
+    }
+
+    @Test
+    void deleteExistingVetReturnsNoContent() {
+        Vet vet = new Vet();
+        when(service.findVetById(1)).thenReturn(vet);
+
+        ResponseEntity<VetDto> result = controller.deleteVet(1);
+
+        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
+        assertNull(result.getBody());
+        verify(service).deleteVet(vet);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/rest/controller/VisitRestControllerUnitTests.java b/src/test/java/org/springframework/samples/petclinic/rest/controller/VisitRestControllerUnitTests.java
new file mode 100644
index 0000000..6cfdc2e
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/rest/controller/VisitRestControllerUnitTests.java
@@ -0,0 +1,144 @@
+package org.springframework.samples.petclinic.rest.controller;
+
+import java.net.URI;
+import java.time.LocalDate;
+import java.util.List;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.http.HttpStatus;
+import org.springframework.http.ResponseEntity;
+import org.springframework.samples.petclinic.mapper.VisitMapper;
+import org.springframework.samples.petclinic.model.Visit;
+import org.springframework.samples.petclinic.rest.dto.VisitDto;
+import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
+import org.springframework.samples.petclinic.service.ClinicService;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.Mockito.doAnswer;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.verifyNoInteractions;
+import static org.mockito.Mockito.when;
+
+@ExtendWith(MockitoExtension.class)
+class VisitRestControllerUnitTests {
+    @Mock
+    private ClinicService service;
+    @Mock
+    private VisitMapper mapper;
+    @InjectMocks
+    private VisitRestController controller;
+
+    @Test
+    void emptyListReturnsNotFound() {
+        when(service.findAllVisits()).thenReturn(List.of());
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.listVisits().getStatusCode());
+        verifyNoInteractions(mapper);
+    }
+
+    @Test
+    void listReturnsMappedVisits() {
+        Visit visit = new Visit();
+        VisitDto dto = new VisitDto();
+        when(service.findAllVisits()).thenReturn(List.of(visit));
+        when(mapper.toVisitsDto(List.of(visit))).thenReturn(List.of(dto));
+
+        ResponseEntity<List<VisitDto>> result = controller.listVisits();
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertEquals(List.of(dto), result.getBody());
+    }
+
+    @Test
+    void missingVisitReturnsNotFound() {
+        when(service.findVisitById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.getVisit(99).getStatusCode());
+        verifyNoInteractions(mapper);
+    }
+
+    @Test
+    void existingVisitReturnsMappedValue() {
+        Visit visit = new Visit();
+        VisitDto dto = new VisitDto();
+        when(service.findVisitById(1)).thenReturn(visit);
+        when(mapper.toVisitDto(visit)).thenReturn(dto);
+
+        ResponseEntity<VisitDto> result = controller.getVisit(1);
+
+        assertEquals(HttpStatus.OK, result.getStatusCode());
+        assertSame(dto, result.getBody());
+    }
+
+    @Test
+    void createReturnsSavedVisitLocation() {
+        VisitDto input = new VisitDto();
+        VisitDto output = new VisitDto();
+        Visit visit = new Visit();
+        when(mapper.toVisit(input)).thenReturn(visit);
+        doAnswer(invocation -> {
+            visit.setId(42);
+            return null;
+        }).when(service).saveVisit(visit);
+        when(mapper.toVisitDto(visit)).thenReturn(output);
+
+        ResponseEntity<VisitDto> result = controller.addVisit(input);
+
+        assertEquals(HttpStatus.CREATED, result.getStatusCode());
+        assertEquals(URI.create("/api/visits/42"), result.getHeaders().getLocation());
+        assertSame(output, result.getBody());
+        verify(service).saveVisit(visit);
+    }
+
+    @Test
+    void updateMissingVisitDoesNotSave() {
+        when(service.findVisitById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.updateVisit(99, new VisitFieldsDto()).getStatusCode());
+        verify(service, never()).saveVisit(any());
+    }
+
+    @Test
+    void updateExistingVisitCopiesDateAndDescription() {
+        Visit visit = new Visit();
+        VisitFieldsDto input = new VisitFieldsDto();
+        // Fecha pasada: Visit se inicializa con la fecha actual (mutante PIT superviviente).
+        input.setDate(LocalDate.of(2019, 3, 4));
+        input.setDescription("Check-up");
+        VisitDto output = new VisitDto();
+        when(service.findVisitById(1)).thenReturn(visit);
+        when(mapper.toVisitDto(visit)).thenReturn(output);
+
+        ResponseEntity<VisitDto> result = controller.updateVisit(1, input);
+
+        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
+        assertSame(output, result.getBody());
+        assertEquals(input.getDate(), visit.getDate());
+        assertEquals("Check-up", visit.getDescription());
+        verify(service).saveVisit(visit);
+    }
+
+    @Test
+    void deleteMissingVisitDoesNotDelete() {
+        when(service.findVisitById(99)).thenReturn(null);
+
+        assertEquals(HttpStatus.NOT_FOUND, controller.deleteVisit(99).getStatusCode());
+        verify(service, never()).deleteVisit(any());
+    }
+
+    @Test
+    void deleteExistingVisitReturnsNoContent() {
+        Visit visit = new Visit();
+        when(service.findVisitById(1)).thenReturn(visit);
+
+        assertEquals(HttpStatus.NO_CONTENT, controller.deleteVisit(1).getStatusCode());
+        verify(service).deleteVisit(visit);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/service/ClinicServiceDelegationUnitTests.java b/src/test/java/org/springframework/samples/petclinic/service/ClinicServiceDelegationUnitTests.java
new file mode 100644
index 0000000..ad926cb
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/service/ClinicServiceDelegationUnitTests.java
@@ -0,0 +1,152 @@
+package org.springframework.samples.petclinic.service;
+
+import java.util.Collection;
+import java.util.List;
+import java.util.Set;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.dao.EmptyResultDataAccessException;
+import org.springframework.samples.petclinic.model.Owner;
+import org.springframework.samples.petclinic.model.Pet;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.model.Specialty;
+import org.springframework.samples.petclinic.model.Vet;
+import org.springframework.samples.petclinic.model.Visit;
+import org.springframework.samples.petclinic.repository.OwnerRepository;
+import org.springframework.samples.petclinic.repository.PetRepository;
+import org.springframework.samples.petclinic.repository.PetTypeRepository;
+import org.springframework.samples.petclinic.repository.SpecialtyRepository;
+import org.springframework.samples.petclinic.repository.VetRepository;
+import org.springframework.samples.petclinic.repository.VisitRepository;
+
+import static org.junit.jupiter.api.Assertions.assertNull;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+
+/**
+ * Comprueba que ClinicServiceImpl delega cada operacion en el repositorio correcto
+ * y devuelve exactamente su resultado. Riesgo cubierto: confundir repositorios o
+ * perder el resultado (p. ej. devolver null o una coleccion distinta).
+ */
+@ExtendWith(MockitoExtension.class)
+class ClinicServiceDelegationUnitTests {
+
+    @Mock
+    private PetRepository petRepository;
+    @Mock
+    private VetRepository vetRepository;
+    @Mock
+    private OwnerRepository ownerRepository;
+    @Mock
+    private VisitRepository visitRepository;
+    @Mock
+    private SpecialtyRepository specialtyRepository;
+    @Mock
+    private PetTypeRepository petTypeRepository;
+
+    @InjectMocks
+    private ClinicServiceImpl service;
+
+    @Test
+    void findersReturnTheRepositoryResult() {
+        Pet pet = new Pet();
+        Visit visit = new Visit();
+        Vet vet = new Vet();
+        PetType type = new PetType();
+        Specialty specialty = new Specialty();
+        when(petRepository.findById(1)).thenReturn(pet);
+        when(visitRepository.findById(2)).thenReturn(visit);
+        when(vetRepository.findById(3)).thenReturn(vet);
+        when(petTypeRepository.findById(4)).thenReturn(type);
+        when(specialtyRepository.findById(5)).thenReturn(specialty);
+
+        assertSame(pet, service.findPetById(1));
+        assertSame(visit, service.findVisitById(2));
+        assertSame(vet, service.findVetById(3));
+        assertSame(type, service.findPetTypeById(4));
+        assertSame(specialty, service.findSpecialtyById(5));
+    }
+
+    @Test
+    void missingEntitiesAreReturnedAsNull() {
+        when(visitRepository.findById(9)).thenThrow(new EmptyResultDataAccessException(1));
+        when(vetRepository.findById(9)).thenThrow(new EmptyResultDataAccessException(1));
+
+        assertNull(service.findVisitById(9));
+        assertNull(service.findVetById(9));
+    }
+
+    @Test
+    void collectionQueriesReturnTheRepositoryCollections() {
+        Collection<Pet> pets = List.of(new Pet());
+        Collection<Visit> visits = List.of(new Visit());
+        Collection<Vet> vets = List.of(new Vet());
+        Collection<Owner> owners = List.of(new Owner());
+        Collection<PetType> types = List.of(new PetType());
+        Collection<Specialty> specialties = List.of(new Specialty());
+        List<Specialty> named = List.of(new Specialty());
+        List<PetType> petTypes = List.of(new PetType());
+        List<Visit> petVisits = List.of(new Visit());
+        when(petRepository.findAll()).thenReturn(pets);
+        when(visitRepository.findAll()).thenReturn(visits);
+        when(vetRepository.findAll()).thenReturn(vets);
+        when(ownerRepository.findAll()).thenReturn(owners);
+        when(petTypeRepository.findAll()).thenReturn(types);
+        when(specialtyRepository.findAll()).thenReturn(specialties);
+        when(petRepository.findPetTypes()).thenReturn(petTypes);
+        when(ownerRepository.findByLastName("Davis")).thenReturn(owners);
+        when(visitRepository.findByPetId(7)).thenReturn(petVisits);
+        when(specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery"))).thenReturn(named);
+
+        assertSame(pets, service.findAllPets());
+        assertSame(visits, service.findAllVisits());
+        assertSame(vets, service.findAllVets());
+        assertSame(vets, service.findVets());
+        assertSame(owners, service.findAllOwners());
+        assertSame(types, service.findAllPetTypes());
+        assertSame(specialties, service.findAllSpecialties());
+        assertSame(petTypes, service.findPetTypes());
+        assertSame(owners, service.findOwnerByLastName("Davis"));
+        assertSame(petVisits, service.findVisitsByPetId(7));
+        assertSame(named, service.findSpecialtiesByNameIn(Set.of("surgery")));
+    }
+
+    @Test
+    void writeOperationsUseTheMatchingRepository() {
+        Pet pet = new Pet();
+        Visit visit = new Visit();
+        Vet vet = new Vet();
+        Owner owner = new Owner();
+        PetType type = new PetType();
+        Specialty specialty = new Specialty();
+
+        service.deletePet(pet);
+        service.saveVisit(visit);
+        service.deleteVisit(visit);
+        service.saveVet(vet);
+        service.deleteVet(vet);
+        service.saveOwner(owner);
+        service.deleteOwner(owner);
+        service.savePetType(type);
+        service.deletePetType(type);
+        service.saveSpecialty(specialty);
+        service.deleteSpecialty(specialty);
+
+        verify(petRepository).delete(pet);
+        verify(visitRepository).save(visit);
+        verify(visitRepository).delete(visit);
+        verify(vetRepository).save(vet);
+        verify(vetRepository).delete(vet);
+        verify(ownerRepository).save(owner);
+        verify(ownerRepository).delete(owner);
+        verify(petTypeRepository).save(type);
+        verify(petTypeRepository).delete(type);
+        verify(specialtyRepository).save(specialty);
+        verify(specialtyRepository).delete(specialty);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/service/ClinicServiceUnitTests.java b/src/test/java/org/springframework/samples/petclinic/service/ClinicServiceUnitTests.java
new file mode 100644
index 0000000..f6ae73c
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/service/ClinicServiceUnitTests.java
@@ -0,0 +1,107 @@
+package org.springframework.samples.petclinic.service;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.dao.DataAccessResourceFailureException;
+import org.springframework.dao.EmptyResultDataAccessException;
+import org.springframework.orm.ObjectRetrievalFailureException;
+import org.springframework.samples.petclinic.model.Owner;
+import org.springframework.samples.petclinic.model.Pet;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.repository.OwnerRepository;
+import org.springframework.samples.petclinic.repository.PetRepository;
+import org.springframework.samples.petclinic.repository.PetTypeRepository;
+import org.springframework.samples.petclinic.repository.SpecialtyRepository;
+import org.springframework.samples.petclinic.repository.VetRepository;
+import org.springframework.samples.petclinic.repository.VisitRepository;
+
+import static org.junit.jupiter.api.Assertions.assertNull;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.junit.jupiter.api.Assertions.assertThrows;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+
+@ExtendWith(MockitoExtension.class)
+class ClinicServiceUnitTests {
+
+    @Mock
+    private PetRepository petRepository;
+    @Mock
+    private VetRepository vetRepository;
+    @Mock
+    private OwnerRepository ownerRepository;
+    @Mock
+    private VisitRepository visitRepository;
+    @Mock
+    private SpecialtyRepository specialtyRepository;
+    @Mock
+    private PetTypeRepository petTypeRepository;
+
+    @InjectMocks
+    private ClinicServiceImpl clinicService;
+
+    @Test
+    void missingOwnerReportedByJdbcIsReturnedAsNull() {
+        when(ownerRepository.findById(99)).thenThrow(new EmptyResultDataAccessException(1));
+
+        assertNull(clinicService.findOwnerById(99));
+    }
+
+    @Test
+    void missingPetReportedByJpaIsReturnedAsNull() {
+        when(petRepository.findById(99)).thenThrow(new ObjectRetrievalFailureException(Pet.class, 99));
+
+        assertNull(clinicService.findPetById(99));
+    }
+
+    @Test
+    void unexpectedDatabaseFailureIsNotMistakenForMissingOwner() {
+        DataAccessResourceFailureException failure = new DataAccessResourceFailureException("database unavailable");
+        when(ownerRepository.findById(1)).thenThrow(failure);
+
+        assertSame(failure, assertThrows(DataAccessResourceFailureException.class,
+            () -> clinicService.findOwnerById(1)));
+    }
+
+    @Test
+    void foundOwnerIsReturnedUnchanged() {
+        Owner owner = new Owner();
+        when(ownerRepository.findById(1)).thenReturn(owner);
+
+        assertSame(owner, clinicService.findOwnerById(1));
+    }
+
+    @Test
+    void savingPetResolvesItsTypeBeforePersisting() {
+        PetType selectedType = new PetType();
+        selectedType.setId(3);
+        PetType storedType = new PetType();
+        storedType.setId(3);
+        storedType.setName("dog");
+        Pet pet = new Pet();
+        pet.setType(selectedType);
+        when(petTypeRepository.findById(3)).thenReturn(storedType);
+
+        clinicService.savePet(pet);
+
+        assertSame(storedType, pet.getType());
+        verify(petRepository).save(pet);
+    }
+
+    @Test
+    void savingPetDoesNotPersistWhenTypeLookupFails() {
+        PetType selectedType = new PetType();
+        selectedType.setId(3);
+        Pet pet = new Pet();
+        pet.setType(selectedType);
+        DataAccessResourceFailureException failure = new DataAccessResourceFailureException("database unavailable");
+        when(petTypeRepository.findById(3)).thenThrow(failure);
+
+        assertSame(failure, assertThrows(DataAccessResourceFailureException.class, () -> clinicService.savePet(pet)));
+        verify(petRepository, never()).save(pet);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/service/UserServiceUnitTests.java b/src/test/java/org/springframework/samples/petclinic/service/UserServiceUnitTests.java
new file mode 100644
index 0000000..08e01f9
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/service/UserServiceUnitTests.java
@@ -0,0 +1,65 @@
+package org.springframework.samples.petclinic.service;
+
+import java.util.Set;
+
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+import org.springframework.samples.petclinic.model.Role;
+import org.springframework.samples.petclinic.model.User;
+import org.springframework.samples.petclinic.repository.UserRepository;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.junit.jupiter.api.Assertions.assertThrows;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+
+@ExtendWith(MockitoExtension.class)
+class UserServiceUnitTests {
+    @Mock
+    private UserRepository repository;
+    @InjectMocks
+    private UserServiceImpl service;
+
+    @Test
+    void rejectsUserWithoutRolesWithoutSaving() {
+        User user = new User();
+
+        assertThrows(IllegalArgumentException.class, () -> service.saveUser(user));
+        user.setRoles(Set.of());
+        assertThrows(IllegalArgumentException.class, () -> service.saveUser(user));
+        verify(repository, never()).save(any());
+    }
+
+    @Test
+    void prefixesRoleAndConnectsItToUserBeforeSaving() {
+        User user = new User();
+        user.addRole("OWNER_ADMIN");
+
+        service.saveUser(user);
+
+        Role role = user.getRoles().iterator().next();
+        assertEquals("ROLE_OWNER_ADMIN", role.getName());
+        assertSame(user, role.getUser());
+        verify(repository).save(user);
+    }
+
+    @Test
+    void preservesExistingPrefixAndRoleUser() {
+        User user = new User();
+        Role role = new Role();
+        role.setName("ROLE_ADMIN");
+        role.setUser(user);
+        user.setRoles(Set.of(role));
+
+        service.saveUser(user);
+
+        assertEquals("ROLE_ADMIN", role.getName());
+        assertSame(user, role.getUser());
+        verify(repository).save(user);
+    }
+}
diff --git a/src/test/java/org/springframework/samples/petclinic/service/clinicService/AbstractClinicServiceTests.java b/src/test/java/org/springframework/samples/petclinic/service/clinicService/AbstractClinicServiceTests.java
index fd5dfe4..841e5de 100644
--- a/src/test/java/org/springframework/samples/petclinic/service/clinicService/AbstractClinicServiceTests.java
+++ b/src/test/java/org/springframework/samples/petclinic/service/clinicService/AbstractClinicServiceTests.java
@@ -17,13 +17,20 @@ package org.springframework.samples.petclinic.service.clinicService;
 
 import org.junit.jupiter.api.Test;
 import org.springframework.beans.factory.annotation.Autowired;
+import org.springframework.samples.petclinic.model.Owner;
+import org.springframework.samples.petclinic.model.Pet;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.model.Specialty;
 import org.springframework.samples.petclinic.model.Vet;
+import org.springframework.samples.petclinic.model.Visit;
 import org.springframework.samples.petclinic.service.ClinicService;
 import org.springframework.samples.petclinic.util.EntityUtils;
 import org.springframework.test.context.ContextConfiguration;
 import org.springframework.transaction.annotation.Transactional;
 
 import java.util.Collection;
+import java.time.LocalDate;
+import java.util.Set;
 
 import static org.assertj.core.api.Assertions.assertThat;
 
@@ -112,5 +119,107 @@ abstract class AbstractClinicServiceTests {
         assertThat(vet).isNull();
     }
 
+    @Test
+    @Transactional
+    void shouldCreateFindUpdateAndDeleteOwner() {
+        Owner owner = new Owner();
+        owner.setFirstName("Test");
+        owner.setLastName("CoverageOwner");
+        owner.setAddress("Main 1");
+        owner.setCity("Vic");
+        owner.setTelephone("1234567890");
+
+        clinicService.saveOwner(owner);
+        assertThat(owner.getId()).isNotNull();
+        assertThat(clinicService.findOwnerById(owner.getId()).getCity()).isEqualTo("Vic");
+        assertThat(clinicService.findOwnerByLastName("CoverageOwner"))
+            .extracting(Owner::getId).contains(owner.getId());
+        assertThat(clinicService.findAllOwners()).extracting(Owner::getId).contains(owner.getId());
+
+        owner.setCity("Girona");
+        clinicService.saveOwner(owner);
+        assertThat(clinicService.findOwnerById(owner.getId()).getCity()).isEqualTo("Girona");
+        clinicService.deleteOwner(owner);
+        assertThat(clinicService.findOwnerById(owner.getId())).isNull();
+    }
+
+    @Test
+    @Transactional
+    void shouldCreateAndUpdatePetAndManageVisit() {
+        Owner owner = new Owner();
+        owner.setFirstName("Test");
+        owner.setLastName("CoveragePet");
+        owner.setAddress("Main 1");
+        owner.setCity("Vic");
+        owner.setTelephone("1234567890");
+        clinicService.saveOwner(owner);
+        PetType type = clinicService.findPetTypes().iterator().next();
+        Pet pet = new Pet();
+        pet.setName("Milo");
+        pet.setBirthDate(LocalDate.of(2020, 5, 6));
+        pet.setOwner(owner);
+        pet.setType(type);
+        clinicService.savePet(pet);
+
+        assertThat(pet.getId()).isNotNull();
+        assertThat(clinicService.findPetById(pet.getId()).getName()).isEqualTo("Milo");
+        assertThat(clinicService.findAllPets()).extracting(Pet::getId).contains(pet.getId());
+        pet.setName("Max");
+        clinicService.savePet(pet);
+        assertThat(clinicService.findPetById(pet.getId()).getName()).isEqualTo("Max");
+
+        Visit visit = new Visit();
+        visit.setPet(pet);
+        visit.setDate(LocalDate.of(2026, 12, 20));
+        visit.setDescription("Check-up");
+        clinicService.saveVisit(visit);
+        assertThat(visit.getId()).isNotNull();
+        assertThat(clinicService.findVisitById(visit.getId()).getDescription()).isEqualTo("Check-up");
+        assertThat(clinicService.findVisitsByPetId(pet.getId())).extracting(Visit::getId).contains(visit.getId());
+        assertThat(clinicService.findAllVisits()).extracting(Visit::getId).contains(visit.getId());
+        visit.setDescription("Vaccination");
+        clinicService.saveVisit(visit);
+        assertThat(clinicService.findVisitById(visit.getId()).getDescription()).isEqualTo("Vaccination");
+        clinicService.deleteVisit(visit);
+        assertThat(clinicService.findVisitById(visit.getId())).isNull();
+
+    }
+
+    @Test
+    @Transactional
+    void shouldCreateFindUpdateAndDeletePetType() {
+        PetType type = new PetType();
+        type.setName("coverage-type");
+        clinicService.savePetType(type);
+
+        assertThat(type.getId()).isNotNull();
+        assertThat(clinicService.findPetTypeById(type.getId()).getName()).isEqualTo("coverage-type");
+        assertThat(clinicService.findAllPetTypes()).extracting(PetType::getId).contains(type.getId());
+        type.setName("coverage-updated");
+        clinicService.savePetType(type);
+        assertThat(clinicService.findPetTypeById(type.getId()).getName()).isEqualTo("coverage-updated");
+        clinicService.deletePetType(type);
+        assertThat(clinicService.findPetTypeById(type.getId())).isNull();
+    }
+
+    @Test
+    @Transactional
+    void shouldCreateFindUpdateAndDeleteSpecialty() {
+        Specialty specialty = new Specialty();
+        specialty.setName("coverage-specialty");
+        clinicService.saveSpecialty(specialty);
+
+        assertThat(specialty.getId()).isNotNull();
+        assertThat(clinicService.findSpecialtyById(specialty.getId()).getName()).isEqualTo("coverage-specialty");
+        assertThat(clinicService.findAllSpecialties()).extracting(Specialty::getId).contains(specialty.getId());
+        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("coverage-specialty")))
+            .extracting(Specialty::getId).contains(specialty.getId());
+        specialty.setName("coverage-updated");
+        clinicService.saveSpecialty(specialty);
+        assertThat(clinicService.findSpecialtyById(specialty.getId()).getName()).isEqualTo("coverage-updated");
+        clinicService.deleteSpecialty(specialty);
+        assertThat(clinicService.findSpecialtyById(specialty.getId())).isNull();
+    }
+
     void clearCache() {}
 }
diff --git a/src/test/java/org/springframework/samples/petclinic/service/clinicService/ClinicServiceJdbcTests.java b/src/test/java/org/springframework/samples/petclinic/service/clinicService/ClinicServiceJdbcTests.java
index 43724aa..ffb44b0 100644
--- a/src/test/java/org/springframework/samples/petclinic/service/clinicService/ClinicServiceJdbcTests.java
+++ b/src/test/java/org/springframework/samples/petclinic/service/clinicService/ClinicServiceJdbcTests.java
@@ -15,8 +15,22 @@
  */
 package org.springframework.samples.petclinic.service.clinicService;
 
+import org.junit.jupiter.api.Test;
+import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.boot.test.context.SpringBootTest;
+import org.springframework.jdbc.core.JdbcTemplate;
+import org.springframework.samples.petclinic.model.Owner;
+import org.springframework.samples.petclinic.model.Pet;
+import org.springframework.samples.petclinic.model.PetType;
+import org.springframework.samples.petclinic.model.User;
+import org.springframework.samples.petclinic.model.Visit;
+import org.springframework.samples.petclinic.service.UserService;
 import org.springframework.test.context.ActiveProfiles;
+import org.springframework.transaction.annotation.Transactional;
+
+import java.time.LocalDate;
+
+import static org.assertj.core.api.Assertions.assertThat;
 
 /**
  * <p> Integration test using the jdbc profile.
@@ -29,4 +43,104 @@ import org.springframework.test.context.ActiveProfiles;
 @ActiveProfiles({"jdbc", "hsqldb"})
 class ClinicServiceJdbcTests extends AbstractClinicServiceTests {
 
+    @Autowired
+    private UserService userService;
+
+    @Autowired
+    private JdbcTemplate jdbc;
+
+    @Test
+    @Transactional
+    void shouldInsertAndUpdateUserAndRoles() {
+        User user = new User();
+        user.setUsername("coverage-test-user");
+        user.setPassword("initial-test-value");
+        user.setEnabled(true);
+        user.addRole("OWNER_ADMIN");
+
+        userService.saveUser(user);
+
+        assertThat(jdbc.queryForObject("SELECT enabled FROM users WHERE username = ?", Boolean.class,
+            user.getUsername())).isTrue();
+        assertThat(jdbc.queryForList("SELECT role FROM roles WHERE username = ?", String.class,
+            user.getUsername())).containsExactly("ROLE_OWNER_ADMIN");
+
+        User replacement = new User();
+        replacement.setUsername(user.getUsername());
+        replacement.setPassword("updated-test-value");
+        replacement.setEnabled(false);
+        replacement.addRole("VET_ADMIN");
+        userService.saveUser(replacement);
+
+        assertThat(jdbc.queryForObject("SELECT enabled FROM users WHERE username = ?", Boolean.class,
+            user.getUsername())).isFalse();
+        assertThat(jdbc.queryForObject("SELECT password FROM users WHERE username = ?", String.class,
+            user.getUsername())).isEqualTo("updated-test-value");
+        assertThat(jdbc.queryForList("SELECT role FROM roles WHERE username = ?", String.class,
+            user.getUsername())).containsExactly("ROLE_VET_ADMIN");
+    }
+
+    @Test
+    @Transactional
+    void deletingPetTypeRemovesItsPetsAndVisitsButNotOwners() {
+        Owner owner = new Owner();
+        owner.setFirstName("Test");
+        owner.setLastName("CascadeOwner");
+        owner.setAddress("Main 1");
+        owner.setCity("Vic");
+        owner.setTelephone("1234567890");
+        clinicService.saveOwner(owner);
+        PetType type = new PetType();
+        type.setName("cascade-type");
+        clinicService.savePetType(type);
+        Pet pet = new Pet();
+        pet.setName("Milo");
+        pet.setBirthDate(LocalDate.of(2020, 5, 6));
+        pet.setOwner(owner);
+        pet.setType(type);
+        clinicService.savePet(pet);
+        Visit visit = new Visit();
+        visit.setPet(pet);
+        visit.setDescription("Check-up");
+        clinicService.saveVisit(visit);
+
+        clinicService.deletePetType(type);
+
+        assertThat(clinicService.findPetTypeById(type.getId())).isNull();
+        assertThat(clinicService.findPetById(pet.getId())).isNull();
+        assertThat(clinicService.findVisitById(visit.getId())).isNull();
+        assertThat(clinicService.findOwnerById(owner.getId())).isNotNull();
+    }
+
+    @Test
+    @Transactional
+    void deletingPetRemovesItsVisitsButNotOwnerOrType() {
+        Owner owner = new Owner();
+        owner.setFirstName("Test");
+        owner.setLastName("DeletePetOwner");
+        owner.setAddress("Main 1");
+        owner.setCity("Vic");
+        owner.setTelephone("1234567890");
+        clinicService.saveOwner(owner);
+        PetType type = new PetType();
+        type.setName("delete-pet-type");
+        clinicService.savePetType(type);
+        Pet pet = new Pet();
+        pet.setName("Milo");
+        pet.setBirthDate(LocalDate.of(2020, 5, 6));
+        pet.setOwner(owner);
+        pet.setType(type);
+        clinicService.savePet(pet);
+        Visit visit = new Visit();
+        visit.setPet(pet);
+        visit.setDescription("Check-up");
+        clinicService.saveVisit(visit);
+
+        clinicService.deletePet(clinicService.findPetById(pet.getId()));
+
+        assertThat(clinicService.findPetById(pet.getId())).isNull();
+        assertThat(clinicService.findVisitById(visit.getId())).isNull();
+        assertThat(clinicService.findOwnerById(owner.getId())).isNotNull();
+        assertThat(clinicService.findPetTypeById(type.getId())).isNotNull();
+    }
 }
diff --git a/src/test/java/org/springframework/samples/petclinic/util/CallMonitoringAspectTests.java b/src/test/java/org/springframework/samples/petclinic/util/CallMonitoringAspectTests.java
new file mode 100644
index 0000000..e4cfa21
--- /dev/null
+++ b/src/test/java/org/springframework/samples/petclinic/util/CallMonitoringAspectTests.java
@@ -0,0 +1,52 @@
+package org.springframework.samples.petclinic.util;
+
+import org.aspectj.lang.ProceedingJoinPoint;
+import org.junit.jupiter.api.Test;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertSame;
+import static org.junit.jupiter.api.Assertions.assertThrows;
+import static org.mockito.Mockito.mock;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+
+class CallMonitoringAspectTests {
+    @Test
+    void countsSuccessfulCallsAndCanReset() throws Throwable {
+        CallMonitoringAspect aspect = new CallMonitoringAspect();
+        ProceedingJoinPoint call = mock(ProceedingJoinPoint.class);
+        Object result = new Object();
+        when(call.proceed()).thenReturn(result);
+
+        assertSame(result, aspect.invoke(call));
+        assertEquals(1, aspect.getCallCount());
+        aspect.reset();
+        assertEquals(0, aspect.getCallCount());
+        assertEquals(0, aspect.getCallTime());
+        verify(call).proceed();
+    }
+
+    @Test
+    void countsAndPropagatesFailedCalls() throws Throwable {
+        CallMonitoringAspect aspect = new CallMonitoringAspect();
+        ProceedingJoinPoint call = mock(ProceedingJoinPoint.class);
+        IllegalStateException failure = new IllegalStateException("repository failed");
+        when(call.proceed()).thenThrow(failure);
+
+        assertSame(failure, assertThrows(IllegalStateException.class, () -> aspect.invoke(call)));
+        assertEquals(1, aspect.getCallCount());
+    }
+
+    @Test
+    void disablingMonitoringStillInvokesTheCallWithoutCounting() throws Throwable {
+        CallMonitoringAspect aspect = new CallMonitoringAspect();
+        aspect.setEnabled(false);
+        ProceedingJoinPoint call = mock(ProceedingJoinPoint.class);
+        Object result = new Object();
+        when(call.proceed()).thenReturn(result);
+
+        assertSame(result, aspect.invoke(call));
+        assertEquals(0, aspect.getCallCount());
+        verify(call).proceed();
+    }
+}
diff --git a/tests/.gitignore b/tests/.gitignore
new file mode 100644
index 0000000..dd50927
--- /dev/null
+++ b/tests/.gitignore
@@ -0,0 +1,3 @@
+node_modules/
+reports/
+test-results/
diff --git a/tests/e2e/playwright.config.ts b/tests/e2e/playwright.config.ts
new file mode 100644
index 0000000..b3e17e2
--- /dev/null
+++ b/tests/e2e/playwright.config.ts
@@ -0,0 +1,21 @@
+import { defineConfig } from '@playwright/test';
+
+// Smoke E2E: un solo navegador, sin reintentos ocultos y con informes para Jenkins.
+export default defineConfig({
+  testDir: '.',
+  timeout: 30_000,
+  retries: 0,
+  workers: 1,
+  reporter: [
+    ['list'],
+    ['junit', { outputFile: '../reports/playwright-junit.xml' }],
+    ['html', { outputFolder: '../reports/playwright-html', open: 'never' }],
+  ],
+  use: {
+    baseURL: process.env.FRONTEND_URL ?? 'http://localhost:4200',
+    headless: true,
+    screenshot: 'only-on-failure',
+    trace: 'retain-on-failure',
+  },
+  projects: [{ name: 'chromium', use: { browserName: 'chromium' } }],
+});
diff --git a/tests/e2e/smoke.spec.ts b/tests/e2e/smoke.spec.ts
new file mode 100644
index 0000000..85f889f
--- /dev/null
+++ b/tests/e2e/smoke.spec.ts
@@ -0,0 +1,28 @@
+import { test, expect } from '@playwright/test';
+
+// Smoke E2E del frontend Angular servido con `ng serve` en la raiz (http://host:4200/).
+// La app usa <base href="/petclinic">: se entra por la raiz y se navega con el menu,
+// como haria un usuario, en lugar de abrir rutas profundas.
+
+// Riesgo cubierto: el frontend no arranca (errores de compilacion, scripts no servidos).
+test('la pagina principal de PetClinic carga', async ({ page }) => {
+  await page.goto('/');
+  await expect(page.getByRole('heading', { name: 'Welcome to Petclinic' })).toBeVisible();
+});
+
+// Riesgo cubierto: integracion frontend-backend (URL del API, CORS, backend caido o sin datos).
+test('la busqueda de propietarios muestra datos del backend', async ({ page }) => {
+  await page.goto('/');
+  await page.getByRole('button', { name: /Owners/ }).click();
+
+  const ownersResponse = page.waitForResponse(
+    (r) => r.url().includes('/petclinic/api/owners') && r.request().method() === 'GET',
+  );
+  await page.getByRole('link', { name: /Search/ }).click();
+
+  const response = await ownersResponse;
+  expect(response.status()).toBe(200);
+  await expect(page.getByRole('heading', { name: 'Owners' })).toBeVisible();
+  // George Franklin forma parte de los datos iniciales de H2 del backend.
+  await expect(page.locator('td.ownerFullName', { hasText: 'George Franklin' })).toBeVisible();
+});
