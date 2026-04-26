# =============================================================================
#  run.ps1  —  Runs the Flipkart automation test suite.
#              Uses the portable JDK + Maven in tools\ — no global install needed.
#
#  Usage:
#    .\run.ps1                          # full regression suite
#    .\run.ps1 -Tags "@smoke"           # smoke tests only
#    .\run.ps1 -Tags "@login"           # login tests only
#    .\run.ps1 -Tags "@search"          # search tests
#    .\run.ps1 -Tags "@cart"            # cart tests
#    .\run.ps1 -Tags "@purchase"        # purchase tests
#    .\run.ps1 -Tags "@wishlist"        # wishlist tests
#    .\run.ps1 -Headless                # run without browser UI (CI mode)
# =============================================================================

param(
    [string]$Tags      = "@regression",
    [switch]$Headless  = $false
)

$projectDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$toolsDir   = Join-Path $projectDir "tools"
$jdkDir     = Join-Path $toolsDir "jdk17"
$mavenDir   = Join-Path $toolsDir "maven"

# ── Validate tools are present ────────────────────────────────────────────────
if (-not (Test-Path "$jdkDir\bin\java.exe")) {
    Write-Host "JDK not found. Running setup first..." -ForegroundColor Yellow
    & "$projectDir\setup.ps1"
}
if (-not (Test-Path "$mavenDir\bin\mvn.cmd")) {
    Write-Host "Maven not found. Running setup first..." -ForegroundColor Yellow
    & "$projectDir\setup.ps1"
}

# ── Set environment variables (local scope only, no system changes) ───────────
$env:JAVA_HOME  = $jdkDir
$env:PATH       = "$jdkDir\bin;$mavenDir\bin;$env:PATH"
# Heap above 4 GB to avoid virtual-address conflicts with OS/DLLs in low 4 GB
$env:MAVEN_OPTS = "-Xmx768m -Xms128m -XX:+UseSerialGC -XX:MaxMetaspaceSize=256m -XX:ReservedCodeCacheSize=64m -XX:HeapBaseMinAddress=0x100000000"

Write-Host "`n=============================================" -ForegroundColor Cyan
Write-Host " Flipkart Automation Framework" -ForegroundColor Cyan
Write-Host "=============================================" -ForegroundColor Cyan
Write-Host " JAVA_HOME : $env:JAVA_HOME"
Write-Host " Maven     : $mavenDir\bin\mvn.cmd"
Write-Host " Tags      : $Tags"
Write-Host " Headless  : $Headless"
Write-Host "=============================================`n" -ForegroundColor Cyan

# ── Build Maven command ───────────────────────────────────────────────────────
$mvn = "$mavenDir\bin\mvn.cmd"
$mvnArgs = @(
    "test",
    "-Dcucumber.filter.tags=`"$Tags`""
)
if ($Headless) {
    $mvnArgs += "-Dheadless=true"
}

# ── Run tests ─────────────────────────────────────────────────────────────────
Set-Location $projectDir
& $mvn @mvnArgs

$exitCode = $LASTEXITCODE
Write-Host "`n=============================================" -ForegroundColor Cyan
if ($exitCode -eq 0) {
    Write-Host " ALL TESTS PASSED" -ForegroundColor Green
} else {
    Write-Host " SOME TESTS FAILED (exit code: $exitCode)" -ForegroundColor Red
}
Write-Host " Report: $projectDir\target\extent-reports\ExtentReport.html" -ForegroundColor Yellow
Write-Host "=============================================`n" -ForegroundColor Cyan

exit $exitCode
