# =============================================================================
#  setup.ps1  —  One-time setup: downloads portable JDK 17 + Maven 3.9.6
#                into the project's own tools\ folder.
#  Run once:  .\setup.ps1
#  Then run:  .\run.ps1
# =============================================================================

$projectDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$toolsDir   = Join-Path $projectDir "tools"
$jdkDir     = Join-Path $toolsDir "jdk17"
$mavenDir   = Join-Path $toolsDir "maven"

New-Item -ItemType Directory -Force -Path $toolsDir | Out-Null

# ── JDK 17 (Eclipse Temurin — free, open-source) ─────────────────────────────
if (-not (Test-Path "$jdkDir\bin\java.exe")) {
    Write-Host "`n[1/2] Downloading Eclipse Temurin JDK 17 (Windows x64)..." -ForegroundColor Cyan
    $jdkZip = Join-Path $toolsDir "jdk17.zip"
    $jdkUrl = "https://github.com/adoptium/temurin17-binaries/releases/download/jdk-17.0.10%2B7/OpenJDK17U-jdk_x64_windows_hotspot_17.0.10_7.zip"
    Invoke-WebRequest -Uri $jdkUrl -OutFile $jdkZip -UseBasicParsing
    Write-Host "  Extracting JDK..." -ForegroundColor Gray
    Expand-Archive -Path $jdkZip -DestinationPath $toolsDir -Force
    # Rename the extracted folder to jdk17
    $extracted = Get-ChildItem $toolsDir -Directory | Where-Object { $_.Name -like "jdk-17*" } | Select-Object -First 1
    if ($extracted) { Rename-Item $extracted.FullName $jdkDir }
    Remove-Item $jdkZip -Force
    Write-Host "  JDK 17 ready at: $jdkDir" -ForegroundColor Green
} else {
    Write-Host "[1/2] JDK 17 already set up." -ForegroundColor Green
}

# ── Maven 3.9.6 ───────────────────────────────────────────────────────────────
if (-not (Test-Path "$mavenDir\bin\mvn.cmd")) {
    Write-Host "`n[2/2] Downloading Apache Maven 3.9.6..." -ForegroundColor Cyan
    $mavenZip = Join-Path $toolsDir "maven.zip"
    $mavenUrl = "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
    Invoke-WebRequest -Uri $mavenUrl -OutFile $mavenZip -UseBasicParsing
    Write-Host "  Extracting Maven..." -ForegroundColor Gray
    Expand-Archive -Path $mavenZip -DestinationPath $toolsDir -Force
    $extracted = Get-ChildItem $toolsDir -Directory | Where-Object { $_.Name -like "apache-maven*" } | Select-Object -First 1
    if ($extracted) { Rename-Item $extracted.FullName $mavenDir }
    Remove-Item $mavenZip -Force
    Write-Host "  Maven ready at: $mavenDir" -ForegroundColor Green
} else {
    Write-Host "[2/2] Maven already set up." -ForegroundColor Green
}

Write-Host "`n✔ Setup complete! Run your tests with:  .\run.ps1" -ForegroundColor Green
