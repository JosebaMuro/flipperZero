# Compila el APK de depuración en Windows sin Android Studio.
# Uso: clic derecho > "Ejecutar con PowerShell", o:  powershell -ExecutionPolicy Bypass -File build.ps1
$ErrorActionPreference = "Stop"
$root  = Split-Path -Parent $MyInvocation.MyCommand.Path
$tools = Join-Path $root "tools"
New-Item -ItemType Directory -Force -Path $tools | Out-Null
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

# 1) JDK 17 (se descarga a .\tools\jdk si no hay uno válido)
function Get-JavaMajor($javaExe) {
    try { $v = (& $javaExe -version 2>&1 | Select-Object -First 1).ToString() } catch { return 0 }
    if ($v -match '"(\d+)') { return [int]$Matches[1] } else { return 0 }
}
$jdkDir = Join-Path $tools "jdk"
$localJava = Get-ChildItem -Path $jdkDir -Recurse -Filter java.exe -ErrorAction SilentlyContinue | Where-Object { $_.FullName -like "*\bin\java.exe" } | Select-Object -First 1
if ($localJava) {
    $env:JAVA_HOME = Split-Path -Parent (Split-Path -Parent $localJava.FullName)
} elseif ($env:JAVA_HOME -and (Get-JavaMajor (Join-Path $env:JAVA_HOME "bin\java.exe")) -ge 17) {
    Write-Host "Usando JAVA_HOME=$env:JAVA_HOME"
} else {
    Write-Host "Descargando JDK 17 (Temurin)..."
    $zip = Join-Path $tools "jdk.zip"
    Invoke-WebRequest -UseBasicParsing -Uri "https://api.adoptium.net/v3/binary/latest/17/ga/windows/x64/jdk/hotspot/normal/eclipse" -OutFile $zip
    Expand-Archive -Force -Path $zip -DestinationPath $jdkDir
    Remove-Item $zip
    $localJava = Get-ChildItem -Path $jdkDir -Recurse -Filter java.exe | Where-Object { $_.FullName -like "*\bin\java.exe" } | Select-Object -First 1
    $env:JAVA_HOME = Split-Path -Parent (Split-Path -Parent $localJava.FullName)
}
$env:Path = (Join-Path $env:JAVA_HOME "bin") + ";" + $env:Path
Write-Host "JDK: $env:JAVA_HOME"

# 2) Android SDK: usa el de Android Studio si existe; si no, crea uno mínimo
$sdk = $env:ANDROID_HOME
if (-not $sdk) { $sdk = $env:ANDROID_SDK_ROOT }
if (-not $sdk -and (Test-Path "$env:LOCALAPPDATA\Android\Sdk")) { $sdk = "$env:LOCALAPPDATA\Android\Sdk" }
if (-not $sdk) { $sdk = Join-Path $tools "android-sdk" }
New-Item -ItemType Directory -Force -Path (Join-Path $sdk "licenses") | Out-Null
# Aceptación de licencias del SDK (las mismas que escribe 'sdkmanager --licenses').
# Gradle descarga solo la plataforma y las build-tools que necesita.
$lic = Join-Path $sdk "licenses\android-sdk-license"
"`n8933bad161af4178b1185d1a37fbf41ea5269c55`nd56f5187479451eabf01fb78af6dfcb131a6481e`n24333f8a63b6825ea9c5514f83c2829b004d1fee" | Set-Content -Encoding ascii $lic
$env:ANDROID_HOME = $sdk
"sdk.dir=" + ($sdk -replace '\\','\\') | Set-Content -Encoding ascii (Join-Path $root "local.properties")
Write-Host "Android SDK: $sdk"

# 3) Compilar
Push-Location $root
try {
    & .\gradlew.bat --no-daemon assembleDebug
    if ($LASTEXITCODE -ne 0) { throw "La compilación falló (código $LASTEXITCODE)" }
    $apk = Join-Path $root "app\build\outputs\apk\debug\app-debug.apk"
    Copy-Item $apk (Join-Path $root "FlipperRemote-debug.apk") -Force
    Write-Host ""
    Write-Host "APK listo: $(Join-Path $root 'FlipperRemote-debug.apk')"
} finally { Pop-Location }
