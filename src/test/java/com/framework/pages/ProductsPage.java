package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

/**
 * Page object for the SauceDemo Products / Inventory page
 * (https://www.saucedemo.com/inventory.html).
 */
public class ProductsPage {

    private final WebDriver driver;

    @FindBy(className = "app_logo")
    private WebElement appLogo;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private List<WebElement> cartBadge;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /** @return text of the "Swag Labs" logo/header at the top of the page. */
    public String getAppLogoText() {
        return appLogo.getText();
    }

    /** @return the page title (e.g. "Products"). */
    public String getPageTitle() {
        return pageTitle.getText();
    }

    /**
     * @return {@code true} if a product tile with the given exact name is
     * present on the page.
     */
    public boolean isProductDisplayed(String productName) {
        List<WebElement> matches = driver.findElements(
                By.xpath("//div[@class='inventory_item_name ' and text()='" + productName + "']"));
        return !matches.isEmpty();
    }

    /**
     * Clicks the "Add to cart" button for the given product, deriving the
     * button's element id from the product name the same way the
     * application does, e.g.
     * "Sauce Labs Bike Light" -&gt; "add-to-cart-sauce-labs-bike-light".
     */
    public void addProductToCart(String productName) {
        String elementId = "add-to-cart-" + productName.toLowerCase().replaceAll("[^a-z0-9]+", "-");
        elementId = elementId.replaceAll("-$", "");
        driver.findElement(By.id(elementId)).click();
    }

    /** @return the number shown on the cart badge, or "0" if no badge is shown. */
    public String getCartBadgeCount() {
        return cartBadge.isEmpty() ? "0" : cartBadge.get(0).getText();
    }

    public void clickCartIcon() {
        cartIcon.click();
    }
}
