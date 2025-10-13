package com.presta.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TestDataGenerator utility class
 */
@DisplayName("TestDataGenerator Unit Tests")
class TestDataGeneratorTest {

    @Test
    @DisplayName("Should generate unique email addresses")
    void testGenerateUniqueEmail() {
        // Generate multiple emails to verify uniqueness
        Set<String> emails = new HashSet<>();
        for (int i = 0; i < 100; i++) {
            String email = TestDataGenerator.generateUniqueEmail();
            
            // Verify format
            assertNotNull(email, "Generated email should not be null");
            assertTrue(email.contains("@example.com"), "Email should contain @example.com");
            assertTrue(email.matches("^[a-z]+\\.[a-z]+\\.\\d+@example\\.com$"), 
                "Email should match expected format: firstname.lastname.timestamp@example.com");
            
            // Add to set to verify uniqueness
            emails.add(email);
        }
        
        // Verify all generated emails are unique
        assertEquals(100, emails.size(), "All generated emails should be unique");
    }

    @Test
    @DisplayName("Should generate valid email addresses")
    void testGenerateEmail() {
        String email = TestDataGenerator.generateEmail();
        
        assertNotNull(email, "Generated email should not be null");
        assertTrue(email.contains("@"), "Email should contain @ symbol");
        assertTrue(email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"), 
            "Email should match standard email format");
    }

    @Test
    @DisplayName("Should generate non-empty first name")
    void testGenerateFirstName() {
        String firstName = TestDataGenerator.generateFirstName();
        
        assertNotNull(firstName, "First name should not be null");
        assertFalse(firstName.trim().isEmpty(), "First name should not be empty");
        assertTrue(firstName.matches("^[a-zA-Z]+$"), "First name should contain only letters");
    }

    @Test
    @DisplayName("Should generate non-empty last name")
    void testGenerateLastName() {
        String lastName = TestDataGenerator.generateLastName();
        
        assertNotNull(lastName, "Last name should not be null");
        assertFalse(lastName.trim().isEmpty(), "Last name should not be empty");
    }

    @Test
    @DisplayName("Should generate strong password with correct length")
    void testGenerateStrongPassword() {
        String password = TestDataGenerator.generateStrongPassword();
        
        assertNotNull(password, "Password should not be null");
        assertTrue(password.length() >= 8 && password.length() <= 15, 
            "Password length should be between 8 and 15 characters");
    }

    @Test
    @DisplayName("Should generate consistent test password")
    void testGenerateTestPassword() {
        String password1 = TestDataGenerator.generateTestPassword();
        String password2 = TestDataGenerator.generateTestPassword();
        
        assertEquals("Abcdef!2345", password1, "Test password should be 'Abcdef!2345'");
        assertEquals(password1, password2, "Test password should be consistent");
    }

    @Test
    @DisplayName("Should generate adult birthdate in correct format")
    void testGenerateAdultBirthdate() {
        String birthdate = TestDataGenerator.generateAdultBirthdate();
        
        assertNotNull(birthdate, "Birthdate should not be null");
        assertTrue(birthdate.matches("^\\d{2}/\\d{2}/\\d{4}$"), 
            "Birthdate should be in MM/dd/yyyy format");
        
        // Parse and verify age
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(birthdate, formatter);
        LocalDate now = LocalDate.now();
        int age = now.getYear() - date.getYear();
        
        assertTrue(age >= 18 && age <= 80, 
            "Generated birthdate should be for an adult between 18 and 80 years old");
    }

    @Test
    @DisplayName("Should generate non-empty phone number")
    void testGeneratePhoneNumber() {
        String phoneNumber = TestDataGenerator.generatePhoneNumber();
        
        assertNotNull(phoneNumber, "Phone number should not be null");
        assertFalse(phoneNumber.trim().isEmpty(), "Phone number should not be empty");
    }

    @Test
    @DisplayName("Should generate non-empty address")
    void testGenerateAddress() {
        String address = TestDataGenerator.generateAddress();
        
        assertNotNull(address, "Address should not be null");
        assertFalse(address.trim().isEmpty(), "Address should not be empty");
    }

    @Test
    @DisplayName("Should generate non-empty city")
    void testGenerateCity() {
        String city = TestDataGenerator.generateCity();
        
        assertNotNull(city, "City should not be null");
        assertFalse(city.trim().isEmpty(), "City should not be empty");
    }

    @Test
    @DisplayName("Should generate non-empty ZIP code")
    void testGenerateZipCode() {
        String zipCode = TestDataGenerator.generateZipCode();
        
        assertNotNull(zipCode, "ZIP code should not be null");
        assertFalse(zipCode.trim().isEmpty(), "ZIP code should not be empty");
    }

    @Test
    @DisplayName("Should generate non-empty company name")
    void testGenerateCompanyName() {
        String companyName = TestDataGenerator.generateCompanyName();
        
        assertNotNull(companyName, "Company name should not be null");
        assertFalse(companyName.trim().isEmpty(), "Company name should not be empty");
    }

    @Test
    @DisplayName("Should provide Faker instance")
    void testGetFaker() {
        assertNotNull(TestDataGenerator.getFaker(), 
            "getFaker() should return a non-null Faker instance");
    }

    @Test
    @DisplayName("Should not allow instantiation of utility class")
    void testPrivateConstructor() {
        assertThrows(UnsupportedOperationException.class, () -> {
            // Use reflection to access private constructor
            var constructor = TestDataGenerator.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        }, "Utility class should not be instantiable");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 20})
    @DisplayName("Should generate multiple unique emails")
    void testMultipleUniqueEmails(int count) {
        Set<String> emails = new HashSet<>();
        for (int i = 0; i < count; i++) {
            emails.add(TestDataGenerator.generateUniqueEmail());
        }
        
        assertEquals(count, emails.size(), 
            "Should generate " + count + " unique email addresses");
    }
}

