package com.studentmanagement.exception;

/**
 * Custom runtime exception thrown when attempting to add a Student with an ID
 * that already exists in the system.
 */
public class DuplicateStudentException extends RuntimeException {
    /**
     * Constructs a DuplicateStudentException with a specific detail message.
     *
     * @param message the detail error message
     */
    public DuplicateStudentException(String message) {
        super(message);
    }
}
