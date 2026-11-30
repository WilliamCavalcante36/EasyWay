@echo off
cd /d "%~dp0"
java -jar easyway.jar --spring.profiles.active=demo
pause
