package com.framework.stepdefinitions;

import com.framework.context.TestContext;
import com.framework.pages.ProductsPage;
import com.framework.utils.ReusableMethods;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Step definitions for the SauceDemo Products / Inventory page.
 */
public class ProductsSteps {

    private final TestContext context;
    private final ProductsPage productsPage;
    private final ReusableMethods resuableMethods;

    public ProductsSteps(TestContext context, ReusableMethods resuableMethods) {
        this.context = context;
        this.productsPage = new ProductsPage(context.getDriver());
        this.resuableMethods = resuableMethods;
    }

    @When("user adds the following products to cart:")
    public void user_adds_products_to_cart(DataTable dataTable) throws InterruptedException {
        Thread.sleep(5000); // Temporary wait to ensure products are loaded before interaction
        resuableMethods.handleNativePopup(); // Handle any native popups that may appear
        System.out.println("Attempting to add products to cart: " + dataTable.asList());
        Thread.sleep(5000); // Additional wait to ensure any popups are dismissed before proceeding

        List<String> products = dataTable.asList();

        for (String product : products) {
            assertTrue(productsPage.isProductDisplayed(product),
                    "Product was not displayed on the Products page: " + product);
            productsPage.addProductToCart(product);
        }

        // Make the list of added products available to later steps
        // (e.g. CartSteps, which verifies they appear in the cart).
        context.set("addedProducts", products);
    }

    @Then("the cart icon should display {string} items")
    public void cart_icon_should_display_items(String expectedCount) {
        assertEquals(productsPage.getCartBadgeCount(), expectedCount,
                "Cart badge count did not match the number of products added");
    }

    @When("user clicks on the cart icon")
    public void user_clicks_on_cart_icon() {
        productsPage.clickCartIcon();
    }

    @Then("user should land on the Products page again")
    public void user_should_land_on_products_page_again() {
        assertEquals(productsPage.getPageTitle(), "Products",
                "User did not land back on the Products page");
    }
}
