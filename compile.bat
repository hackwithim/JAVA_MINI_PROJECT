@echo off
echo Compiling Online Examination System...
if not exist bin mkdir bin
javac -d bin src\model\*.java src\exception\*.java src\service\*.java src\gui\*.java src\Main.java
if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Run the application using: run.bat
) else (
    echo Compilation failed!
)
pause
