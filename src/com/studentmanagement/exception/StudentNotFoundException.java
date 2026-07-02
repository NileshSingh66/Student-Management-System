package com.studentmanagement.exception;

/**
 * Custom runtime exception thrown when a Student cannot be found in the system.
 */
public class StudentNotFoundException extends RuntimeException {
    /**
     * Constructs a StudentNotFoundException with a specific detail message.
     *
     * @param message the detail error message
     */
    public StudentNotFoundException(String message) {
        super(message);
    }
}
