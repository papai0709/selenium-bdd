#!/bin/bash

# Selenium BDD Framework - Quick Start Script
# This script helps you get started with the framework

echo "================================================"
echo "Selenium BDD Framework - Quick Start"
echo "================================================"
echo ""

# Check Java version
echo "1. Checking Java version..."
if command -v java &> /dev/null; then
    java_version=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}')
    echo "   ✓ Java version: $java_version"
else
    echo "   ✗ Java is not installed. Please install Java 17 or higher."
    exit 1
fi

# Check Maven
echo ""
echo "2. Checking Maven..."
if command -v mvn &> /dev/null; then
    mvn_version=$(mvn -version | head -n 1)
    echo "   ✓ $mvn_version"
else
    echo "   ✗ Maven is not installed. Please install Maven 3.6+."
    exit 1
fi

# Clean and compile
echo ""
echo "3. Cleaning and compiling project..."
mvn clean compile
if [ $? -eq 0 ]; then
    echo "   ✓ Project compiled successfully"
else
    echo "   ✗ Compilation failed"
    exit 1
fi

# Download dependencies
echo ""
echo "4. Downloading dependencies..."
mvn dependency:resolve
if [ $? -eq 0 ]; then
    echo "   ✓ Dependencies downloaded successfully"
else
    echo "   ✗ Failed to download dependencies"
    exit 1
fi

echo ""
echo "================================================"
echo "Setup Complete! 🎉"
echo "================================================"
echo ""
echo "Quick Commands:"
echo "  Run Smoke Tests:      mvn clean test -Dtest=SmokeTestRunner"
echo "  Run Regression Tests: mvn clean test -Dtest=RegressionTestRunner"
echo "  Run All Tests:        mvn clean test"
echo "  View Allure Report:   mvn allure:serve"
echo ""
echo "For more information, see README.md"
echo "================================================"
