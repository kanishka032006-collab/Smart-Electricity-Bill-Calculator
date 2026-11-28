@echo off
set "PATH=%PATH%;C:\Program Files\Microsoft\jdk-21.0.13.21-hotspot\bin"
echo Compiling Smart Electricity Bill Calculator...
javac Customer.java BillCalculator.java Main.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)
echo Compilation successful! Running Application...
echo.
java Main

