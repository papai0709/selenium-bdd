package com.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Login Page Object using Page Factory pattern
 */
public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(className = "login_logo")
    private WebElement loginLogo;

    public LoginPage() {
        super();
    }

    @Step("Opening login page")
    public void openLoginPage(String url) {
        navigateToUrl(url);
        logger.info("Login page opened");
    }

    @Step("Entering username: {username}")
    public void enterUsername(String username) {
        enterText(usernameField, username);
        logger.info("Entered username: {}", username);
    }

    @Step("Entering password")
    public void enterPassword(String password) {
        enterText(passwordField, password);
        logger.info("Password entered");
    }

    @Step("Clicking login button")
    public void clickLoginButton() {
        click(loginButton);
        logger.info("Login button clicked");
    }

    @Step("Performing login with username: {username}")
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        logger.info("Login performed for user: {}", username);
    }

    @Step("Getting error message")
    public String getErrorMessage() {
        String error = getText(errorMessage);
        logger.info("Error message retrieved: {}", error);
        return error;
    }

    @Step("Checking if login page is displayed")
    public boolean isLoginPageDisplayed() {
        boolean isDisplayed = isElementDisplayed(loginLogo);
        logger.info("Login page displayed: {}", isDisplayed);
        return isDisplayed;
    }

    @Step("Checking if error message is displayed")
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }

    @Step("After login just print message")
    public void afterLoginJustPrintMessage() {
        logger.info("Logged in successfully, this is just a print message.");
    }
}
