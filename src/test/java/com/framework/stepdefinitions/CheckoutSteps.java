package com.framework.stepdefinitions;

import com.framework.context.TestContext;
import com.framework.pages.CheckoutCompletePage;
import com.framework.pages.CheckoutInfoPage;
import com.framework.pages.CheckoutOverviewPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.testng.Assert.assertEquals;

/**
 * Step definitions covering the SauceDemo checkout flow:
 * Cart -&gt; Checkout: Your Information -&gt; Checkout: Overview -&gt; Checkout: Complete!
 */
public class CheckoutSteps {

    private final TestContext context;
    private final CheckoutInfoPage checkoutInfoPage;
    private final CheckoutOverviewPage checkoutOverviewPage;
    private final CheckoutCompletePage checkoutCompletePage;

    public CheckoutSteps(TestContext context) {
        this.context = context;
        WebDriver driver = context.getDriver();
        this.checkoutInfoPage = new CheckoutInfoPage(driver);
        this.checkoutOverviewPage = new CheckoutOverviewPage(driver);
        this.checkoutCompletePage = new CheckoutCompletePage(driver);
    }

    @When("user enters checkout details with first name {string}, last name {string} and postal code {string}")
    public void user_enters_checkout_details(String firstName, String lastName, String postalCode) {
        checkoutInfoPage.enterDetails(firstName, lastName, postalCode);
    }

    /**
     * Generic "click a named button" step, used for buttons that live on
     * different pages of the checkout flow (Checkout / Continue / Finish).
     * The "Back Home" button is handled separately below because that step
     * also includes an explicit wait.
     */
    @When("user clicks on the {string} button")
    public void user_clicks_on_button(String buttonName) {
        WebDriver driver = context.getDriver();

        switch (buttonName) {
            case "Checkout":
                driver.findElement(By.id("checkout")).click();
                break;
            case "Continue":
                checkoutInfoPage.clickContinue();
                break;
            case "Finish":
                checkoutOverviewPage.clickFinish();
                break;
            default:
                throw new IllegalArgumentException("No handler defined for button: " + buttonName);
        }
    }

    @When("user clicks on the {string} button and waits for {int} seconds")
    public void user_clicks_on_button_and_waits(String buttonName, int seconds) throws InterruptedException {
        if ("Back Home".equals(buttonName)) {
            checkoutCompletePage.clickBackHome();
        } else {
            user_clicks_on_button(buttonName);
        }
        Thread.sleep(seconds * 1000L);
    }

    @Then("the item total excluding tax should match the calculated cart total")
    public void item_total_should_match_calculated_cart_total() {
        double cartTotal = (double) context.get("cartTotal");
        double itemTotal = checkoutOverviewPage.getItemTotal();

        assertEquals(itemTotal, cartTotal, 0.001,
                "'Item total' on the checkout overview page did not match the sum of cart item prices");
    }

    @Then("the success message {string} should be displayed")
    public void success_message_should_be_displayed(String expectedMessage) {
        assertEquals(checkoutCompletePage.getSuccessMessage(), expectedMessage,
                "Order success message did not match");
    }
}
