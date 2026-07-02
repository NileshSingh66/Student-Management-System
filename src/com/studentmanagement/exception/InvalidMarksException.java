package com.studentmanagement.exception;

/**
 * Custom runtime exception thrown when attempting to record marks
 * outside the valid bounds (0.0 to 100.0).
 */
public class InvalidMarksException extends RuntimeException {
    /**
     * Constructs an InvalidMarksException with a specific detail message.
     *
     * @param message the detail error message
     */
    public InvalidMarksException(String message) {
        super(message);
    }
}
