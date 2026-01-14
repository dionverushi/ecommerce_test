#!/bin/bash

# E-Commerce Automation Test Runner Script

echo "=========================================="
echo "E-Commerce Automation Testing"
echo "=========================================="
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null
then
    echo "❌ Maven is not installed. Please install Maven first."
    exit 1
fi

echo "✓ Maven found"
echo ""

# Display menu
echo "Select test to run:"
echo "1. All Tests"
echo "2. User Registration/Login Test"
echo "3. Add to Cart Test"
echo "4. Checkout Test"
echo "5. Logout Test"
echo "6. Clean and Install Dependencies"
echo ""

read -p "Enter choice [1-6]: " choice

case $choice in
    1)
        echo "Running all tests..."
        mvn clean test
        ;;
    2)
        echo "Running User Registration/Login Test..."
        mvn test -Dtest=UserRegistrationLoginTest
        ;;
    3)
        echo "Running Add to Cart Test..."
        mvn test -Dtest=AddToCartTest
        ;;
    4)
        echo "Running Checkout Test..."
        mvn test -Dtest=CheckoutTest
        ;;
    5)
        echo "Running Logout Test..."
        mvn test -Dtest=LogoutTest
        ;;
    6)
        echo "Cleaning and installing dependencies..."
        mvn clean install -DskipTests
        ;;
    *)
        echo "Invalid choice. Please run the script again."
        exit 1
        ;;
esac

echo ""
echo "=========================================="
echo "Test execution completed!"
echo "Check test-output/ folder for detailed reports"
echo "=========================================="
