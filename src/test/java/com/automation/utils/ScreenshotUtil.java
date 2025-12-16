package com.automation.utils;

import com.automation.driver.DriverManager;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot utility for capturing screenshots on test failure
 */
public class ScreenshotUtil {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);

    /**
     * Capture screenshot and save to file
     */
    public static String captureScreenshot(String screenshotName) {
        WebDriver driver = DriverManager.getDriver();
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = screenshotName + "_" + timestamp + ".png";
        String directory = ConfigManager.getScreenshotDirectory();
        String filePath = directory + "/" + fileName;

        try {
            // Create directory if it doesn't exist
            File screenshotDir = new File(directory);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Take screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(filePath);
            FileUtils.copyFile(source, destination);

            logger.info("Screenshot captured: {}", filePath);
            return filePath;

        } catch (IOException e) {
            logger.error("Failed to capture screenshot: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Capture screenshot and attach to Allure report
     */
    public static void captureScreenshotForAllure(String screenshotName) {
        try {
            WebDriver driver = DriverManager.getDriver();
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            
            // Attach to Allure report
            Allure.addAttachment(screenshotName, "image/png", 
                new ByteArrayInputStream(screenshot), ".png");
            
            logger.info("Screenshot attached to Allure report: {}", screenshotName);
        } catch (Exception e) {
            logger.error("Failed to attach screenshot to Allure: {}", e.getMessage());
        }
    }

    /**
     * Capture screenshot both as file and attach to Allure
     */
    public static void captureScreenshotComplete(String scenarioName) {
        captureScreenshot(scenarioName);
        captureScreenshotForAllure(scenarioName);
    }
}
