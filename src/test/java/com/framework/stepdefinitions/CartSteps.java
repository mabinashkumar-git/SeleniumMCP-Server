package com.framework.stepdefinitions;

import com.framework.context.TestContext;
import com.framework.pages.CartPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Step definitions for the SauceDemo cart page.
 */
public class CartSteps {

    private final TestContext context;
    private final CartPage cartPage;

    public CartSteps(TestContext context) {
        this.context = context;
        this.cartPage = new CartPage(context.getDriver());
    }

    @Then("user should land on the {string} page")
    public void user_should_land_on_named_page(String expectedTitle) {
        assertEquals(cartPage.getPageTitle(), expectedTitle, "Page title did not match");
    }

    @And("user validates the added products are present in the cart and calculates the total price")
    public void user_validates_cart_products_and_calculates_total() {
        @SuppressWarnings("unchecked")
        List<String> addedProducts = (List<String>) context.get("addedProducts");

        List<String> cartItemNames = cartPage.getCartItemNames();

        for (String product : addedProducts) {
            assertTrue(cartItemNames.contains(product),
                    "Product added in a previous step was not found in the cart: " + product);
        }

        double cartTotal = cartPage.getCartTotalPrice();

        // Make the calculated total available to CheckoutSteps for
        // comparison against the "Item total" shown on the overview page.
        context.set("cartTotal", cartTotal);
    }
}
