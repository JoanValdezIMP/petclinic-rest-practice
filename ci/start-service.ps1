<#
  Arranca un proceso en segundo plano y espera a que una URL responda HTTP 200.
  No usa una espera fija: consulta la URL cada 2 s hasta el limite indicado y
  falla antes si el proceso termina. Guarda el PID para poder detenerlo despues.
#>
param(
    [Parameter(Mandatory)] [string] $Name,
    [Parameter(Mandatory)] [string] $FilePath,
    [string[]] $Arguments = @(),
    [string] $WorkingDirectory = (Get-Location).Path,
    [Parameter(Mandatory)] [string] $HealthUrl,
    [int] $TimeoutSeconds = 180
)
$ErrorActionPreference = 'Stop'
$logDir = Join-Path $env:WORKSPACE 'ci-logs'
New-Item -ItemType Directory -Force $logDir | Out-Null
$out = Join-Path $logDir "$Name.out.log"
$err = Join-Path $logDir "$Name.err.log"

$startArgs = @{
    FilePath = $FilePath; WorkingDirectory = $WorkingDirectory; PassThru = $true
    RedirectStandardOutput = $out; RedirectStandardError = $err; WindowStyle = 'Hidden'
}
if ($Arguments.Count -gt 0) { $startArgs.ArgumentList = $Arguments }
$process = Start-Process @startArgs
Set-Content -Path (Join-Path $logDir "$Name.pid") -Value $process.Id
Write-Host "$Name iniciado con PID $($process.Id); comprobando $HealthUrl"

$deadline = (Get-Date).AddSeconds($TimeoutSeconds)
while ((Get-Date) -lt $deadline) {
    if ($process.HasExited) {
        Get-Content $out, $err -Tail 40 -ErrorAction SilentlyContinue
        throw "$Name termino antes de estar disponible (codigo $($process.ExitCode))."
    }
    try {
        $response = Invoke-WebRequest -Uri $HealthUrl -UseBasicParsing -TimeoutSec 5
        if ($response.StatusCode -eq 200) {
            Write-Host "$Name disponible: HTTP 200 en $HealthUrl"
            exit 0
        }
    } catch {
        # Todavia no responde: se vuelve a consultar.
    }
    Start-Sleep -Seconds 2
}
Get-Content $out, $err -Tail 40 -ErrorAction SilentlyContinue
throw "$Name no respondio HTTP 200 en $TimeoutSeconds s."
