package com.framework.context;

import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

/**
 * Shared state container.
 *
 * <p>Cucumber's PicoContainer dependency injection creates exactly <b>one
 * instance of this class per scenario</b> and injects that same instance
 * into {@code Hooks} and every step-definition class whose constructor
 * declares a {@code TestContext} parameter. This is how the WebDriver
 * instance and any data collected in one step (e.g. the calculated cart
 * total) become available to later steps - without resorting to static
 * fields, which would break parallel execution.</p>
 */
public class TestContext {

    private WebDriver driver;
    private Scenario scenario;
    private int stepCounter = 0;
    private final Map<String, Object> data = new HashMap<>();

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public Scenario getScenario() {
        return scenario;
    }

    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    /**
     * @return the next 1-based step number for the current scenario.
     * Used purely to give screenshot files a sortable, sequential name.
     */
    public int nextStepNumber() {
        return ++stepCounter;
    }

    public void set(String key, Object value) {
        data.put(key, value);
    }

    public Object get(String key) {
        return data.get(key);
    }
}
