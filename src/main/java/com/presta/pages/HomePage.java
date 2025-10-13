package com.presta.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.presta.components.HeaderComponent;
import io.qameta.allure.Step;

/**
 * Home Page object for PrestaShop Demo
 * 
 * PrestaShop demo loading flow:
 * 1. Page loads with a loading indicator
 * 2. Loading indicator disappears
 * 3. Shop content loads inside iframe[name='framelive']
 * 
 * Follows Playwright's official pattern: expose locators as methods
 */
public class HomePage extends BasePage {
    
    private final HeaderComponent headerComponent;
    
    public HomePage(Page page) {
        super(page);
        this.headerComponent = new HeaderComponent(page);
    }

    // ============================================================
    // Component Access
    // ============================================================
    
    /**
     * Access the header component
     * @return HeaderComponent instance for header interactions
     */
    public HeaderComponent header() {
        return headerComponent;
    }
    
    // ============================================================
    // Locator Methods - Expose elements for interaction/assertion
    // ============================================================
    
    /**
     * Loading indicator (outside iframe)
     * Page-specific element that appears during initial page load
     */
    public Locator loadingIndicator() {
        return page.locator("#loadingMessage");
    }
    
    // ============================================================
    // Action Methods - Complex workflows
    // ============================================================
    
    @Step("Navigate to home page: {baseUrl}")
    public HomePage navigateToHome(String baseUrl) {
        logger.info("Navigating to home page: {}", baseUrl);
        navigateTo(baseUrl);
        waitForLoadState();
        
        // Wait for loading indicator to disappear (increased timeout for slow demo site)
        try {
            loadingIndicator().waitFor(new Locator.WaitForOptions()
                .setState(com.microsoft.playwright.options.WaitForSelectorState.HIDDEN)
                .setTimeout(30000));
            logger.info("✓ Loading indicator disappeared");
        } catch (Exception e) {
            // If loading indicator doesn't hide, still try to continue
            // Sometimes the demo site has loading issues
            logger.warn("Loading indicator did not disappear as expected, continuing anyway");
        }
        
        // Give iframe time to load and settle
        page.waitForTimeout(2000);
        logger.info("✓ Home page loaded successfully");
        return this;
    }
}
