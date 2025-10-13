package com.presta.components;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

/**
 * Footer component - represents the application footer
 * This component appears on multiple pages
 */
public class FooterComponent extends BaseComponent {
    
    // Root selector for the footer component
    private static final String FOOTER_ROOT = "footer.main-footer";
    
    // Component locators
    private static final String COPYRIGHT_TEXT = ".copyright";
    private static final String PRIVACY_POLICY_LINK = "a[href='/privacy']";
    private static final String TERMS_LINK = "a[href='/terms']";
    private static final String CONTACT_LINK = "a[href='/contact']";
    private static final String SOCIAL_LINKS = ".social-links";
    private static final String FACEBOOK_LINK = "a[aria-label='Facebook']";
    private static final String TWITTER_LINK = "a[aria-label='Twitter']";
    private static final String LINKEDIN_LINK = "a[aria-label='LinkedIn']";
    private static final String NEWSLETTER_INPUT = "input[type='email']";
    private static final String SUBSCRIBE_BUTTON = "button:has-text('Subscribe')";

    public FooterComponent(Page page) {
        super(page, FOOTER_ROOT);
    }

    @Step("Click Privacy Policy link")
    public void clickPrivacyPolicy() {
        click(PRIVACY_POLICY_LINK);
    }

    @Step("Click Terms and Conditions link")
    public void clickTermsAndConditions() {
        click(TERMS_LINK);
    }

    @Step("Click Contact link")
    public void clickContact() {
        click(CONTACT_LINK);
    }

    @Step("Click Facebook link")
    public void clickFacebookLink() {
        click(FACEBOOK_LINK);
    }

    @Step("Click Twitter link")
    public void clickTwitterLink() {
        click(TWITTER_LINK);
    }

    @Step("Click LinkedIn link")
    public void clickLinkedInLink() {
        click(LINKEDIN_LINK);
    }

    @Step("Subscribe to newsletter with email: {email}")
    public void subscribeToNewsletter(String email) {
        fill(NEWSLETTER_INPUT, email);
        click(SUBSCRIBE_BUTTON);
    }

    @Step("Get copyright text")
    public String getCopyrightText() {
        return getText(COPYRIGHT_TEXT);
    }

    @Step("Verify footer is visible")
    public boolean isFooterVisible() {
        return isComponentVisible();
    }

    @Step("Verify social links are visible")
    public boolean areSocialLinksVisible() {
        return isVisible(SOCIAL_LINKS);
    }
}

