@echo off
echo Creating executable JAR file...

REM Ensure bin directory exists and is compiled
if not exist bin (
    echo Error: bin directory not found. Please compile first using compile.bat
    pause
    exit /b 1
)

REM Create manifest file
echo Main-Class: Main > manifest.txt
echo. >> manifest.txt

REM Create JAR file
jar cvfm OnlineExam.jar manifest.txt -C bin .

REM Clean up manifest
del manifest.txt

if exist OnlineExam.jar (
    echo.
    echo JAR file created successfully: OnlineExam.jar
    echo.
    echo IMPORTANT: Copy questions.json to the same directory as OnlineExam.jar
    echo.
    echo To run the application:
    echo   java -jar OnlineExam.jar
    echo.
) else (
    echo.
    echo Error: Failed to create JAR file
    echo Make sure you have JDK installed (not just JRE)
    echo.
)

pause
