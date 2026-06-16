package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page object for the "Checkout: Overview" step
 * (https://www.saucedemo.com/checkout-step-two.html).
 */
public class CheckoutOverviewPage {

    @FindBy(className = "summary_subtotal_label")
    private WebElement subtotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckoutOverviewPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    /**
     * @return the "Item total" value (i.e. the cart subtotal, excluding
     * tax), parsed from text such as {@code "Item total: $25.98"}.
     */
    public double getItemTotal() {
        return Double.parseDouble(subtotalLabel.getText().replaceAll("[^0-9.]", ""));
    }

    /**
     * @return the tax amount, parsed from text such as {@code "Tax: $2.08"}.
     */
    public double getTax() {
        return Double.parseDouble(taxLabel.getText().replaceAll("[^0-9.]", ""));
    }

    /**
     * @return the grand total, parsed from text such as
     * {@code "Total: $28.06"}.
     */
    public double getTotal() {
        return Double.parseDouble(totalLabel.getText().replaceAll("[^0-9.]", ""));
    }

    public void clickFinish() {
        finishButton.click();
    }
}
