@echo off
if not exist bin mkdir bin
javac -d bin src\com\bank\model\*.java src\com\bank\repository\*.java src\com\bank\service\*.java src\com\bank\util\*.java src\com\bank\ui\*.java src\com\bank\Main.java
if %errorlevel% neq 0 (
  echo Compilation failed.
  pause
  exit /b 1
)
java -cp bin com.bank.Main
pause
