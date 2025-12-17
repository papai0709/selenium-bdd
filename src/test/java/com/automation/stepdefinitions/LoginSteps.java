package com.automation.stepdefinitions;

import com.automation.pages.LoginPage;
import com.automation.utils.ConfigManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Step Definitions for Login functionality
 */
public class LoginSteps {
    private static final Logger logger = LogManager.getLogger(LoginSteps.class);
    private final LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage();
    }

    @Given("user is on the login page")
    public void userIsOnTheLoginPage() {
        logger.info("Step: User is on the login page");
        String appUrl = ConfigManager.getAppUrl();
        loginPage.openLoginPage(appUrl);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), 
            "Login page should be displayed");
    }

    @When("user enters username {string}")
    public void userEntersUsername(String username) {
        logger.info("Step: User enters username: {}", username);
        loginPage.enterUsername(username);
    }

    @When("user enters password {string}")
    public void userEntersPassword(String password) {
        logger.info("Step: User enters password");
        loginPage.enterPassword(password);
    }

    @When("user clicks on login button")
    public void userClicksOnLoginButton() {
        logger.info("Step: User clicks on login button");
        loginPage.clickLoginButton();
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogsInWithUsernameAndPassword(String username, String password) {
        logger.info("Step: User logs in with username: {}", username);
        loginPage.login(username, password);
    }

    @Then("error message {string} should be displayed")
    public void errorMessageShouldBeDisplayed(String expectedError) {
        logger.info("Step: Verifying error message: {}", expectedError);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed");
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedError), 
            "Expected error message to contain: " + expectedError + " but got: " + actualError);
    }

    @Then("error message should be displayed")
    public void errorMessageShouldBeDisplayed() {
        logger.info("Step: Verifying error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed");
    }

    @When("user logs in with junk username {string} and password {string}")
    public void userLogsInWithJunkUsernameAndPassword(String arg0, String arg1) {
        logger.info("Step: User logs in with junk username and password");
        loginPage.login("junkUser", "junkPass");
    }

    @Then("just print message")
    public void justPrintMessage() {
        loginPage.afterLoginJustPrintMessage();
    }
}
