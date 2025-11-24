package com.presta.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.presta.pages.SignInPage;
import io.qameta.allure.Step;

/**
 * Header component - represents the application header/navigation bar
 * This component appears on multiple pages and contains:
 * - Logo
 * - Search functionality
 * - Sign In/Sign Out links
 * - User account information
 */
public class HeaderComponent extends BaseComponent {
    
    // ============================================================
    // Selector Constants
    // ============================================================
    private static final String SIGN_IN_LINK_TEXT = " Sign in";
    private static final String SIGN_OUT_LINK_TEXT = " Sign out";
    private static final String LOGO_SELECTOR = "img[alt='PrestaShop']";
    private static final String SEARCH_PLACEHOLDER = "Search our catalog";
    
    public HeaderComponent(Page page) {
        super(page);
    }

    // ============================================================
    // Locator Methods - Expose elements for interaction/assertion
    // ============================================================
    
    /**
     * Sign in link in the header
     */
    public Locator signInLink() {
        return frame.getByRole(AriaRole.LINK, SIGN_IN_LINK_TEXT).first();
    }
    
    /**
     * Logo image
     */
    public Locator logo() {
        return frame.locator(LOGO_SELECTOR);
    }
    
    /**
     * Search input field
     */
    public Locator searchInput() {
        return frame.getByPlaceholder(SEARCH_PLACEHOLDER);
    }
    
    /**
     * Sign out link in the header (visible when user is logged in)
     * Note: May have multiple instances (mobile/desktop), use .first()
     */
    public Locator signOutLink() {
        return frame.getByRole(AriaRole.LINK, SIGN_OUT_LINK_TEXT).first();
    }
    
    /**
     * User name link/text in the header (visible when user is logged in)
     * Shows the logged-in user's first and last name
     */
    public Locator userNameLink(String firstName, String lastName) {
        return frame.locator(
            String.format("a:has-text('%s %s'), span:has-text('%s %s')", 
                firstName, lastName, firstName, lastName)
        ).first();
    }
    
    // ============================================================
    // Action Methods - Complex workflows
    // ============================================================
    
    @Step("Click Sign In link in header")
    public SignInPage clickSignInLink() {
        logger.info("Clicking Sign In link in header");
        signInLink().click();
        logger.info("✓ Navigated to Sign In page");
        return new SignInPage(page);
    }

    @Step("Search for product: {query}")
    public HeaderComponent searchProduct(String query) {
        logger.info("Searching for product: {}", query);
        searchInput().fill(query);
        searchInput().press("Enter");
        logger.info("✓ Search submitted for: {}", query);
        return this;
    }

    @Step("Click logo")
    public HeaderComponent clickLogo() {
        logger.info("Clicking logo to navigate to home page");
        logo().click();
        logger.info("✓ Logo clicked");
        return this;
    }
    
    // ============================================================
    // Verification Methods - Check page state
    // ============================================================
    
    /**
     * Verify user is logged in by checking for sign out link
     * @return true if sign out link is visible
     */
    @Step("Verify user is logged in")
    public boolean isUserLoggedIn() {
        logger.info("Verifying user is logged in");
        boolean isLoggedIn = signOutLink().isVisible();
        if (isLoggedIn) {
            logger.info("✓ User is logged in - Sign out button is visible");
        } else {
            logger.info("User is not logged in - Sign out button is not visible");
        }
        return isLoggedIn;
    }
    
    /**
     * Verify user name is displayed in header
     * @param firstName User's first name
     * @param lastName User's last name
     * @return true if user name is visible
     */
    @Step("Verify user name '{firstName} {lastName}' is displayed in header")
    public boolean isUserNameDisplayed(String firstName, String lastName) {
        logger.info("Verifying user name is displayed: {} {}", firstName, lastName);
        boolean isDisplayed = userNameLink(firstName, lastName).isVisible();
        if (isDisplayed) {
            logger.info("✓ User name '{} {}' is visible in header", firstName, lastName);
        } else {
            logger.info("User name '{} {}' is not visible in header", firstName, lastName);
        }
        return isDisplayed;
    }
    
    /**
     * Category link in the top navigation
     * @param categoryName Name of the category (e.g., "Art", "Clothes", "Accessories")
     */
    public Locator categoryLink(String categoryName) {
        return frame.getByRole(AriaRole.LINK, categoryName);
    }
    
    /**
     * Click on a category link in the top navigation
     * @param categoryName Name of the category to navigate to
     * @return CategoryPage instance
     */
    @Step("Click '{categoryName}' category link in header")
    public com.presta.pages.CategoryPage clickCategoryLink(String categoryName) {
        logger.info("Clicking category link: {}", categoryName);
        categoryLink(categoryName).click();
        logger.info("✓ Navigated to {} category page", categoryName);
        return new com.presta.pages.CategoryPage(page);
    }
}

