package com.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Main TestNG Runner for Cucumber tests
 * This runner is referenced in testng.xml
 */
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Run Smoke Tests
     */
    @Test
    @CucumberOptions(
            features = "src/test/resources/features",
            glue = {"com.automation.stepdefinitions", "com.automation.hooks"},
            tags = "@smoke",
            plugin = {
                    "pretty",
                    "html:target/cucumber-reports/cucumber-smoke.html",
                    "json:target/cucumber-reports/cucumber-smoke.json",
                    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
            },
            monochrome = true
    )
    public void runSmokeCucumberTests() {
    }

    /**
     * Run Regression Tests
     */
    @Test
    @CucumberOptions(
            features = "src/test/resources/features",
            glue = {"com.automation.stepdefinitions", "com.automation.hooks"},
            tags = "@regression",
            plugin = {
                    "pretty",
                    "html:target/cucumber-reports/cucumber-regression.html",
                    "json:target/cucumber-reports/cucumber-regression.json",
                    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
            },
            monochrome = true
    )
    public void runRegressionCucumberTests() {
    }

    /**
     * Run All Tests
     */
    @Test
    @CucumberOptions(
            features = "src/test/resources/features",
            glue = {"com.automation.stepdefinitions", "com.automation.hooks"},
            plugin = {
                    "pretty",
                    "html:target/cucumber-reports/cucumber-all.html",
                    "json:target/cucumber-reports/cucumber-all.json",
                    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
            },
            monochrome = true
    )
    public void runAllCucumberTests() {
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
