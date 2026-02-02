@echo off
echo ========================================
echo UDTMS-GRA Configuration Check
echo ========================================
echo.

echo Checking required components...
echo.

echo [1/5] Checking Java...
java -version 2>nul
if %ERRORLEVEL% EQU 0 (
    echo ✓ Java is installed
) else (
    echo ✗ Java is NOT installed
    echo   Please install Java 17 or higher
)
echo.

echo [2/5] Checking Maven...
mvn -version 2>nul
if %ERRORLEVEL% EQU 0 (
    echo ✓ Maven is installed
) else (
    echo ✗ Maven is NOT installed
    echo   Maven is optional if using Docker
)
echo.

echo [3/5] Checking Docker...
docker --version 2>nul
if %ERRORLEVEL% EQU 0 (
    echo ✓ Docker is installed
) else (
    echo ✗ Docker is NOT installed
    echo   Docker is recommended for easy setup
)
echo.

echo [4/5] Checking Docker Compose...
docker-compose --version 2>nul
if %ERRORLEVEL% EQU 0 (
    echo ✓ Docker Compose is installed
) else (
    echo ✗ Docker Compose is NOT installed
    echo   Docker Compose is recommended for easy setup
)
echo.

echo [5/5] Checking PostgreSQL...
psql --version 2>nul
if %ERRORLEVEL% EQU 0 (
    echo ✓ PostgreSQL client is installed
) else (
    echo ℹ PostgreSQL client is not installed
    echo   You can use Docker instead
)
echo.

echo ========================================
echo Configuration Summary
echo ========================================
echo.
echo To start the system:
echo.
echo Option 1 (Docker - Recommended):
echo   docker-compose up -d
echo.
echo Option 2 (Manual):
echo   mvn spring-boot:run
echo.
echo Option 3 (Quick Start):
echo   start.bat
echo.
echo Access the web interface at:
echo   http://localhost:8080
echo.
echo ========================================
pause
