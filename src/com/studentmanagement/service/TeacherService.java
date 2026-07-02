package com.studentmanagement.service;

import com.studentmanagement.model.Teacher;
import java.util.List;

/**
 * Service interface encapsulating business operations for Teacher management.
 */
public interface TeacherService {
    /**
     * Creates and registers a new Teacher in the system.
     *
     * @param id         unique teacher ID
     * @param name       name of the teacher
     * @param department department department field
     */
    void addTeacher(String id, String name, String department);

    /**
     * Assigns a course to a teacher.
     *
     * @param teacherId  unique teacher ID
     * @param courseCode unique course code to assign
     */
    void assignTeacherToCourse(String teacherId, String courseCode);

    /**
     * Gets details of a teacher by ID.
     *
     * @param id unique teacher ID
     * @return the Teacher object
     */
    Teacher getTeacherDetails(String id);

    /**
     * Retrieves all registered Teachers in the system.
     *
     * @return List of Teachers
     */
    List<Teacher> listTeachers();
}
