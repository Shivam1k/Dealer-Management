@echo off
echo Starting Dealer Management Application...
echo.
echo Make sure PostgreSQL is running with database 'dealerdb'
echo Default credentials: postgres/password
echo.
echo Application will start on: http://localhost:8080
echo Swagger UI: http://localhost:8080/swagger-ui.html
echo.
pause
echo Compiling and running...
cd /d "%~dp0"
for /r src/main/java %%f in (*.java) do javac -cp "src/main/java" -d "target/classes" "%%f"
if errorlevel 1 (
    echo Compilation failed. Please install Maven to run properly.
    pause
    exit /b 1
)
java -cp "target/classes" com.dealer.DealerManagementApplication
pause