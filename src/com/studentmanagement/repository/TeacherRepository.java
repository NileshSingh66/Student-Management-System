package com.studentmanagement.repository;

import com.studentmanagement.model.Teacher;
import java.util.List;
import java.util.Optional;

/**
 * Interface defining data access operations for Teachers.
 */
public interface TeacherRepository {
    /**
     * Saves a teacher in the repository.
     * If the teacher already exists, updates it.
     *
     * @param teacher the teacher to save
     */
    void save(Teacher teacher);

    /**
     * Deletes a teacher from the repository.
     *
     * @param id unique ID of the teacher to delete
     */
    void deleteById(String id);

    /**
     * Finds a teacher by their unique ID.
     *
     * @param id unique ID of the teacher
     * @return Optional containing the teacher if found, or empty Optional
     */
    Optional<Teacher> findById(String id);

    /**
     * Retrieves all teachers in the repository.
     *
     * @return List of all teachers
     */
    List<Teacher> findAll();
}
