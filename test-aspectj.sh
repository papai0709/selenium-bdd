#!/bin/bash

echo "Testing AspectJ Weaving Configuration..."
echo "========================================"
echo ""

cd /Users/jay/Documents/selenium-bdd-framework

# Clean and compile
echo "Step 1: Cleaning and compiling..."
mvn clean test-compile -q

# Run a quick test
echo ""
echo "Step 2: Running smoke tests..."
mvn test -Dtest=SmokeTestRunner 2>&1 | tee /tmp/aspectj_test.log

# Check for the AspectJ error
if grep -q "aspect weaver cannot determine" /tmp/aspectj_test.log; then
    echo ""
    echo "❌ FAILED: AspectJ weaving error still present"
    exit 1
else
    echo ""
    echo "✅ SUCCESS: AspectJ weaving error resolved!"
    exit 0
fi

