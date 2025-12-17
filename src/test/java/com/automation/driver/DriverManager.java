package com.automation.driver;

import com.automation.utils.ConfigManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * DriverManager using Selenium 4.6+ Native Driver Management
 * Thread-safe WebDriver management
 * No external driver manager library needed - Selenium handles driver downloads automatically
 */
public class DriverManager {
    private static final Logger logger = LogManager.getLogger(DriverManager.class); // Logger instance
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>(); // Thread-safe WebDriver instance

    private DriverManager() {
        // Private constructor to prevent instantiation
    }

    /**
     * Initialize WebDriver based on browser type
     */
    public static void initializeDriver() {
        String browser = ConfigManager.getBrowser().toLowerCase();
        boolean headless = ConfigManager.isHeadless();

        logger.info("Initializing {} driver in {} mode", browser, headless ? "headless" : "normal");

        WebDriver webDriver;
        
        switch (browser) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }
                chromeOptions.addArguments("--remote-allow-origins=*");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-gpu");
                chromeOptions.addArguments("--window-size=1920,1080");
                chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                webDriver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("--headless");
                }
                webDriver = new FirefoxDriver(firefoxOptions);
                break;

            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments("--headless");
                }
                webDriver = new EdgeDriver(edgeOptions);
                break;

            default:
                throw new IllegalArgumentException("Browser type not supported: " + browser);
        }

        // Set timeouts using Selenium 4 Duration API
        webDriver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(ConfigManager.getImplicitWait()));
        webDriver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(ConfigManager.getPageLoadTimeout()));
        webDriver.manage().timeouts()
                .scriptTimeout(Duration.ofSeconds(ConfigManager.getScriptTimeout()));

        webDriver.manage().window().maximize();
        driver.set(webDriver);
        
        logger.info("WebDriver initialized successfully: {}", webDriver.getClass().getSimpleName());
    }

    /**
     * Get the current thread's WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new IllegalStateException("WebDriver is not initialized. Call initializeDriver() first.");
        }
        return driver.get();
    }

    /**
     * Quit the WebDriver and remove from ThreadLocal
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            logger.info("Quitting WebDriver");
            driver.get().quit();
            driver.remove();
        }
    }
}
