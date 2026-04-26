@echo off
REM ============================================================
REM  run.cmd — Double-click to run the full regression suite.
REM  For tag-specific runs, use run.ps1 directly in PowerShell.
REM ============================================================
powershell.exe -ExecutionPolicy Bypass -File "%~dp0run.ps1" %*
pause
