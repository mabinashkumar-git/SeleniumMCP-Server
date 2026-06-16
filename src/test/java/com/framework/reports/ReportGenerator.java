package com.framework.reports;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

import java.io.File;
import java.util.Collections;
import java.util.List;

/**
 * Generates a polished, standalone HTML report (with embedded step
 * screenshots) from the Cucumber JSON output produced by {@code TestRunner}.
 *
 * <p>This runs automatically as part of {@code mvn clean verify} (bound to
 * the {@code verify} phase via the exec-maven-plugin in {@code pom.xml}),
 * or it can be run directly:</p>
 * <pre>
 *   mvn clean test
 *   mvn exec:java -Dexec.mainClass=com.framework.reports.ReportGenerator
 * </pre>
 *
 * <p>Output: {@code test-output/cucumber-html-reports/overview-features.html}</p>
 */
public class ReportGenerator {

    public static void main(String[] args) {
        File reportOutputDirectory = new File("test-output/cucumber-html-reports");

        List<String> jsonFiles = Collections.singletonList("test-output/cucumber-reports/cucumber.json");

        Configuration configuration = new Configuration(reportOutputDirectory, "Selenium Cucumber BDD Framework");
        configuration.setBuildNumber(String.valueOf(System.currentTimeMillis()));

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
        reportBuilder.generateReports();

        System.out.println("Cucumber HTML report generated at: "
                + new File(reportOutputDirectory, "cucumber-html-reports/overview-features.html").getAbsolutePath());
    }
}
