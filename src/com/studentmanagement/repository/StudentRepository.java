package com.studentmanagement.repository;

import com.studentmanagement.model.Student;
import java.util.List;
import java.util.Optional;

/**
 * Interface defining data access operations for Students.
 */
public interface StudentRepository {
    /**
     * Saves a student in the repository.
     * If the student already exists, updates it.
     *
     * @param student the student to save
     */
    void save(Student student);

    /**
     * Deletes a student from the repository.
     *
     * @param id unique ID of the student to delete
     */
    void deleteById(String id);

    /**
     * Finds a student by their unique ID.
     *
     * @param id unique ID of the student
     * @return Optional containing the student if found, or empty Optional
     */
    Optional<Student> findById(String id);

    /**
     * Retrieves all students in the repository.
     *
     * @return List of all students
     */
    List<Student> findAll();
}
