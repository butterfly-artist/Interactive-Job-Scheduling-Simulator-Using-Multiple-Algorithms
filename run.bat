@echo off
REM Batch script to run the Job Scheduling Simulator

echo ========================================
echo  Job Scheduling Simulator
echo ========================================
echo.

REM Check if compiled
if not exist bin\gui\MainWindow.class (
    echo Application not compiled yet.
    echo Running compile.bat first...
    echo.
    call compile.bat
    if %errorlevel% neq 0 (
        echo Compilation failed. Cannot run application.
        pause
        exit /b 1
    )
)

echo Starting application...
echo.
cd bin
java gui.MainWindow

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Failed to run application
    cd ..
    pause
    exit /b 1
)

cd ..
