@echo off
echo ARGS: %* >> "%~dp0cmd_debug.log"
C:\Windows\System32\WindowsPowerShell\v1.0\powershell.exe -NoProfile -NonInteractive %*
