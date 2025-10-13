package com.presta.tests;

import com.presta.base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample test class demonstrating framework capabilities
 * This is a placeholder test - update with actual test scenarios
 */
@Epic("Sample Tests")
@Feature("Framework Demo")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SampleTest extends BaseTest {

    @Test
    @Order(1)
    @DisplayName("Verify Page Title")
    @Description("Simple test to verify page title")
    @Severity(SeverityLevel.MINOR)
    @Tag("smoke")
    public void testPageTitle() {
        // Navigate to base URL
        navigateToBaseUrl();
        
        // Get and verify page title
        String title = page.title();
        assertNotNull(title, "Page title should not be null");
        
        logger.info("Page title: {}", title);
    }

    @Test
    @Order(2)
    @DisplayName("Verify Page URL")
    @Description("Test to verify current page URL")
    @Severity(SeverityLevel.MINOR)
    @Tag("smoke")
    public void testPageUrl() {
        // Navigate to base URL
        navigateToBaseUrl();
        
        // Get and verify current URL
        String currentUrl = page.url();
        assertNotNull(currentUrl, "Current URL should not be null");
        assertTrue(currentUrl.contains(com.presta.config.ConfigManager.getBaseUrl()), 
            "Current URL should contain base URL");
        
        logger.info("Current URL: {}", currentUrl);
    }

    @Test
    @Order(3)
    @DisplayName("Navigate to Different Page")
    @Description("Test navigation functionality")
    @Severity(SeverityLevel.NORMAL)
    @Tag("navigation")
    public void testNavigation() {
        // Navigate to base URL
        navigateToBaseUrl();
        
        // Verify navigation was successful
        assertNotNull(page);
        assertTrue(page.url().length() > 0, "URL should not be empty");
        
        logger.info("Navigation test completed");
    }

    @Test
    @DisplayName("Disabled Test Example")
    @Description("Example of a disabled test")
    @Disabled("This test is disabled for demonstration purposes")
    public void testDisabled() {
        fail("This test should not run");
    }
}

