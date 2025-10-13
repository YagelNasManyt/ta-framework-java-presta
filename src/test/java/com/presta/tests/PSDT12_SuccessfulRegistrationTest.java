package com.presta.tests;

import com.presta.base.BaseTest;
import com.presta.pages.HomePage;
import com.presta.pages.SignInPage;
import com.presta.pages.RegistrationPage;
import com.presta.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.regex.Pattern;

/**
 * Test implementation for PSDT-12: Successful registration with minimal required fields
 * 
 * TMS Reference: PSDT-12
 * Test Management System: Qase
 * Updated: 2025-10-11
 * 
 * Preconditions: Registration form open on PrestaShop demo; user not authenticated
 * 
 * Test Steps:
 * 1. Select Social title 'Mr.'
 * 2. Enter valid First name and Last name (John Smith)
 * 3. Enter a unique valid Email
 * 4. Enter a strong password between 8 and 72 characters
 * 5. Tick 'I agree to the terms and conditions'
 * 6. Tick 'I agree to the data privacy'
 * 7. Click SAVE
 * 
 * Expected Result:
 * - Account is created
 * - User is redirected to HOME page
 * - Header shows sign out button
 * - Header shows logged in user first name and last name
 */
@Epic("Authentication")
@Feature("User Registration")
@Story("Successful Registration Flow")
@Link(name = "PSDT-12", url = "https://app.qase.io/case/PSDT-12")
public class PSDT12_SuccessfulRegistrationTest extends BaseTest {

    @Test
    @DisplayName("PSDT-12: Successful registration with minimal required fields")
    @Description("Verify that user can successfully register with only minimal required fields")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("auth")
    @Tag("registration")
    @Tag("smoke")
    @Tag("PSDT-12")
    public void testSuccessfulRegistrationWithMinimalFields() {
        String baseUrl = com.presta.config.ConfigManager.getBaseUrl();
        
        // Generate unique test data
        String firstName = "John";
        String lastName = "Smith";
        String email = TestDataGenerator.generateUniqueEmail();
        String password = TestDataGenerator.generateTestPassword();
        
        // Navigate to Home page
        HomePage homePage = new HomePage(page);
        homePage.navigateToHome(baseUrl);
        assertThat(homePage.header().logo()).isVisible();
        
        // Navigate to Sign In page
        SignInPage signInPage = homePage.header().clickSignInLink();
        assertThat(signInPage.heading()).hasText("Log in to your account");
        
        // Navigate to Registration page
        RegistrationPage registrationPage = signInPage.clickCreateAccountLink();
        assertThat(registrationPage.heading()).hasText("Create an account");
        assertThat(registrationPage.genderMr()).isVisible();
        assertThat(registrationPage.firstNameInput()).isVisible();
        
        // Fill registration form
        registrationPage.selectSocialTitle("Mr");
        assertThat(registrationPage.genderMr()).isChecked();
        
        registrationPage.enterFirstName(firstName);
        registrationPage.enterLastName(lastName);
        assertThat(registrationPage.firstNameInput()).hasValue(firstName);
        assertThat(registrationPage.lastNameInput()).hasValue(lastName);
        
        registrationPage.enterEmail(email);
        assertThat(registrationPage.emailInput()).hasValue(email);
        
        registrationPage.enterPassword(password);
        assertThat(registrationPage.passwordInput()).not().isEmpty();
        
        registrationPage.acceptTerms();
        assertThat(registrationPage.termsCheckbox()).isChecked();
        
        registrationPage.acceptPrivacy();
        assertThat(registrationPage.privacyCheckbox()).isChecked();
        
        // Submit registration
        registrationPage.clickSave();
        
        // Wait for navigation to complete
        page.waitForLoadState();
        page.waitForTimeout(3000);
        
        // Verify successful registration and redirect to home page
        assertThat(page).hasURL(Pattern.compile(".*demo\\.prestashop\\.com.*"));
        
        // Verify user is logged in
        HomePage homePageAfterLogin = new HomePage(page);
        assertThat(homePageAfterLogin.header().signOutLink()).isVisible();
        assertThat(homePageAfterLogin.header().userNameLink(firstName, lastName)).isVisible();
    }
}

