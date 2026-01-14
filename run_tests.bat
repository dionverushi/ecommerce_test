@echo off
REM E-Commerce Automation Test Runner Script for Windows

echo ==========================================
echo E-Commerce Automation Testing
echo ==========================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo X Maven is not installed. Please install Maven first.
    pause
    exit /b 1
)

echo [OK] Maven found
echo.

REM Display menu
echo Select test to run:
echo 1. All Tests
echo 2. User Registration/Login Test
echo 3. Add to Cart Test
echo 4. Checkout Test
echo 5. Logout Test
echo 6. Clean and Install Dependencies
echo.

set /p choice="Enter choice [1-6]: "

if "%choice%"=="1" (
    echo Running all tests...
    call mvn clean test
) else if "%choice%"=="2" (
    echo Running User Registration/Login Test...
    call mvn test -Dtest=UserRegistrationLoginTest
) else if "%choice%"=="3" (
    echo Running Add to Cart Test...
    call mvn test -Dtest=AddToCartTest
) else if "%choice%"=="4" (
    echo Running Checkout Test...
    call mvn test -Dtest=CheckoutTest
) else if "%choice%"=="5" (
    echo Running Logout Test...
    call mvn test -Dtest=LogoutTest
) else if "%choice%"=="6" (
    echo Cleaning and installing dependencies...
    call mvn clean install -DskipTests
) else (
    echo Invalid choice. Please run the script again.
    pause
    exit /b 1
)

echo.
echo ==========================================
echo Test execution completed!
echo Check test-output/ folder for detailed reports
echo ==========================================
pause
