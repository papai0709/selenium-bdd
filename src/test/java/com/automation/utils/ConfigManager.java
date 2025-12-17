package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration Manager to read properties from config.properties file
 */
public class ConfigManager {
    private static final Logger logger = LogManager.getLogger(ConfigManager.class);
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";

    static {
        loadProperties();
    }

    private static void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH)) {
            properties.load(fis);
            logger.info("Configuration properties loaded successfully");
        } catch (IOException e) {
            logger.error("Failed to load configuration properties: {}", e.getMessage());
            throw new RuntimeException("Configuration file not found: " + CONFIG_FILE_PATH, e);
        }
    }

    public static String getProperty(String key) {
        // Check system properties first (for Maven -D parameters like -Dheadless=true)
        String systemValue = System.getProperty(key);
        if (systemValue != null) {
            logger.info("Using system property for key '{}': {}", key, systemValue);
            return systemValue;
        }

        // Fall back to config file properties
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property key '{}' not found in configuration file or system properties", key);
        }
        return value;
    }

    public static String getBrowser() {
        String browser = getProperty("browser");
        return browser != null ? browser : "chrome";
    }

    public static boolean isHeadless() {
        String headless = getProperty("headless");
        return headless != null ? Boolean.parseBoolean(headless) : false;
    }

    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }

    public static int getScriptTimeout() {
        return Integer.parseInt(getProperty("script.timeout"));
    }

    public static String getAppUrl() {
        return getProperty("app.url");
    }

    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("screenshot.on.failure"));
    }

    public static String getScreenshotDirectory() {
        return getProperty("screenshot.directory");
    }
}
