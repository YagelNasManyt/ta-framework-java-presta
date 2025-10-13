package com.presta.config;

import org.aeonbits.owner.Config;

/**
 * Application configuration interface using Owner library.
 * 
 * Configuration loading priority:
 * 1. System properties (-Dproperty=value)
 * 2. Default config-local.properties
 * 
 * Usage:
 * - Default: Uses config-local.properties
 * - Override property: ./gradlew test -Dheadless=false
 * 
 * Note: To use a different config file, you can create a custom ConfigFactory.create() call
 * or use system properties to override individual values.
 */
@Config.Sources({
    "system:properties",                    // 1st priority: System properties
    "classpath:config-local.properties"     // 2nd: Default config file
})
@Config.LoadPolicy(Config.LoadType.MERGE)
public interface AppConfig extends Config {
    
    @Config.Key("base.url")
    String baseUrl();
    
    @Config.Key("browser")
    @Config.DefaultValue("chromium")
    String browser();
    
    @Config.Key("headless")
    @Config.DefaultValue("true")
    boolean headless();
    
    @Config.Key("timeout")
    @Config.DefaultValue("30000")
    int timeout();
    
    @Config.Key("record.video")
    @Config.DefaultValue("false")
    boolean recordVideo();
    
    @Config.Key("screenshot.on.failure")
    @Config.DefaultValue("true")
    boolean screenshotOnFailure();
}

