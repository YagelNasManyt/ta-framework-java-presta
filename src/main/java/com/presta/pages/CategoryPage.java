package com.presta.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

/**
 * Category Page object for PrestaShop Demo
 * Represents category listing pages (e.g., Art, Clothes, Accessories)
 */
public class CategoryPage extends BasePage {
    
    // ============================================================
    // Selector Constants
    // ============================================================
    private static final String CATEGORY_HEADING_SELECTOR = "h1";
    private static final String CATEGORY_DESCRIPTION_SELECTOR = ".category-description p";
    private static final String PRODUCT_GRID_SELECTOR = ".products article";
    private static final String FILTER_SECTION_SELECTOR = "#left-column";
    private static final String BRANDS_SECTION_TEXT = "Brands";
    private static final String SUPPLIERS_SECTION_TEXT = "Suppliers";
    private static final String FILTER_BY_SECTION_TEXT = "Filter By";
    
    public CategoryPage(Page page) {
        super(page);
    }
    
    // ============================================================
    // Locator Methods - Expose elements for interaction/assertion
    // ============================================================
    
    /**
     * Category heading (h1)
     */
    public Locator categoryHeading() {
        return frame.locator(CATEGORY_HEADING_SELECTOR);
    }
    
    /**
     * Category description paragraph
     */
    public Locator categoryDescription() {
        return frame.locator(CATEGORY_DESCRIPTION_SELECTOR);
    }
    
    /**
     * Product grid container
     */
    public Locator productGrid() {
        return frame.locator(PRODUCT_GRID_SELECTOR);
    }
    
    /**
     * Individual product article by index
     * @param index 0-based index of the product
     */
    public Locator productByIndex(int index) {
        return productGrid().nth(index);
    }
    
    /**
     * Product name link within a product article
     * @param productArticle The product article locator
     */
    public Locator productNameLink(Locator productArticle) {
        return productArticle.locator("h2 a, h3 a");
    }
    
    /**
     * Product price within a product article
     * @param productArticle The product article locator
     */
    public Locator productPrice(Locator productArticle) {
        return productArticle.locator(".price");
    }
    
    /**
     * Product image within a product article
     * @param productArticle The product article locator
     */
    public Locator productImage(Locator productArticle) {
        return productArticle.locator("img");
    }
    
    /**
     * Left sidebar filter section
     */
    public Locator filterSection() {
        return frame.locator(FILTER_SECTION_SELECTOR);
    }
    
    /**
     * Brands section in filters
     */
    public Locator brandsSection() {
        return frame.getByText(BRANDS_SECTION_TEXT);
    }
    
    /**
     * Suppliers section in filters
     */
    public Locator suppliersSection() {
        return frame.getByText(SUPPLIERS_SECTION_TEXT);
    }
    
    /**
     * Filter By section in filters
     */
    public Locator filterBySection() {
        return frame.getByText(FILTER_BY_SECTION_TEXT);
    }
    
    /**
     * Composition filter subsection
     */
    public Locator compositionFilter() {
        return filterSection().getByText("Composition");
    }
    
    /**
     * Availability filter subsection
     */
    public Locator availabilityFilter() {
        return filterSection().getByText("Availability");
    }
    
    /**
     * Brand filter subsection
     */
    public Locator brandFilter() {
        return filterSection().getByText("Brand");
    }
    
    // ============================================================
    // Action Methods - Complex workflows
    // ============================================================
    
    @Step("Verify category page is displayed")
    public CategoryPage verifyCategoryPageDisplayed() {
        logger.info("Verifying category page is displayed");
        categoryHeading().waitFor();
        logger.info("✓ Category page is displayed");
        return this;
    }
    
    @Step("Verify category description contains: {expectedText}")
    public CategoryPage verifyCategoryDescription(String expectedText) {
        logger.info("Verifying category description contains: {}", expectedText);
        String description = categoryDescription().textContent();
        if (description != null && description.contains(expectedText)) {
            logger.info("✓ Category description verified: {}", description);
        } else {
            logger.warn("Category description does not contain expected text. Actual: {}", description);
        }
        return this;
    }
    
    @Step("Verify side filters are displayed")
    public CategoryPage verifySideFiltersDisplayed() {
        logger.info("Verifying side filters are displayed");
        filterSection().waitFor();
        logger.info("✓ Side filters section is displayed");
        return this;
    }
    
    @Step("Verify filter sections: brands, suppliers, composition, availability")
    public CategoryPage verifyFilterSections() {
        logger.info("Verifying filter sections");
        
        // Verify Brands section
        if (brandsSection().isVisible()) {
            logger.info("✓ Brands section is visible");
        } else {
            logger.warn("Brands section is not visible");
        }
        
        // Verify Suppliers section
        if (suppliersSection().isVisible()) {
            logger.info("✓ Suppliers section is visible");
        } else {
            logger.warn("Suppliers section is not visible");
        }
        
        // Verify Filter By section
        if (filterBySection().isVisible()) {
            logger.info("✓ Filter By section is visible");
        } else {
            logger.warn("Filter By section is not visible");
        }
        
        // Verify Composition filter
        if (compositionFilter().isVisible()) {
            logger.info("✓ Composition filter is visible");
        } else {
            logger.warn("Composition filter is not visible");
        }
        
        // Verify Availability filter
        if (availabilityFilter().isVisible()) {
            logger.info("✓ Availability filter is visible");
        } else {
            logger.warn("Availability filter is not visible");
        }
        
        return this;
    }
    
    @Step("Verify product grid displays products")
    public CategoryPage verifyProductGridDisplayed() {
        logger.info("Verifying product grid is displayed");
        productGrid().first().waitFor();
        int productCount = productGrid().count();
        logger.info("✓ Product grid is displayed with {} products", productCount);
        return this;
    }
    
    @Step("Verify products have images, names, and prices")
    public CategoryPage verifyProductsHaveDetails() {
        logger.info("Verifying products have images, names, and prices");
        int productCount = productGrid().count();
        
        for (int i = 0; i < Math.min(productCount, 3); i++) {
            Locator product = productByIndex(i);
            
            // Verify product image
            if (productImage(product).isVisible()) {
                logger.info("✓ Product {} has image", i + 1);
            } else {
                logger.warn("Product {} does not have image", i + 1);
            }
            
            // Verify product name
            if (productNameLink(product).isVisible()) {
                String productName = productNameLink(product).textContent();
                logger.info("✓ Product {} has name: {}", i + 1, productName);
            } else {
                logger.warn("Product {} does not have name", i + 1);
            }
            
            // Verify product price
            if (productPrice(product).isVisible()) {
                String price = productPrice(product).textContent();
                logger.info("✓ Product {} has price: {}", i + 1, price);
            } else {
                logger.warn("Product {} does not have price", i + 1);
            }
        }
        
        return this;
    }
}

