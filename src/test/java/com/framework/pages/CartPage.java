package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page object for the SauceDemo cart page (https://www.saucedemo.com/cart.html).
 */
public class CartPage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    /** @return the page title, e.g. "Your Cart". */
    public String getPageTitle() {
        return pageTitle.getText();
    }

    /** @return the display names of every product currently in the cart. */
    public List<String> getCartItemNames() {
        return cartItems.stream()
                .map(item -> item.findElement(By.className("inventory_item_name")).getText())
                .collect(Collectors.toList());
    }

    /** @return the sum of the prices of all items currently in the cart. */
    public double getCartTotalPrice() {
        return cartItems.stream()
                .map(item -> item.findElement(By.className("inventory_item_price")).getText())
                .mapToDouble(priceText -> Double.parseDouble(priceText.replace("$", "")))
                .sum();
    }

    public void clickCheckout() {
        checkoutButton.click();
    }
}
