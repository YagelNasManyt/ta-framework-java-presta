package com.presta.utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for capturing and managing screenshots
 */
public class ScreenshotUtil {
    private static final Logger logger = LoggerFactory.getLogger(ScreenshotUtil.class);
    private static final String SCREENSHOT_DIR = "build/screenshots/";

    /**
     * Capture screenshot and attach to Allure report
     * 
     * @param page Playwright page object
     * @param name Screenshot name
     */
    public static void captureScreenshot(Page page, String name) {
        try {
            byte[] screenshot = page.screenshot();
            Allure.addAttachment(name, "image/png", 
                new ByteArrayInputStream(screenshot), ".png");
            logger.info("Screenshot captured: {}", name);
        } catch (Exception e) {
            logger.error("Failed to capture screenshot: {}", name, e);
        }
    }

    /**
     * Capture screenshot and save to file
     * 
     * @param page Playwright page object
     * @param fileName File name for screenshot
     * @return Path to saved screenshot
     */
    public static Path captureAndSaveScreenshot(Page page, String fileName) {
        try {
            // Create screenshots directory if it doesn't exist
            Path screenshotDir = Paths.get(SCREENSHOT_DIR);
            if (!Files.exists(screenshotDir)) {
                Files.createDirectories(screenshotDir);
            }

            // Generate filename with timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fullFileName = fileName + "_" + timestamp + ".png";
            Path screenshotPath = screenshotDir.resolve(fullFileName);

            // Capture and save screenshot
            page.screenshot(new Page.ScreenshotOptions().setPath(screenshotPath));
            
            logger.info("Screenshot saved: {}", screenshotPath);
            return screenshotPath;
        } catch (IOException e) {
            logger.error("Failed to save screenshot: {}", fileName, e);
            return null;
        }
    }

    /**
     * Capture full page screenshot (including scrollable content)
     * 
     * @param page Playwright page object
     * @param name Screenshot name
     */
    public static void captureFullPageScreenshot(Page page, String name) {
        try {
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            Allure.addAttachment(name + " - Full Page", "image/png", 
                new ByteArrayInputStream(screenshot), ".png");
            logger.info("Full page screenshot captured: {}", name);
        } catch (Exception e) {
            logger.error("Failed to capture full page screenshot: {}", name, e);
        }
    }

    /**
     * Capture screenshot of specific element
     * 
     * @param page Playwright page object
     * @param selector Element selector
     * @param name Screenshot name
     */
    public static void captureElementScreenshot(Page page, String selector, String name) {
        try {
            byte[] screenshot = page.locator(selector).screenshot();
            Allure.addAttachment(name + " - Element", "image/png", 
                new ByteArrayInputStream(screenshot), ".png");
            logger.info("Element screenshot captured: {}", name);
        } catch (Exception e) {
            logger.error("Failed to capture element screenshot: {}", name, e);
        }
    }
}

