package com.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Products Page Object
 */
public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(css = ".inventory_item .inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(css = ".inventory_item .inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(css = "button[id^='add-to-cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    public ProductsPage() {
        super();
    }

    @Step("Checking if products page is displayed")
    public boolean isProductsPageDisplayed() {
        boolean isDisplayed = isElementDisplayed(pageTitle);
        logger.info("Products page displayed: {}", isDisplayed);
        return isDisplayed;
    }

    @Step("Getting page title")
    public String getPageTitle() {
        String title = getText(pageTitle);
        logger.info("Page title: {}", title);
        return title;
    }

    @Step("Getting number of products")
    public int getProductCount() {
        int count = productItems.size();
        logger.info("Number of products: {}", count);
        return count;
    }

    @Step("Adding product to cart by index: {index}")
    public void addProductToCart(int index) {
        if (index < addToCartButtons.size()) {
            click(addToCartButtons.get(index));
            logger.info("Product at index {} added to cart", index);
        } else {
            logger.error("Invalid product index: {}", index);
        }
    }

    @Step("Getting cart item count")
    public String getCartItemCount() {
        if (isElementDisplayed(cartBadge)) {
            String count = getText(cartBadge);
            logger.info("Cart item count: {}", count);
            return count;
        }
        logger.info("Cart is empty");
        return "0";
    }

    @Step("Clicking on shopping cart")
    public void clickShoppingCart() {
        click(shoppingCartIcon);
        logger.info("Clicked on shopping cart");
    }

    @Step("Opening menu")
    public void openMenu() {
        click(menuButton);
        logger.info("Menu opened");
    }

    @Step("Clicking logout")
    public void clickLogout() {
        openMenu();
        waitForElementToBeClickable(logoutLink);
        click(logoutLink);
        logger.info("Logout clicked");
    }

    @Step("Getting product name by index: {index}")
    public String getProductName(int index) {
        if (index < productNames.size()) {
            String name = getText(productNames.get(index));
            logger.info("Product name at index {}: {}", index, name);
            return name;
        }
        logger.error("Invalid product index: {}", index);
        return "";
    }

    @Step("Getting product price by index: {index}")
    public String getProductPrice(int index) {
        if (index < productPrices.size()) {
            String price = getText(productPrices.get(index));
            logger.info("Product price at index {}: {}", index, price);
            return price;
        }
        logger.error("Invalid product index: {}", index);
        return "";
    }
}
