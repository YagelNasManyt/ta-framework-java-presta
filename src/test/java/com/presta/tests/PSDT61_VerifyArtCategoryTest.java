package com.presta.tests;

import com.presta.base.BaseTest;
import com.presta.pages.HomePage;
import com.presta.pages.CategoryPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test implementation for PSDT-61: Verify Art category
 * 
 * TMS Reference: PSDT-61
 * Test Management System: Qase
 * 
 * Test Description:
 * Verify the Art section opens and displays filters and artwork products.
 * 
 * Preconditions:
 * - User is on the home page of the PrestaShop demo store.
 * 
 * Test Steps:
 * 1. Click 'Art' link in the top navigation
 * 2. Review side filters
 * 3. Confirm product grid displays framed posters
 * 
 * Expected Results:
 * - Art category page opens with description of framed posters and vector images
 * - Side menu displays sections for brands, suppliers, composition and availability
 * - A grid of framed poster products is displayed with images, names and prices
 */
@Epic("E-commerce")
@Feature("Category Navigation")
@Story("Art Category Verification")
@Link(name = "PSDT-61", url = "https://app.qase.io/case/PSDT-61")
public class PSDT61_VerifyArtCategoryTest extends BaseTest {

    @Test
    @DisplayName("PSDT-61: Verify Art category")
    @Description("Verify the Art section opens and displays filters and artwork products")
    @Severity(SeverityLevel.NORMAL)
    @Tag("smoke")
    @Tag("categories")
    @Tag("PSDT-61")
    public void testVerifyArtCategory() {
        String baseUrl = com.presta.config.ConfigManager.getBaseUrl();
        
        // Navigate to home page and wait for it to load
        HomePage homePage = new HomePage(page);
        homePage.navigateToHome(baseUrl);
        
        // Step 1: Click 'Art' link in the top navigation
        CategoryPage categoryPage = homePage.header().clickCategoryLink("Art");
        
        // Verify Art category page opens with description
        categoryPage.verifyCategoryPageDisplayed();
        
        // Verify category heading is "Art"
        assertThat(categoryPage.categoryHeading())
            .hasText("Art");
        
        // Verify category description contains expected text about framed posters and vector images
        categoryPage.verifyCategoryDescription("Framed poster and vector images");
        assertThat(categoryPage.categoryDescription())
            .isVisible();
        
        // Step 2: Review side filters
        categoryPage.verifySideFiltersDisplayed();
        
        // Verify filter sections: brands, suppliers, composition, availability
        categoryPage.verifyFilterSections();
        
        // Verify Brands section is displayed
        assertThat(categoryPage.brandsSection())
            .isVisible();
        
        // Verify Suppliers section is displayed
        assertThat(categoryPage.suppliersSection())
            .isVisible();
        
        // Verify Composition filter is displayed
        assertThat(categoryPage.compositionFilter())
            .isVisible();
        
        // Verify Availability filter is displayed
        assertThat(categoryPage.availabilityFilter())
            .isVisible();
        
        // Step 3: Confirm product grid displays framed posters
        categoryPage.verifyProductGridDisplayed();
        
        // Verify products have images, names, and prices
        categoryPage.verifyProductsHaveDetails();
        
        // Verify at least one product is displayed
        assertThat(categoryPage.productGrid().first())
            .isVisible();
        
        // Verify product grid contains products (at least 1)
        int productCount = categoryPage.productGrid().count();
        assertTrue(productCount > 0, 
            "Product grid should contain at least one product. Actual count: " + productCount);
        
        logger.info("✓ Test completed successfully - Art category verified with filters and products");
    }
}

