package com.presta.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.presta.utils.FrameAwarePage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base class for all page components
 * Components are reusable UI elements that appear across multiple pages
 * Includes iframe support for PrestaShop demo
 */
public abstract class BaseComponent {
    protected Page page;
    protected Locator rootLocator;
    protected FrameAwarePage frame;
    protected static final Logger logger = LoggerFactory.getLogger(BaseComponent.class);

    /**
     * Constructor for components with a root locator
     * 
     * @param page Playwright page object
     * @param rootSelector CSS selector for the component's root element
     */
    public BaseComponent(Page page, String rootSelector) {
        this.page = page;
        this.rootLocator = page.locator(rootSelector);
        this.frame = new FrameAwarePage(page);
    }

    /**
     * Constructor for components without a specific root locator
     * 
     * @param page Playwright page object
     */
    public BaseComponent(Page page) {
        this.page = page;
        this.frame = new FrameAwarePage(page);
    }

    /**
     * Click on an element within the component
     */
    protected void click(String selector) {
        logger.info("Clicking on element: {}", selector);
        if (rootLocator != null) {
            rootLocator.locator(selector).click();
        } else {
            page.locator(selector).click();
        }
    }

    /**
     * Fill text into an element within the component
     */
    protected void fill(String selector, String text) {
        logger.info("Filling element: {} with text: {}", selector, text);
        if (rootLocator != null) {
            rootLocator.locator(selector).fill(text);
        } else {
            page.locator(selector).fill(text);
        }
    }

    /**
     * Get text from an element within the component
     */
    protected String getText(String selector) {
        logger.info("Getting text from element: {}", selector);
        if (rootLocator != null) {
            return rootLocator.locator(selector).textContent();
        } else {
            return page.locator(selector).textContent();
        }
    }

    /**
     * Check if an element is visible within the component
     */
    protected boolean isVisible(String selector) {
        if (rootLocator != null) {
            return rootLocator.locator(selector).isVisible();
        } else {
            return page.locator(selector).isVisible();
        }
    }

    /**
     * Wait for an element to be visible within the component
     */
    protected void waitForSelector(String selector) {
        logger.info("Waiting for element: {}", selector);
        if (rootLocator != null) {
            rootLocator.locator(selector).waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
        } else {
            page.locator(selector).waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
        }
    }

    /**
     * Check if the component is visible on the page
     */
    public boolean isComponentVisible() {
        if (rootLocator != null) {
            return rootLocator.isVisible();
        }
        return true; // If no root locator, assume component is accessible
    }

    /**
     * Wait for the component to be visible
     */
    public void waitForComponent() {
        if (rootLocator != null) {
            logger.info("Waiting for component to be visible");
            rootLocator.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
        }
    }

    /**
     * Get a locator for an element within the component
     */
    protected Locator getLocator(String selector) {
        if (rootLocator != null) {
            return rootLocator.locator(selector);
        } else {
            return page.locator(selector);
        }
    }
}

