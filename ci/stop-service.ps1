# Detiene el arbol de procesos iniciado por start-service.ps1, si existe.
param([Parameter(Mandatory)] [string] $Name)
$pidFile = Join-Path $env:WORKSPACE "ci-logs\$Name.pid"
if (Test-Path $pidFile) {
    $id = Get-Content $pidFile
    & taskkill.exe /PID $id /T /F 2>$null | Out-Null
    Remove-Item $pidFile -Force
    Write-Host "$Name detenido (PID $id)."
} else {
    Write-Host "$Name no estaba iniciado."
}
