package com.studentmanagement.service.impl;

import com.studentmanagement.exception.CourseNotFoundException;
import com.studentmanagement.exception.InvalidInputException;
import com.studentmanagement.model.Course;
import com.studentmanagement.repository.CourseRepository;
import com.studentmanagement.service.CourseService;

import java.util.List;

/**
 * Service implementation for Course business operations.
 */
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    /**
     * Constructs a CourseServiceImpl with the required repository.
     *
     * @param courseRepository the repository to manage courses
     */
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public void addCourse(String code, String name, int credits) {
        if (code == null || code.isBlank()) {
            throw new InvalidInputException("Course code cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Course name cannot be blank.");
        }
        if (credits <= 0) {
            throw new InvalidInputException("Credits must be greater than zero.");
        }
        if (courseRepository.findByCode(code).isPresent()) {
            throw new InvalidInputException("Course with code " + code + " already exists.");
        }

        Course course = new Course(code, name, credits);
        courseRepository.save(course);
    }

    @Override
    public void removeCourse(String code) {
        if (code == null || code.isBlank()) {
            throw new InvalidInputException("Course code cannot be blank.");
        }
        courseRepository.findByCode(code)
                .orElseThrow(() -> new CourseNotFoundException("Course with code " + code + " not found."));
        courseRepository.deleteByCode(code);
    }

    @Override
    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseByCode(String code) {
        if (code == null || code.isBlank()) {
            throw new InvalidInputException("Course code cannot be blank.");
        }
        return courseRepository.findByCode(code)
                .orElseThrow(() -> new CourseNotFoundException("Course with code " + code + " not found."));
    }
}
