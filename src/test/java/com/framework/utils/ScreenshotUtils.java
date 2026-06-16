package com.framework.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Captures screenshots in two complementary forms:
 * <ul>
 *     <li>as in-memory PNG bytes - attached directly to the Cucumber
 *         scenario so it shows up inline in the HTML/JSON report for the
 *         step it was taken after, and</li>
 *     <li>as a PNG file on disk under {@code screenshot.dir} - useful for
 *         quick visual review, sharing, or debugging outside the report.</li>
 * </ul>
 */
public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    /**
     * @return the screenshot of the current browser state as raw PNG bytes.
     */
    public static byte[] captureScreenshotAsBytes(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    /**
     * Saves a screenshot to {@code screenshot.dir} (see config.properties).
     * The file name encodes the scenario name, a sequential step number
     * (so files sort in execution order) and a timestamp (to guarantee
     * uniqueness across runs).
     *
     * @param driver       active WebDriver instance
     * @param scenarioName name of the currently executing scenario
     * @param stepNumber   1-based index of the step within the scenario
     * @return the absolute path of the saved screenshot file
     */
    public static String captureScreenshotToFile(WebDriver driver, String scenarioName, int stepNumber) {
        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String safeScenarioName = scenarioName.replaceAll("[^a-zA-Z0-9-_]", "_");
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
            String fileName = String.format("%s_step%02d_%s.png", safeScenarioName, stepNumber, timestamp);

            Path screenshotDir = Paths.get(ConfigReader.get("screenshot.dir"));
            Files.createDirectories(screenshotDir);

            Path destination = screenshotDir.resolve(fileName);
            Files.copy(source.toPath(), destination);

            return destination.toAbsolutePath().toString();

        } catch (IOException e) {
            throw new RuntimeException("Failed to capture screenshot to file: " + e.getMessage(), e);
        }
    }
}
