package com.presta.base;

import com.microsoft.playwright.Page;
import com.presta.config.ConfigManager;
import com.presta.listeners.AllureListener;
import com.presta.utils.BrowserManager;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ExtendWith(AllureListener.class)
public class BaseTest {
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected Page page;

    @BeforeEach
    public void setUp() {
        logger.info("Setting up test environment");
        BrowserManager.initializeBrowser();
        page = BrowserManager.getPage();
        
        // Add environment information to Allure report
        Allure.addAttachment("Environment", "text/plain",
            String.format("Browser: %s\nHeadless: %s\nBase URL: %s",
                ConfigManager.getBrowser(),
                ConfigManager.isHeadless(),
                ConfigManager.getBaseUrl()));
    }

    @AfterEach
    public void tearDown() {
        logger.info("Tearing down test environment");
        BrowserManager.quitBrowser();
    }

    protected void navigateToBaseUrl() {
        page.navigate(ConfigManager.getBaseUrl());
    }
}

