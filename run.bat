@echo off
setlocal
cd /d "%~dp0"
java -cp "target;lib\gson-2.10.1.jar" weather.Main
endlocal
