@echo off
git --version || exit /b 1
java -version || exit /b 1
call mvn -v || exit /b 1
call mvn -B -ntp clean verify || exit /b 1
java -jar build\hello.jar || exit /b 1
