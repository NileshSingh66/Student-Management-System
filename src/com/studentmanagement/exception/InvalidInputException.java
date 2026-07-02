package com.studentmanagement.exception;

/**
 * Custom runtime exception thrown when formatting syntax validations
 * (such as age range limits, emails, or phone formats) fail.
 */
public class InvalidInputException extends RuntimeException {
    /**
     * Constructs an InvalidInputException with a specific detail message.
     *
     * @param message the detail error message
     */
    public InvalidInputException(String message) {
        super(message);
    }
}
