@echo off
echo Building and Deploying Dealer Management System...
echo.

echo Step 1: Building JAR file...
call mvn clean package -DskipTests
if errorlevel 1 (
    echo Build failed!
    pause
    exit /b 1
)

echo Step 2: Building Docker image...
docker build -t dealer-management .
if errorlevel 1 (
    echo Docker build failed!
    pause
    exit /b 1
)

echo Step 3: Starting services with Docker Compose...
docker-compose up -d
if errorlevel 1 (
    echo Docker Compose failed!
    pause
    exit /b 1
)

echo.
echo ✅ Deployment successful!
echo.
echo 🚀 Application is running at:
echo    - API: http://localhost:8083/api
echo    - Swagger: http://localhost:8083/swagger-ui.html
echo    - Health: http://localhost:8083/actuator/health
echo.
echo 📊 Database: PostgreSQL running on port 5432
echo.
echo To stop: docker-compose down
echo To view logs: docker-compose logs -f app
echo.
pause