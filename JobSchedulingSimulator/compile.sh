#!/bin/bash
# Shell script to compile the Job Scheduling Simulator

echo "========================================"
echo " Job Scheduling Simulator - Compiler"
echo "========================================"
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install JDK 8 or higher"
    exit 1
fi

echo "[1/3] Cleaning previous build..."
rm -rf bin
mkdir -p bin

echo "[2/3] Compiling Java files..."
javac -d bin -sourcepath src src/model/*.java src/scheduler/*.java src/gui/*.java

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Compilation failed!"
    exit 1
fi

echo "[3/3] Build successful!"
echo ""
echo "========================================"
echo " Compilation Complete"
echo "========================================"
echo ""
echo "To run the application:"
echo "  cd bin"
echo "  java gui.MainWindow"
echo ""
echo "Or use ./run.sh for quick start"
echo ""
