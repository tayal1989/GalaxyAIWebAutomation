package com.galaxyai.framework.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton ConfigReader - Loads and caches config.properties.
 * Provides typed getters for all configuration values.
 */
public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader instance;
    private final Properties properties;

    private ConfigReader() {
        properties = new Properties();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new RuntimeException("config.properties not found on classpath");
            }
            properties.load(in);
            log.info("config.properties loaded successfully");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static synchronized ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    // --- Typed Getters ---

    public String getBaseUrl() {
        return get("base.url");
    }

    public String getBrowser() {
        return get("browser");
    }

    public int getImplicitWait() {
        return Integer.parseInt(get("implicit.wait"));
    }

    public int getExplicitWait() {
        return Integer.parseInt(get("explicit.wait"));
    }

    public int getPageLoadTimeout() {
        return Integer.parseInt(get("page.load.timeout"));
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public String getScreenshotPath() {
        return get("screenshot.path");
    }

    public String getReportsPath() {
        return get("reports.path");
    }

    public int getRetryCount() {
        return Integer.parseInt(get("retry.count"));
    }

    private String get(String key) {
        // System property overrides config file (useful for CI pipeline)
        String value = System.getProperty(key, properties.getProperty(key));
        if (value == null || value.isBlank()) {
            throw new RuntimeException("Missing property: " + key);
        }
        return value.trim();
    }
}
