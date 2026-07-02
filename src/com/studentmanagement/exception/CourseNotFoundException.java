package com.studentmanagement.exception;

/**
 * Custom runtime exception thrown when a Course cannot be found in the system.
 */
public class CourseNotFoundException extends RuntimeException {
    /**
     * Constructs a CourseNotFoundException with a specific detail message.
     *
     * @param message the detail error message
     */
    public CourseNotFoundException(String message) {
        super(message);
    }
}
