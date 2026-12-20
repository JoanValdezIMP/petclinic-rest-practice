<#
  Arranca un servicio en segundo plano y espera a que una URL responda HTTP 200.
  No usa una espera fija: consulta la URL cada 2 s hasta el limite indicado y
  falla antes si el proceso termina. Guarda el PID para poder detenerlo despues.

  El proceso se crea mediante WMI (Win32_Process.Create) y no con Start-Process:
  en Jenkins para Windows, un hijo creado con Start-Process hereda los handles de
  salida del paso y Jenkins espera a que se cierren, por lo que el paso no termina
  nunca mientras el servicio siga vivo. Con WMI el proceso no hereda nada.
  Consecuencia: no hereda las variables del paso; todo lo necesario va en -Command
  (rutas absolutas y, si hace falta, un "set PATH=..." previo).
#>
param(
    [Parameter(Mandatory)] [string] $Name,
    [Parameter(Mandatory)] [string] $Command,
    [string] $WorkingDirectory = (Get-Location).Path,
    [Parameter(Mandatory)] [string] $HealthUrl,
    [int] $TimeoutSeconds = 180
)
$ErrorActionPreference = 'Stop'
$logDir = Join-Path $env:WORKSPACE 'ci-logs'
New-Item -ItemType Directory -Force $logDir | Out-Null
$out = Join-Path $logDir "$Name.out.log"
$err = Join-Path $logDir "$Name.err.log"

$commandLine = "cmd.exe /d /c `"$Command > `"$out`" 2> `"$err`"`""
$result = Invoke-CimMethod -ClassName Win32_Process -MethodName Create -Arguments @{
    CommandLine = $commandLine; CurrentDirectory = $WorkingDirectory
}
if ($result.ReturnValue -ne 0) { throw "No se pudo crear el proceso $Name (codigo WMI $($result.ReturnValue))." }
$processId = $result.ProcessId
Set-Content -Path (Join-Path $logDir "$Name.pid") -Value $processId
Write-Host "$Name iniciado con PID $processId; comprobando $HealthUrl"

$deadline = (Get-Date).AddSeconds($TimeoutSeconds)
while ((Get-Date) -lt $deadline) {
    if (-not (Get-Process -Id $processId -ErrorAction SilentlyContinue)) {
        Get-Content $out, $err -Tail 40 -ErrorAction SilentlyContinue
        throw "$Name termino antes de estar disponible."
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
