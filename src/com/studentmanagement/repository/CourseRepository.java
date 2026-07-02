package com.studentmanagement.repository;

import com.studentmanagement.model.Course;
import java.util.List;
import java.util.Optional;

/**
 * Interface defining data access operations for Courses.
 */
public interface CourseRepository {
    /**
     * Saves a course in the repository.
     * If the course already exists, updates it.
     *
     * @param course the course to save
     */
    void save(Course course);

    /**
     * Deletes a course from the repository.
     *
     * @param code unique code of the course to delete
     */
    void deleteByCode(String code);

    /**
     * Finds a course by its unique code.
     *
     * @param code unique code of the course
     * @return Optional containing the course if found, or empty Optional
     */
    Optional<Course> findByCode(String code);

    /**
     * Retrieves all courses in the repository.
     *
     * @return List of all courses
     */
    List<Course> findAll();
}
