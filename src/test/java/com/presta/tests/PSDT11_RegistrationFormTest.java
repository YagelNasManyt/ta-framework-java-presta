package com.presta.tests;

import com.presta.base.BaseTest;
import com.presta.pages.HomePage;
import com.presta.pages.SignInPage;
import com.presta.pages.RegistrationPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Test implementation for PSDT-11: Open Registration form from Sign in
 * 
 * TMS Reference: PSDT-11
 * Test Management System: Qase
 * 
 * User Flow:
 * 1. Navigate to Home page
 * 2. Click 'Sign in' link in header
 * 3. Verify Sign In page opens and renders correctly
 * 4. Click 'No account? Create one here' link
 * 5. Verify Registration form displays with all required fields
 * 
 * Expected Elements on Registration Page:
 * - Social title radio buttons (Mr./Mrs.)
 * - First name input
 * - Last name input  
 * - Email input
 * - Password input with show/hide toggle
 * - Birthdate input (optional)
 * - Checkboxes (offers, terms, newsletter, privacy)
 * - Save button
 */
@Epic("Authentication")
@Feature("User Registration")
@Story("Registration Form Navigation")
@Link(name = "PSDT-11", url = "https://app.qase.io/case/PSDT-11")
public class PSDT11_RegistrationFormTest extends BaseTest {

    @Test
    @DisplayName("PSDT-11: Open Registration form from Sign in")
    @Description("Verify that user can navigate from Home → Sign In → Registration form")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("auth")
    @Tag("registration")
    @Tag("smoke")
    @Tag("PSDT-11")
    public void testOpenRegistrationFormFromSignIn() {
        String baseUrl = com.presta.config.ConfigManager.getBaseUrl();
        
        // Step 1: Navigate to Home page
        HomePage homePage = new HomePage(page);
        homePage.navigateToHome(baseUrl);
        
        // Verify home page loaded using Playwright assertions
        assertThat(homePage.header().logo()).isVisible();
        
        // Step 2: Click 'Sign in' in header
        SignInPage signInPage = homePage.header().clickSignInLink();
        
        // Step 3: Verify 'Sign in' page opens and is rendered without errors
        
        // Verify page heading
        assertThat(signInPage.heading())
            .hasText("Log in to your account");
        
        // Verify all key elements are visible
        assertThat(signInPage.emailInput()).isVisible();
        assertThat(signInPage.passwordInput()).isVisible();
        assertThat(signInPage.signInButton()).isVisible();
        assertThat(signInPage.createAccountLink()).isVisible();
        
        // Step 4: Click 'No account? Create one here'
        RegistrationPage registrationPage = signInPage.clickCreateAccountLink();
        
        // Step 5: Verify Registration form displays with all required fields
        
        // Verify page heading
        assertThat(registrationPage.heading())
            .hasText("Create an account");
        
        // Verify all required fields are visible
        assertThat(registrationPage.genderMr()).isVisible();
        assertThat(registrationPage.genderMrs()).isVisible();
        assertThat(registrationPage.firstNameInput()).isVisible();
        assertThat(registrationPage.lastNameInput()).isVisible();
        assertThat(registrationPage.emailInput()).isVisible();
        assertThat(registrationPage.passwordInput()).isVisible();
        assertThat(registrationPage.saveButton()).isVisible();
        
        // Verify additional form elements
        assertThat(registrationPage.showPasswordButton()).isVisible();
        assertThat(registrationPage.birthdateInput()).isVisible();
        
        // Verify checkboxes are present (at least one should be visible)
        // Note: Some checkboxes may not be visible depending on the page state
        assertThat(registrationPage.termsCheckbox()).isVisible();
        
    }

  
}
