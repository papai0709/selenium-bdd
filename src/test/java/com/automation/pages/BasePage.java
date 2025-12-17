package com.automation.pages;

import com.automation.driver.DriverManager;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base Page class with common methods and Selenium 4 features
 */
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final Logger logger = LogManager.getLogger(BasePage.class);

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Wait for element to be visible
     */
    @Step("Waiting for element to be visible")
    protected void waitForElementToBeVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        logger.debug("Element is now visible");
    }

    /**
     * Wait for element to be clickable
     */
    @Step("Waiting for element to be clickable")
    protected void waitForElementToBeClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        logger.debug("Element is now clickable");
    }

    /**
     * Click on element with wait
     */
    @Step("Clicking on element")
    protected void click(WebElement element) {
        waitForElementToBeClickable(element);
        element.click();
        logger.debug("Clicked on element: {}", element);
    }

    /**
     * Enter text in input field
     */
    @Step("Entering text: {text}")
    protected void enterText(WebElement element, String text) {
        waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
        logger.debug("Entered text '{}' in element", text);
    }

    /**
     * Get text from element
     */
    @Step("Getting text from element")
    protected String getText(WebElement element) {
        waitForElementToBeVisible(element);
        String text = element.getText();
        logger.debug("Retrieved text: {}", text);
        return text;
    }

    /**
     * Check if element is displayed
     */
    @Step("Checking if element is displayed")
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            logger.debug("Element is not displayed");
            return false;
        }
    }

    /**
     * Get current page URL
     */
    @Step("Getting current page URL")
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get page title
     */
    @Step("Getting page title")
    protected String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Navigate to URL
     */
    @Step("Navigating to URL: {url}")
    protected void navigateToUrl(String url) {
        driver.get(url);
        driver.manage().window().maximize();
        logger.info("Navigated to URL: {}", url);
    }

    /**
     * Refresh page
     */
    @Step("Refreshing page")
    public void refreshPage() {
        driver.navigate().refresh();
        logger.info("Page refreshed");
    }
}
