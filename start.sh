#!/bin/bash

echo "========================================"
echo "UDTMS-GRA Tax Management System"
echo "========================================"
echo ""

# Check if Docker is available
if command -v docker &> /dev/null && command -v docker-compose &> /dev/null; then
    echo "Docker found! Starting with Docker Compose..."
    docker-compose up -d
    
    echo ""
    echo "========================================"
    echo "System is starting..."
    echo "Please wait 30 seconds for services to initialize"
    sleep 30
    
    echo ""
    echo "========================================"
    echo "UDTMS-GRA is now running!"
    echo ""
    echo "Web Interface: http://localhost:8080"
    echo "API Documentation: http://localhost:8080/swagger-ui.html"
    echo "========================================"
    echo ""
    
    # Try to open browser
    if command -v xdg-open &> /dev/null; then
        xdg-open http://localhost:8080
    elif command -v open &> /dev/null; then
        open http://localhost:8080
    fi
    
    echo "Press Ctrl+C to stop the system..."
    read -p ""
    docker-compose down
else
    echo "Docker not found. Starting with Maven..."
    echo "Please ensure PostgreSQL is running!"
    echo ""
    echo "Starting Spring Boot application..."
    mvn spring-boot:run &
    
    echo ""
    echo "========================================"
    echo "Waiting for application to start..."
    sleep 30
    
    echo ""
    echo "========================================"
    echo "UDTMS-GRA is now running!"
    echo ""
    echo "Web Interface: http://localhost:8080"
    echo "API Documentation: http://localhost:8080/swagger-ui.html"
    echo "========================================"
    echo ""
    
    # Try to open browser
    if command -v xdg-open &> /dev/null; then
        xdg-open http://localhost:8080
    elif command -v open &> /dev/null; then
        open http://localhost:8080
    fi
    
    echo "Press any key to exit..."
    read -p ""
fi
