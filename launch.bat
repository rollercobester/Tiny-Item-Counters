@echo off
setlocal
cd /d "%~dp0"
where bash >nul 2>&1
if errorlevel 1 (
	echo This launcher needs Git Bash. From a bash shell run: ./launch.sh fabric 1.21.4
	exit /b 1
)
bash "%~dp0launch.sh" %*
exit /b %ERRORLEVEL%
