package com.automation.stepdefinitions;

import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

/**
 * Step Definitions for DataTable scenarios
 */
public class DataTableSteps {
    private static final Logger logger = LogManager.getLogger(DataTableSteps.class);
    private final LoginPage loginPage;
    private final ProductsPage productsPage;

    public DataTableSteps() {
        this.loginPage = new LoginPage();
        this.productsPage = new ProductsPage();
    }

    @When("user logs in with the following credentials:")
    public void userLogsInWithFollowingCredentials(DataTable dataTable) {
        logger.info("Step: User logs in with multiple credentials from DataTable");
        
        List<Map<String, String>> credentials = dataTable.asMaps(String.class, String.class);
        
        for (Map<String, String> credential : credentials) {
            String username = credential.get("username");
            System.out.println(username);
            String password = credential.get("password");
            boolean shouldSucceed = Boolean.parseBoolean(credential.get("shouldSucceed"));
            
            logger.info("Testing login for user: {} - Expected to succeed: {}", 
                username, shouldSucceed);
            
            // Perform login
            loginPage.login(username, password);
            
            // Verify result based on expectation
            if (shouldSucceed) {
                Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
                    "Login should succeed for user: " + username);
                logger.info("Login successful for user: {}", username);
                
                // Logout to test next user
                productsPage.clickLogout();
            } else {
                Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Login should fail for user: " + username);
                logger.info("Login failed as expected for user: {}", username);
                
                // Refresh page to clear error and test next user
                loginPage.refreshPage();
            }
        }
    }
}
