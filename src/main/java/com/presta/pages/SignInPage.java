package com.presta.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

/**
 * Sign In Page object for PrestaShop Demo
 * All elements are inside iframe[name='framelive']
 * 
 * Follows Playwright's official pattern: expose locators as methods
 */
public class SignInPage extends BasePage {
    
    public SignInPage(Page page) {
        super(page);
    }

    // ============================================================
    // Locator Methods - Expose elements for interaction/assertion
    // ============================================================
    
    /**
     * Page heading
     */
    public Locator heading() {
        return frame.getByRole(AriaRole.HEADING, "Log in to your account");
    }
    
    /**
     * Email input field
     */
    public Locator emailInput() {
        return frame.getByRole(AriaRole.TEXTBOX, "Email");
    }
    
    /**
     * Password input field
     */
    public Locator passwordInput() {
        return frame.getByLabel("Password");
    }
    
    /**
     * Sign in button
     */
    public Locator signInButton() {
        return frame.getByRole(AriaRole.BUTTON, "Sign in");
    }
    
    /**
     * Create account link
     */
    public Locator createAccountLink() {
        return frame.getByRole(AriaRole.LINK, "No account? Create one here");
    }
    
    /**
     * Forgot password link
     */
    public Locator forgotPasswordLink() {
        return frame.getByRole(AriaRole.LINK, "Forgot your password?");
    }
    
    /**
     * Show/Hide password button
     */
    public Locator showPasswordButton() {
        return frame.getByRole(AriaRole.BUTTON, "Show");
    }
    
    // ============================================================
    // Action Methods - Complex workflows
    // ============================================================
    
    @Step("Navigate to Sign In page")
    public SignInPage navigateToSignIn(String baseUrl) {
        navigateTo(baseUrl + "/en/login");
        waitForLoadState();
        return this;
    }

    @Step("Enter email: {email}")
    public SignInPage enterEmail(String email) {
        emailInput().fill(email);
        return this;
    }

    @Step("Enter password")
    public SignInPage enterPassword(String password) {
        passwordInput().fill(password);
        return this;
    }

    @Step("Click Sign In button")
    public void clickSignIn() {
        signInButton().click();
    }

    @Step("Click 'No account? Create one here' link")
    public RegistrationPage clickCreateAccountLink() {
        logger.info("Clicking 'No account? Create one here' link");
        createAccountLink().click();
        logger.info("✓ Navigated to Registration page");
        return new RegistrationPage(page);
    }

    @Step("Click 'Forgot your password?' link")
    public void clickForgotPassword() {
        logger.info("Clicking 'Forgot your password?' link");
        forgotPasswordLink().click();
        logger.info("✓ Navigated to password reset page");
    }

    @Step("Complete sign in with email: {email}")
    public void signIn(String email, String password) {
        logger.info("Signing in with email: {}", email);
        enterEmail(email);
        enterPassword(password);
        clickSignIn();
        logger.info("✓ Sign in credentials submitted");
    }
}
