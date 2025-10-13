package com.presta.utils;

import net.datafaker.Faker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Utility class for generating test data using Faker
 * 
 * This class provides methods to generate realistic test data
 * for user registration, forms, and other testing scenarios.
 */
public class TestDataGenerator {
    private static final Faker faker = new Faker(Locale.US);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    /**
     * Generate a unique email address
     * Format: firstname.lastname.timestamp@example.com
     */
    public static String generateUniqueEmail() {
        String firstName = faker.name().firstName().toLowerCase().replace(" ", "");
        String lastName = faker.name().lastName().toLowerCase().replace(" ", "");
        long timestamp = System.currentTimeMillis();
        return String.format("%s.%s.%d@example.com", firstName, lastName, timestamp);
    }

    /**
     * Generate a random email address (may not be unique)
     */
    public static String generateEmail() {
        return faker.internet().emailAddress();
    }

    /**
     * Generate a random first name
     */
    public static String generateFirstName() {
        return faker.name().firstName();
    }

    /**
     * Generate a random last name
     */
    public static String generateLastName() {
        return faker.name().lastName();
    }

    /**
     * Generate a strong password that meets common requirements
     * - At least 8 characters
     * - Contains uppercase, lowercase, number, and special character
     */
    public static String generateStrongPassword() {
        // Format: Capital + lowercase(5) + digit(2) + special
        return faker.internet().password(8, 15, true, true, true);
    }

    /**
     * Generate a specific strong password for testing
     * This ensures consistent password complexity
     */
    public static String generateTestPassword() {
        return "Abcdef!2345";
    }

    /**
     * Generate a random birthdate for an adult (18-80 years old)
     * Returns in MM/dd/yyyy format
     */
    public static String generateAdultBirthdate() {
        LocalDate birthdate = LocalDate.now()
            .minusYears(faker.number().numberBetween(18, 80))
            .minusDays(faker.number().numberBetween(1, 365));
        return birthdate.format(DATE_FORMATTER);
    }

    /**
     * Generate a random phone number
     */
    public static String generatePhoneNumber() {
        return faker.phoneNumber().phoneNumber();
    }

    /**
     * Generate a random address
     */
    public static String generateAddress() {
        return faker.address().fullAddress();
    }

    /**
     * Generate a random city
     */
    public static String generateCity() {
        return faker.address().city();
    }

    /**
     * Generate a random ZIP code
     */
    public static String generateZipCode() {
        return faker.address().zipCode();
    }

    /**
     * Generate a random company name
     */
    public static String generateCompanyName() {
        return faker.company().name();
    }

    /**
     * Get the Faker instance for custom data generation
     */
    public static Faker getFaker() {
        return faker;
    }

    // Private constructor to prevent instantiation
    private TestDataGenerator() {
        throw new UnsupportedOperationException("Utility class should not be instantiated");
    }
}

