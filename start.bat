@echo off
echo ========================================
echo UDTMS-GRA Tax Management System
echo ========================================
echo.

echo Checking if Docker is available...
docker --version >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo Docker found! Starting with Docker Compose...
    docker-compose up -d
    echo.
    echo ========================================
    echo System is starting...
    echo Please wait 30 seconds for services to initialize
    timeout /t 30 /nobreak
    echo.
    echo ========================================
    echo UDTMS-GRA is now running!
    echo.
    echo Web Interface: http://localhost:8080
    echo API Documentation: http://localhost:8080/swagger-ui.html
    echo ========================================
    echo.
    echo Opening web browser...
    start http://localhost:8080
    echo.
    echo Press any key to stop the system...
    pause >nul
    docker-compose down
) else (
    echo Docker not found. Starting with Maven...
    echo Please ensure PostgreSQL is running!
    echo.
    echo Starting Spring Boot application...
    start mvn spring-boot:run
    echo.
    echo ========================================
    echo Waiting for application to start...
    timeout /t 30 /nobreak
    echo.
    echo ========================================
    echo UDTMS-GRA is now running!
    echo.
    echo Web Interface: http://localhost:8080
    echo API Documentation: http://localhost:8080/swagger-ui.html
    echo ========================================
    echo.
    echo Opening web browser...
    start http://localhost:8080
    echo.
    echo Press any key to exit...
    pause
)
