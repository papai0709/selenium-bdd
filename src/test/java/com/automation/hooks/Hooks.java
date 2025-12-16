package com.automation.hooks;

import com.automation.driver.DriverManager;
import com.automation.utils.ConfigManager;
import com.automation.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Cucumber Hooks for setup and teardown
 * Includes screenshot capture on test failure
 */
public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        logger.info("========================================");
        logger.info("Starting Scenario: {}", scenario.getName());
        logger.info("Tags: {}", scenario.getSourceTagNames());
        logger.info("========================================");
        
        // Initialize WebDriver
        DriverManager.initializeDriver();
        logger.info("WebDriver initialized for scenario: {}", scenario.getName());
        
        // Navigate to application URL
        String appUrl = ConfigManager.getAppUrl();
        DriverManager.getDriver().get(appUrl);
        logger.info("Navigated to application URL: {}", appUrl);
    }

    @After
    public void tearDown(Scenario scenario) {
        logger.info("========================================");
        logger.info("Scenario Status: {}", scenario.getStatus());
        logger.info("Scenario: {} - {}", scenario.getName(), scenario.getStatus());
        
        // Capture screenshot on failure
        if (scenario.isFailed() && ConfigManager.isScreenshotOnFailure()) {
            logger.error("Scenario FAILED: {}", scenario.getName());
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            
            // Capture screenshot and attach to report
            ScreenshotUtil.captureScreenshotComplete(scenarioName);
            logger.info("Screenshot captured for failed scenario: {}", scenarioName);
        }
        
        logger.info("========================================");
        
        // Quit WebDriver
        DriverManager.quitDriver();
        logger.info("WebDriver closed for scenario: {}", scenario.getName());
    }

    @Before("@smoke")
    public void beforeSmokeTest(Scenario scenario) {
        logger.info("Executing SMOKE test: {}", scenario.getName());
    }

    @Before("@regression")
    public void beforeRegressionTest(Scenario scenario) {
        logger.info("Executing REGRESSION test: {}", scenario.getName());
    }

    @After("@smoke")
    public void afterSmokeTest(Scenario scenario) {
        logger.info("Completed SMOKE test: {} - Status: {}", 
            scenario.getName(), scenario.getStatus());
    }

    @After("@regression")
    public void afterRegressionTest(Scenario scenario) {
        logger.info("Completed REGRESSION test: {} - Status: {}", 
            scenario.getName(), scenario.getStatus());
    }
}
