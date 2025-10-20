@echo off
set DIR=%~dp0
if "%DIR%"=="" set DIR=.

set GRADLE_HOME=%DIR%gradle\wrapper
set PATH=%GRADLE_HOME%;%PATH%

java -jar "%GRADLE_HOME%gradle-wrapper.jar" %*