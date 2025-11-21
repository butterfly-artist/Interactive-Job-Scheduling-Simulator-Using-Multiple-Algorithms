#!/bin/bash
# Shell script to run the Job Scheduling Simulator

echo "========================================"
echo " Job Scheduling Simulator"
echo "========================================"
echo ""

# Check if compiled
if [ ! -f "bin/gui/MainWindow.class" ]; then
    echo "Application not compiled yet."
    echo "Running compile.sh first..."
    echo ""
    ./compile.sh
    if [ $? -ne 0 ]; then
        echo "Compilation failed. Cannot run application."
        exit 1
    fi
fi

echo "Starting application..."
echo ""
cd bin
java gui.MainWindow

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Failed to run application"
    cd ..
    exit 1
fi

cd ..
