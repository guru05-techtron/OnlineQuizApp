@echo off
echo Compiling Java Quiz Application...
javac src\*.java
if %errorlevel% == 0 (
    echo Compilation successful!
    echo Run with: java -cp src QuizApp
) else (
    echo Compilation failed!
)
pause
