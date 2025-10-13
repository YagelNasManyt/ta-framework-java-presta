package com.presta.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

/**
 * Registration Page object for PrestaShop Demo
 * All elements are inside iframe[name='framelive']
 * 
 * Follows Playwright's official pattern: expose locators as methods
 */
public class RegistrationPage extends BasePage {
    
    public RegistrationPage(Page page) {
        super(page);
    }
    
    // ============================================================
    // Locator Methods - Expose elements for interaction/assertion
    // ============================================================
    
    /**
     * Page heading
     */
    public Locator heading() {
        return frame.getByRole(AriaRole.HEADING, "Create an account");
    }
    
    /**
     * Mr. radio button
     */
    public Locator genderMr() {
        return frame.getByRole(AriaRole.RADIO, "Mr.");
    }
    
    /**
     * Mrs. radio button
     */
    public Locator genderMrs() {
        return frame.getByRole(AriaRole.RADIO, "Mrs.");
    }
    
    /**
     * First name input
     */
    public Locator firstNameInput() {
        return frame.getByRole(AriaRole.TEXTBOX, "First name");
    }
    
    /**
     * Last name input
     */
    public Locator lastNameInput() {
        return frame.getByRole(AriaRole.TEXTBOX, "Last name");
    }
    
    /**
     * Email input
     */
    public Locator emailInput() {
        return frame.getByRole(AriaRole.TEXTBOX, "Email");
    }
    
    /**
     * Password input
     */
    public Locator passwordInput() {
        return frame.getByLabel("Password");
    }
    
    /**
     * Birthdate input
     */
    public Locator birthdateInput() {
        return frame.getByRole(AriaRole.TEXTBOX, "Birthdate");
    }
    
    /**
     * Receive offers checkbox
     */
    public Locator receiveOffersCheckbox() {
        return frame.getByRole(AriaRole.CHECKBOX, "Receive offers from our partners");
    }
    
    /**
     * Terms and conditions checkbox
     */
    public Locator termsCheckbox() {
        return frame.getByRole(AriaRole.CHECKBOX, "I agree to the terms and conditions and the privacy policy");
    }
    
    /**
     * Newsletter checkbox
     */
    public Locator newsletterCheckbox() {
        return frame.getByText("Sign up for our newsletter");
    }
    
    /**
     * Customer privacy checkbox
     */
    public Locator privacyCheckbox() {
        return frame.getByText("Customer data privacy");
    }
    
    /**
     * Save button
     */
    public Locator saveButton() {
        return frame.getByRole(AriaRole.BUTTON, "Save");
    }
    
    /**
     * Show password button
     */
    public Locator showPasswordButton() {
        return frame.getByRole(AriaRole.BUTTON, "Show");
    }
    
    /**
     * Log in instead link
     */
    public Locator loginInsteadLink() {
        return frame.getByRole(AriaRole.LINK, "Log in instead!");
    }
    
    // ============================================================
    // Action Methods - Complex workflows
    // ============================================================

    @Step("Navigate to Registration page")
    public RegistrationPage navigateToRegistration(String baseUrl) {
        navigateTo(baseUrl + "/en/registration");
        waitForLoadState();
        return this;
    }

    @Step("Select social title: {title}")
    public RegistrationPage selectSocialTitle(String title) {
        logger.info("Selecting social title: {}", title);
        if (title.equalsIgnoreCase("Mr") || title.equals("1")) {
            genderMr().click();
        } else if (title.equalsIgnoreCase("Mrs") || title.equals("2")) {
            genderMrs().click();
        }
        logger.info("✓ Social title '{}' selected", title);
        return this;
    }

    @Step("Enter first name: {firstName}")
    public RegistrationPage enterFirstName(String firstName) {
        logger.info("Entering first name: {}", firstName);
        firstNameInput().fill(firstName);
        logger.info("✓ First name entered");
        return this;
    }

    @Step("Enter last name: {lastName}")
    public RegistrationPage enterLastName(String lastName) {
        logger.info("Entering last name: {}", lastName);
        lastNameInput().fill(lastName);
        logger.info("✓ Last name entered");
        return this;
    }

    @Step("Enter email: {email}")
    public RegistrationPage enterEmail(String email) {
        logger.info("Entering email: {}", email);
        emailInput().fill(email);
        logger.info("✓ Email entered");
        return this;
    }

    @Step("Enter password")
    public RegistrationPage enterPassword(String password) {
        logger.info("Entering password (length: {})", password.length());
        passwordInput().fill(password);
        logger.info("✓ Password entered");
        return this;
    }

    @Step("Enter birthdate: {birthdate}")
    public RegistrationPage enterBirthdate(String birthdate) {
        if (birthdateInput().isVisible()) {
            birthdateInput().fill(birthdate);
        }
        return this;
    }

    @Step("Accept receive offers from partners")
    public RegistrationPage acceptReceiveOffers() {
        if (receiveOffersCheckbox().isVisible()) {
            receiveOffersCheckbox().click();
        }
        return this;
    }

    @Step("Accept terms and conditions")
    public RegistrationPage acceptTerms() {
        logger.info("Accepting terms and conditions");
        if (termsCheckbox().isVisible()) {
            termsCheckbox().click();
            logger.info("✓ Terms and conditions accepted");
        }
        return this;
    }

    @Step("Subscribe to newsletter")
    public RegistrationPage subscribeToNewsletter() {
        logger.info("Subscribing to newsletter");
        if (newsletterCheckbox().isVisible()) {
            newsletterCheckbox().click();
            logger.info("✓ Newsletter subscription accepted");
        }
        return this;
    }

    @Step("Accept customer data privacy")
    public RegistrationPage acceptPrivacy() {
        logger.info("Accepting customer data privacy");
        if (privacyCheckbox().isVisible()) {
            privacyCheckbox().click();
            logger.info("✓ Data privacy accepted");
        }
        return this;
    }

    @Step("Click Save button")
    public void clickSave() {
        logger.info("Clicking Save button to submit registration");
        saveButton().click();
        logger.info("✓ Save button clicked");
    }

    @Step("Click 'Log in instead!' link")
    public SignInPage clickLoginInstead() {
        loginInsteadLink().click();
        return new SignInPage(page);
    }

    @Step("Complete registration for {firstName} {lastName}")
    public void completeRegistration(String title, String firstName, String lastName, 
                                     String email, String password) {
        selectSocialTitle(title);
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
        acceptPrivacy();
        acceptTerms();
        clickSave();
    }
}
