package com.studentmanagement.validation;

import java.util.regex.Pattern;

/**
 * Utility helper class for input format checks.
 */
public final class InputValidator {

    // Regex checking standard RFC 5322 email patterns
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"
    );

    // Regex check for 10 to 12 digit phone numbers with optional + country code prefix
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^\\+?\\d{10,12}$"
    );

    private InputValidator() {
        // Prevent instantiation
    }

    /**
     * Validates that the name is not null and contains non-whitespace text.
     */
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    /**
     * Validates that age falls in a realistic school range (5 to 100).
     */
    public static boolean isValidAge(int age) {
        return age >= 5 && age <= 100;
    }

    /**
     * Checks email format against common patterns.
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validates phone format (10-12 numbers).
     */
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * Validates that marks range between 0.0 and 100.0 inclusive.
     */
    public static boolean isValidMarks(double score) {
        return score >= 0.0 && score <= 100.0;
    }
}
