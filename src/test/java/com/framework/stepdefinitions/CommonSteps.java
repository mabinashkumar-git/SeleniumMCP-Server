package com.framework.stepdefinitions;

import com.framework.context.TestContext;
import com.framework.utils.ConfigReader;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;

import static org.testng.Assert.assertTrue;

/**
 * Step definitions shared across feature files (e.g. the Background step
 * that confirms the application has loaded).
 */
public class CommonSteps {

    private final TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @Given("user opens the browser and launches the SauceDemo application")
    public void user_opens_browser_and_launches_app() {
        // The browser is already launched and navigated to base.url by the
        // @Before hook in Hooks.java - this step simply confirms the application loaded successfully.
        WebDriver driver = context.getDriver();
        String expectedBaseUrl = ConfigReader.get("base.url");

        assertTrue(driver.getCurrentUrl().contains(expectedBaseUrl.replace("https://", "").replace("/", "")),
                "SauceDemo application did not load. Current URL: " + driver.getCurrentUrl());
    }
}
