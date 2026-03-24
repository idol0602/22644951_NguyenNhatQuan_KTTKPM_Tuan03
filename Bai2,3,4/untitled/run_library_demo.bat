@echo off
REM Run Library Management System Demo
echo ============================================
echo Library Management System Demo
echo ============================================
echo.
echo This demo shows all 5 design patterns:
echo 1. Singleton - Library instance
echo 2. Factory Method - Book creation
echo 3. Strategy - Search by title/author/genre
echo 4. Observer - User notifications
echo 5. Decorator - Borrow extensions
echo.
java -cp target/classes QuanLyThuVien.MainLibrary
echo.
echo ============================================
pause

