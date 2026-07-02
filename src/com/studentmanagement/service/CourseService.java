package com.studentmanagement.service;

import com.studentmanagement.model.Course;
import java.util.List;

/**
 * Service interface encapsulating business operations for Course management.
 */
public interface CourseService {
    /**
     * Creates and registers a new Course in the system.
     *
     * @param code    unique course code
     * @param name    descriptive name of the course
     * @param credits credit weight of the course
     */
    void addCourse(String code, String name, int credits);

    /**
     * Deletes a Course by its code.
     *
     * @param code unique course code
     */
    void removeCourse(String code);

    /**
     * Retrieves all registered Courses in the system.
     *
     * @return List of Courses
     */
    List<Course> listCourses();

    /**
     * Gets a Course by its unique code.
     *
     * @param code unique course code
     * @return the Course object
     */
    Course getCourseByCode(String code);
}
