@echo off
REM Compile all Java sources for the design patterns project
REM This script compiles Observer, Adapter, and Library Management System

echo ============================================
echo Design Patterns Project - Compilation Script
echo ============================================
echo.

REM Create target/classes directory if not exists
if not exist target\classes mkdir target\classes
echo [INFO] Created target/classes directory

echo.
echo [STEP 1] Compiling NguyenNhatQuan.observer package...
javac -d target/classes -sourcepath src/main/java src/main/java/NguyenNhatQuan/observer/*.java
if errorlevel 1 (echo [ERROR] Failed to compile observer package & exit /b 1)
echo [OK] Observer package compiled

echo.
echo [STEP 2] Compiling NguyenNhatQuan.Main and related classes...
javac -d target/classes -sourcepath src/main/java src/main/java/NguyenNhatQuan/Main.java src/main/java/NguyenNhatQuan/stock/*.java src/main/java/NguyenNhatQuan/task/*.java
if errorlevel 1 (echo [ERROR] Failed to compile NguyenNhatQuan classes & exit /b 1)
echo [OK] NguyenNhatQuan classes compiled

echo.
echo [STEP 3] Compiling Adapter package...
javac -d target/classes -sourcepath src/main/java src/main/java/Adapter/*.java
if errorlevel 1 (echo [ERROR] Failed to compile Adapter package & exit /b 1)
echo [OK] Adapter package compiled

echo.
echo [STEP 4] Compiling QuanLyThuVien.observer package...
javac -d target/classes -sourcepath src/main/java src/main/java/QuanLyThuVien/observer/*.java
if errorlevel 1 (echo [ERROR] Failed to compile QuanLyThuVien.observer & exit /b 1)
echo [OK] QuanLyThuVien.observer compiled

echo.
echo [STEP 5] Compiling QuanLyThuVien.search package...
javac -d target/classes -sourcepath src/main/java src/main/java/QuanLyThuVien/search/*.java
if errorlevel 1 (echo [ERROR] Failed to compile QuanLyThuVien.search & exit /b 1)
echo [OK] QuanLyThuVien.search compiled

echo.
echo [STEP 6] Compiling QuanLyThuVien.borrow package...
javac -d target/classes -sourcepath src/main/java src/main/java/QuanLyThuVien/borrow/*.java
if errorlevel 1 (echo [ERROR] Failed to compile QuanLyThuVien.borrow & exit /b 1)
echo [OK] QuanLyThuVien.borrow compiled

echo.
echo [STEP 7] Compiling QuanLyThuVien main package...
javac -d target/classes -sourcepath src/main/java src/main/java/QuanLyThuVien/*.java
if errorlevel 1 (echo [ERROR] Failed to compile QuanLyThuVien main package & exit /b 1)
echo [OK] QuanLyThuVien main package compiled

echo.
echo ============================================
echo COMPILATION SUCCESSFUL!
echo ============================================
echo.
echo Next steps:
echo 1. Run Observer demo:
echo    java -cp target/classes NguyenNhatQuan.Main
echo.
echo 2. Run Adapter demo:
echo    java -cp target/classes Adapter.AdapterDemo
echo.
echo 3. Run Library Management System demo:
echo    java -cp target/classes QuanLyThuVien.MainLibrary
echo.
echo ============================================
pause

