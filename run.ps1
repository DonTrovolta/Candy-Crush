# Builds and runs the game. Downloads the JavaFX SDK into lib/ on first run.
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot

$fxVersion = '24.0.2'
$fxLib = "lib/javafx-sdk-$fxVersion/lib"

if (-not (Test-Path $fxLib)) {
    Write-Host "Downloading JavaFX $fxVersion SDK..."
    $zip = Join-Path $env:TEMP "openjfx-$fxVersion.zip"
    $ProgressPreference = 'SilentlyContinue'
    Invoke-WebRequest "https://download2.gluonhq.com/openjfx/$fxVersion/openjfx-${fxVersion}_windows-x64_bin-sdk.zip" -OutFile $zip
    New-Item -ItemType Directory -Force lib | Out-Null
    Expand-Archive $zip -DestinationPath lib -Force
    Remove-Item $zip
}

# Compile
if (Test-Path bin) { Remove-Item -Recurse -Force bin }
$sources = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac --module-path $fxLib --add-modules javafx.controls,javafx.fxml -d bin $sources
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

# Copy resources (FXML, images, CSS) next to the compiled classes
Get-ChildItem -Recurse src -File | Where-Object Extension -ne '.java' | ForEach-Object {
    $dest = Join-Path bin ($_.FullName.Substring((Resolve-Path src).Path.Length + 1))
    New-Item -ItemType Directory -Force (Split-Path $dest) | Out-Null
    Copy-Item $_.FullName $dest
}

# Run
java --module-path $fxLib --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics --sun-misc-unsafe-memory-access=allow -cp bin CandyCrushInfinite.Main
