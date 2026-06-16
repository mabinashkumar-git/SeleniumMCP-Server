package com.framework.stepdefinitions;

import com.framework.context.TestContext;
import com.framework.pages.AutomationExerciseAccountCreatedPage;
import com.framework.pages.AutomationExerciseSignupPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertTrue;

public class AutomationExerciseSignupSteps {

    private final TestContext context;
    private final AutomationExerciseSignupPage signupPage;
    private final AutomationExerciseAccountCreatedPage accountCreatedPage;

    public AutomationExerciseSignupSteps(TestContext context) {
        this.context = context;
        this.signupPage = new AutomationExerciseSignupPage(context.getDriver());
        this.accountCreatedPage = new AutomationExerciseAccountCreatedPage(context.getDriver());
    }

    @Given("the user is on the AutomationExercise home page")
    public void user_on_home_page() {
        signupPage.openHomePage();
    }

    @When("the user navigates to Signup Login")
    public void navigate_to_signup_login() {
        signupPage.clickSignupLogin();
    }

    @When("the user provides name {string} and a unique email")
    public void provide_name_and_unique_email(String name) {
        String unique = String.valueOf(System.currentTimeMillis());
        String email = "test+" + unique + "@example.com";
        // store email for later use if needed
        context.set("signupEmail", email);
        signupPage.fillNameAndEmail(name, email);
    }

    @And("the user fills account information with password {string} and DOB {string},{string},{string}")
    public void fill_account_info(String password, String day, String month, String year) {
        signupPage.selectTitleMr();
        signupPage.setPassword(password);
        signupPage.selectDOB(day, month, year);
    }

    @And("the user fills address information with first name {string}, last name {string}, address {string}, country {string}, state {string}, city {string}, zipcode {string}, mobile {string}")
    public void fill_address_info(String firstName, String lastName, String address, String country,
                                  String state, String city, String zipcode, String mobile) {
        signupPage.fillAddress(firstName, lastName, address, country, state, city, zipcode, mobile);
    }

    @And("the user submits the Create Account form")
    public void submit_create_account() {
        signupPage.clickCreateAccount();
    }

    @Then("the account should be created with header {string}")
    public void verify_account_created(String expectedHeader) {
        // retry couple times because site is flaky
        boolean ok = false;
        for (int i = 0; i < 3; i++) {
            try {
                if (accountCreatedPage.isAccountCreatedHeaderPresent()) { ok = true; break; }
            } catch (Exception ignored) {}
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        }
        assertTrue(ok, "Expected account created header not found");
    }

    @And("the user clicks Continue and then Logout")
    public void continue_and_logout() {
        accountCreatedPage.clickContinue();
        // small wait may be needed; Hooks in framework handle waits generally. Attempt logout if present.
        accountCreatedPage.clickLogoutIfPresent();
    }
}
