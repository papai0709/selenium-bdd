package com.automation.stepdefinitions;

import com.automation.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Step Definitions for Products functionality
 */
public class ProductSteps {
    private static final Logger logger = LogManager.getLogger(ProductSteps.class);
    private final ProductsPage productsPage;

    public ProductSteps() {
        this.productsPage = new ProductsPage();
    }

    @Then("user should be redirected to products page")
    public void userShouldBeRedirectedToProductsPage() {
        logger.info("Step: Verifying user is on products page");
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Products page should be displayed");
    }

    @Then("products page title should be {string}")
    public void productsPageTitleShouldBe(String expectedTitle) {
        logger.info("Step: Verifying products page title: {}", expectedTitle);
        String actualTitle = productsPage.getPageTitle();
        Assert.assertEquals(actualTitle, expectedTitle, 
            "Products page title should match");
    }

    @Then("user should see {int} products")
    public void userShouldSeeProducts(int expectedCount) {
        logger.info("Step: Verifying product count: {}", expectedCount);
        int actualCount = productsPage.getProductCount();
        Assert.assertEquals(actualCount, expectedCount, 
            "Number of products should match");
    }

    @When("user adds product at index {int} to cart")
    public void userAddsProductAtIndexToCart(int index) {
        logger.info("Step: Adding product at index {} to cart", index);
        productsPage.addProductToCart(index);
    }

    @Then("cart should show {string} item")
    public void cartShouldShowItem(String expectedCount) {
        logger.info("Step: Verifying cart item count: {}", expectedCount);
        String actualCount = productsPage.getCartItemCount();
        Assert.assertEquals(actualCount, expectedCount, 
            "Cart item count should match");
    }

    @When("user clicks on logout")
    public void userClicksOnLogout() {
        logger.info("Step: User clicks on logout");
        productsPage.clickLogout();
    }
}
