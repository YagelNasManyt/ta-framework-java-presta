package com.presta.listeners;

import com.microsoft.playwright.Page;
import com.presta.config.ConfigManager;
import com.presta.utils.BrowserManager;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.util.Optional;

public class AllureListener implements TestWatcher {
    private static final Logger logger = LoggerFactory.getLogger(AllureListener.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        logger.error("Test failed: {}", context.getDisplayName(), cause);
        
        if (ConfigManager.shouldTakeScreenshotOnFailure()) {
            captureScreenshot(context.getDisplayName());
        }
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        logger.info("Test passed: {}", context.getDisplayName());
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        logger.warn("Test aborted: {}", context.getDisplayName(), cause);
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        logger.info("Test disabled: {} - Reason: {}", 
            context.getDisplayName(), 
            reason.orElse("No reason provided"));
    }

    private void captureScreenshot(String testName) {
        try {
            Page page = BrowserManager.getPage();
            if (page != null) {
                byte[] screenshot = page.screenshot();
                Allure.addAttachment(
                    testName + " - Failure Screenshot",
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    ".png"
                );
                logger.info("Screenshot captured for failed test: {}", testName);
            }
        } catch (Exception e) {
            logger.error("Failed to capture screenshot", e);
        }
    }
}

