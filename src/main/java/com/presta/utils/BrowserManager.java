package com.presta.utils;

import com.microsoft.playwright.*;
import com.presta.config.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Paths;

public class BrowserManager {
    private static final Logger logger = LoggerFactory.getLogger(BrowserManager.class);
    private static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    private static final ThreadLocal<Page> page = new ThreadLocal<>();

    public static void initializeBrowser() {
        
        playwright.set(Playwright.create());
        
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(ConfigManager.isHeadless())
                .setArgs(java.util.Arrays.asList(
                    "--disable-blink-features=AutomationControlled",
                    "--disable-dev-shm-usage"
                ));

        String browserType = ConfigManager.getBrowser().toLowerCase();
        switch (browserType) {
            case "firefox":
                browser.set(playwright.get().firefox().launch(launchOptions));
                break;
            case "webkit":
                browser.set(playwright.get().webkit().launch(launchOptions));
                break;
            case "chromium":
            default:
                browser.set(playwright.get().chromium().launch(launchOptions));
                break;
        }

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions();

        if (ConfigManager.shouldRecordVideo()) {
            contextOptions.setRecordVideoDir(Paths.get("build/videos"));
        }

        context.set(browser.get().newContext(contextOptions));
        context.get().setDefaultTimeout(ConfigManager.getTimeout());
        
        page.set(context.get().newPage());
        
        logger.info("Browser initialized: {}", browserType);
    }
    
    private static void cleanup() {
        // Utility method to close a resource, log & remove from ThreadLocal
        java.util.function.BiConsumer<Runnable, String> safely = (closer, resource) -> {
            try {
                closer.run();
            } catch (Exception e) {
                logger.debug("Error closing {}: {}", resource, e.getMessage());
            }
        };

        if (page.get() != null) {
            safely.accept(() -> {
                if (!page.get().isClosed()) page.get().close();
            }, "page");
            page.remove();
        }

        if (context.get() != null) {
            safely.accept(() -> {
                context.get().close();
            }, "context");
            context.remove();
        }

        if (browser.get() != null) {
            safely.accept(() -> {
                if (browser.get().isConnected()) browser.get().close();
            }, "browser");
            browser.remove();
        }

        if (playwright.get() != null) {
            safely.accept(() -> {
                playwright.get().close();
            }, "playwright");
            playwright.remove();
        }
    }

    public static Page getPage() {
        return page.get();
    }

    public static BrowserContext getContext() {
        return context.get();
    }

    public static void quitBrowser() {
        logger.info("Closing browser resources");
        cleanup();
    }
}

