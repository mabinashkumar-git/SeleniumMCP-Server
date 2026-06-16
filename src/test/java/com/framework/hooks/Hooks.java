package com.framework.hooks;

import com.framework.context.TestContext;
import com.framework.utils.ConfigReader;
import com.framework.utils.DriverFactory;
import com.framework.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

/**
 * Cucumber lifecycle hooks.
 *
 * <p><b>Screenshot strategy:</b> {@link #afterStep(Scenario)} runs after
 * every single Gherkin step (Given/When/Then/And/But) of every scenario and:</p>
 * <ol>
 *     <li>attaches a PNG screenshot directly to the Cucumber {@code Scenario},
 *         so it is embedded inline in the generated HTML/JSON report right
 *         next to the step that produced it, and</li>
 *     <li>additionally saves the same screenshot to
 *         {@code test-output/screenshots/} on disk for quick standalone
 *         review.</li>
 * </ol>
 *
 * <p>On failure, {@link #tearDown(Scenario)} captures one extra,
 * clearly-labelled "FAILURE" screenshot before the browser is closed.</p>
 */
public class Hooks {

    private final TestContext context;

    /**
     * Same {@link TestContext} instance is injected here and into every
     * step-definition class for this scenario (PicoContainer DI).
     */
    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) {
        WebDriver driver = DriverFactory.initDriver();
        context.setDriver(driver);
        context.setScenario(scenario);

        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("page.load.timeout.seconds"))));

        driver.get(ConfigReader.get("base.url"));
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        WebDriver driver = context.getDriver();
        if (driver == null) {
            return;
        }

        // 1. Embed screenshot directly in the Cucumber report for this step
        try {
            if (driver.getWindowHandles() != null && driver.getWindowHandles().size() > 0) {
                byte[] screenshotBytes = ScreenshotUtils.captureScreenshotAsBytes(driver);
                scenario.attach(screenshotBytes, "image/png", "Step screenshot");

                // 2. Persist the same screenshot to disk for independent reference
                int stepNumber = context.nextStepNumber();
                ScreenshotUtils.captureScreenshotToFile(driver, scenario.getName(), stepNumber);
            }
        } catch (org.openqa.selenium.WebDriverException e) {
            // window already closed or driver invalid; skip embedding screenshot
            System.out.println("Skipping step screenshot: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error capturing step screenshot: " + e.getMessage());
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = context.getDriver();
        if (driver != null) {
            if (scenario.isFailed()) {
                try {
                    if (driver.getWindowHandles() != null && driver.getWindowHandles().size() > 0) {
                        byte[] failureScreenshot = ScreenshotUtils.captureScreenshotAsBytes(driver);
                        scenario.attach(failureScreenshot, "image/png", "FAILURE screenshot");

                        int stepNumber = context.nextStepNumber();
                        ScreenshotUtils.captureScreenshotToFile(driver,  "FAILURE_" + scenario.getName(), stepNumber);
                    }
                } catch (org.openqa.selenium.WebDriverException e) {
                    System.out.println("Skipping failure screenshot: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Unexpected error capturing failure screenshot: " + e.getMessage());
                }
            }
            DriverFactory.quitDriver();
        }
    }
}
