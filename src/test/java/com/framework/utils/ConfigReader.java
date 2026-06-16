package com.framework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads {@code config.properties} from the test classpath once, and exposes
 * a simple {@link #get(String)} accessor.
 *
 * <p>Any property can be overridden at runtime via a JVM system property,
 * e.g. {@code mvn clean test -Dbrowser=firefox -Dheadless=true}.</p>
 */
public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream =
                     ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new IllegalStateException("config.properties not found on classpath " +
                        "(expected at src/test/resources/config.properties)");
            }
            PROPERTIES.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage(), e);
        }
    }

    private ConfigReader() {
    }

    /**
     * Returns the value for the given key, giving precedence to any JVM
     * system property of the same name (so values can be overridden from
     * the Maven command line).
     */
    public static String get(String key) {
        String systemProperty = System.getProperty(key);
        if (systemProperty != null && !systemProperty.isBlank()) {
            return systemProperty;
        }

        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("No configuration value found for key: " + key);
        }
        return value;
    }
}
