package com.framework.stepdefinitions;

import com.framework.context.TestContext;
import com.framework.pages.LoginPage;
import com.framework.pages.ProductsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Step definitions for the SauceDemo login page.
 */
public class LoginSteps {

    private final TestContext context;
    private final LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
        this.loginPage = new LoginPage(context.getDriver());
    }

    @Then("user validates that {string} is listed as a suggested username")
    public void user_validates_suggested_username(String expectedUsername) {
        assertTrue(loginPage.getSuggestedUsernames().contains(expectedUsername),
                "Expected username '" + expectedUsername + "' was not found in the suggested usernames list: "
                        + loginPage.getSuggestedUsernames());
    }

    @And("user validates that {string} is displayed as the password for all users")
    public void user_validates_suggested_password(String expectedPassword) {
        assertTrue(loginPage.getSuggestedPasswordText().contains(expectedPassword),
                "Expected password '" + expectedPassword + "' was not found in: "
                        + loginPage.getSuggestedPasswordText());
    }

    @When("user logs in with username {string} and password {string}")
    public void user_logs_in_with_credentials(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("user should land on the Products page with header {string}")
    public void user_should_land_on_products_page_with_header(String expectedHeader) {
        ProductsPage productsPage = new ProductsPage(context.getDriver());

        assertEquals(productsPage.getAppLogoText(), expectedHeader,
                "Top header/logo text did not match");
        assertEquals(productsPage.getPageTitle(), "Products",
                "Page title did not match 'Products'");
    }
}
