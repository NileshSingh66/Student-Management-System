package com.studentmanagement.exception;

/**
 * Custom runtime exception thrown when a Teacher cannot be found in the system.
 */
public class TeacherNotFoundException extends RuntimeException {
    /**
     * Constructs a TeacherNotFoundException with a specific detail message.
     *
     * @param message the detail error message
     */
    public TeacherNotFoundException(String message) {
        super(message);
    }
}
