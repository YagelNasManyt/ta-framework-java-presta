package com.presta.pages;

import com.microsoft.playwright.Page;
import com.presta.components.HeaderComponent;
import com.presta.components.FooterComponent;
import com.presta.utils.FrameAwarePage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BasePage {
    protected Page page;
    protected FrameAwarePage frame;
    protected static final Logger logger = LoggerFactory.getLogger(BasePage.class);
    
    // Common components available on most pages
    protected HeaderComponent header;
    protected FooterComponent footer;

    public BasePage(Page page) {
        this.page = page;
        this.frame = new FrameAwarePage(page);
        initializeComponents();
    }
    
    /**
     * Initialize common components
     * Override this method in child classes to initialize page-specific components
     */
    protected void initializeComponents() {
        // Initialize common components that appear on most pages
        // Child classes can override this to add their own components
    }
    
    /**
     * Get the header component
     */
    public HeaderComponent getHeader() {
        if (header == null) {
            header = new HeaderComponent(page);
        }
        return header;
    }
    
    /**
     * Get the footer component
     */
    public FooterComponent getFooter() {
        if (footer == null) {
            footer = new FooterComponent(page);
        }
        return footer;
    }

    // ============================================================
    // Common helper methods
    // ============================================================

    protected void navigateTo(String url) {
        logger.info("Navigating to URL: {}", url);
        page.navigate(url);
    }

    public String getTitle() {
        return page.title();
    }

    public String getCurrentUrl() {
        return page.url();
    }

    protected void waitForLoadState() {
        // wait for div with @id loadingMessage to not be visible
        page.waitForLoadState();
    }

    protected void waitForTimeout(int milliseconds) {
        page.waitForTimeout(milliseconds);
    }
}

