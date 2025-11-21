@echo off
REM Batch script to compile the Job Scheduling Simulator

echo ========================================
echo  Job Scheduling Simulator - Compiler
echo ========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install JDK 8 or higher
    pause
    exit /b 1
)

echo [1/3] Cleaning previous build...
if exist bin rmdir /s /q bin
mkdir bin

echo [2/3] Compiling Java files...
javac -d bin -sourcepath src src\model\*.java src\scheduler\*.java src\gui\*.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo [3/3] Build successful!
echo.
echo ========================================
echo  Compilation Complete
echo ========================================
echo.
echo To run the application:
echo   cd bin
echo   java gui.MainWindow
echo.
echo Or use run.bat for quick start
echo.
pause
