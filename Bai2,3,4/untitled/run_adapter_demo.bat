@echo off
REM Run Adapter Pattern Demo
echo ============================================
echo Adapter Pattern Demo
echo ============================================
echo.
echo This demo shows XML to JSON and JSON to XML conversion:
echo 1. JSON client using XML service (via adapter)
echo 2. XML client using JSON service (via adapter)
echo.
java -cp target/classes Adapter.AdapterDemo
echo.
echo ============================================
pause

