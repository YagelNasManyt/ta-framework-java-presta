package com.presta.utils;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Wrapper class that provides convenient frame-aware operations for PrestaShop demo.
 * All operations are automatically scoped to iframe[name='framelive'].
 * 
 * This class provides semantic locator methods and common operations
 * to simplify page object code.
 */
public class FrameAwarePage {
    private static final Logger logger = LoggerFactory.getLogger(FrameAwarePage.class);
    private static final String DEMO_IFRAME = "iframe[name='framelive']";
    
    private final Page page;
    private FrameLocator frameLocator;
    
    public FrameAwarePage(Page page) {
        this.page = page;
    }
    
    /**
     * Get or initialize frame locator
     */
    private FrameLocator getFrame() {
        if (frameLocator == null) {
            frameLocator = page.frameLocator(DEMO_IFRAME);
        }
        return frameLocator;
    }
    
    /**
     * Reset frame locator cache (useful after navigation)
     */
    public void resetFrame() {
        frameLocator = null;
    }
    
    // ============================================================
    // Semantic Locator Methods
    // ============================================================
    
    /**
     * Get element by role and accessible name
     */
    public Locator getByRole(AriaRole role, String name) {
        return getFrame().getByRole(role, new FrameLocator.GetByRoleOptions().setName(name));
    }
    
    /**
     * Get element by role (without name)
     */
    public Locator getByRole(AriaRole role) {
        return getFrame().getByRole(role);
    }
    
    /**
     * Get element by label text
     */
    public Locator getByLabel(String text) {
        return getFrame().getByLabel(text);
    }
    
    /**
     * Get element by text content
     */
    public Locator getByText(String text) {
        return getFrame().getByText(text);
    }
    
    /**
     * Get element by placeholder
     */
    public Locator getByPlaceholder(String text) {
        return getFrame().getByPlaceholder(text);
    }
    
    /**
     * Get element by test ID
     */
    public Locator getByTestId(String testId) {
        return getFrame().getByTestId(testId);
    }
    
    /**
     * Get element by CSS selector (fallback for when semantic locators aren't available)
     */
    public Locator locator(String selector) {
        return getFrame().locator(selector);
    }
    
    // ============================================================
    // Direct access methods for flexibility
    // ============================================================
    
    /**
     * Get the underlying frame locator for advanced operations
     */
    public FrameLocator frame() {
        return getFrame();
    }
    
    /**
     * Get the underlying Page object for operations outside the frame
     */
    public Page page() {
        return page;
    }
}

