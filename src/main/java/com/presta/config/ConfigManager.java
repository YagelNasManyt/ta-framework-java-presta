package com.presta.config;

import org.aeonbits.owner.ConfigFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration Manager using Owner library for type-safe, zero-boilerplate
 * configuration.
 * 
 * Configuration loading priority:
 * 1. Environment-based config file (if -Denv=prod → config-prod.properties) -
 * HIGHEST
 * 2. System properties (-Dproperty=value for individual overrides) - MIDDLE
 * 3. config-local.properties (default fallback) - LOWEST
 * 
 * Usage Examples:
 * 
 * Default (local development):
 * ./gradlew test
 * → Loads: config-local.properties (with system property overrides)
 * 
 * Production environment:
 * ./gradlew test -Denv=prod
 * → Loads: config-prod.properties (with system property overrides)
 * 
 * Override individual property:
 * ./gradlew test -Dheadless=false
 * → Loads: config-local.properties but headless=false
 * 
 * Environment + property override:
 * ./gradlew test -Denv=prod -Dheadless=false
 * → Loads: config-prod.properties but headless=false
 * 
 * No more manual Properties loading, type conversion, or fallback logic needed!
 */
public class ConfigManager {
    private static final Logger logger = LoggerFactory.getLogger(ConfigManager.class);
    private static final AppConfig CONFIG = loadConfig();

    private static AppConfig loadConfig() {
        String env = System.getProperty("env");
        String configFileName;

        if (env != null && !env.trim().isEmpty()) {
            // Environment specified - use config-{env}.properties
            configFileName = "config-" + env.trim() + ".properties";
            logger.info("Environment '{}' detected. Loading configuration from: {}", env, configFileName);
        } else {
            // No environment - use default config-local.properties
            configFileName = "config-local.properties";
            logger.info("No environment specified. Loading configuration from: {} (with system property overrides)",
                    configFileName);
        }

        // Create config with priority: system properties → environment-specific file
        // Using Properties approach since Map doesn't work reliably with Owner
        Properties props = new java.util.Properties();

        // Load the environment-specific properties file
        try (InputStream input = ConfigManager.class.getClassLoader()
                .getResourceAsStream(configFileName)) {
            if (input != null) {
                props.load(input);
                logger.info("Successfully loaded properties from: {}", configFileName);
            } else {
                logger.warn("Could not find {}, falling back to config-local.properties", configFileName);
                // Try to load config-local.properties as fallback
                try (InputStream fallback = ConfigManager.class.getClassLoader()
                        .getResourceAsStream("config-local.properties")) {
                    if (fallback != null) {
                        props.load(fallback);
                    }
                }
            }
        } catch (IOException e) {
            logger.error("Error loading configuration file: {}", configFileName, e);
        }

        // System properties override file properties
        props.putAll(System.getProperties());

        return ConfigFactory.create(AppConfig.class, props);
    }

    /**
     * Get the AppConfig instance for direct access to all properties
     */
    public static AppConfig get() {
        return CONFIG;
    }

    // ============================================================
    // Convenience methods - delegates to Owner-managed config
    // ============================================================

    public static String getBaseUrl() {
        return CONFIG.baseUrl();
    }

    public static String getBrowser() {
        return CONFIG.browser();
    }

    public static boolean isHeadless() {
        return CONFIG.headless();
    }

    public static int getTimeout() {
        return CONFIG.timeout();
    }

    public static boolean shouldRecordVideo() {
        return CONFIG.recordVideo();
    }

    public static boolean shouldTakeScreenshotOnFailure() {
        return CONFIG.screenshotOnFailure();
    }
}
