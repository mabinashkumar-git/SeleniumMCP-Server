package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page object for the "Checkout: Complete!" page
 * (https://www.saucedemo.com/checkout-complete.html).
 */
public class CheckoutCompletePage {

    @FindBy(className = "complete-header")
    private WebElement successMessage;

    @FindBy(id = "back-to-products")
    private WebElement backHomeButton;

    public CheckoutCompletePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }

    public void clickBackHome() {
        backHomeButton.click();
    }
}
