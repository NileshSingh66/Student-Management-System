package com.studentmanagement.repository.impl;

import com.studentmanagement.model.Course;
import com.studentmanagement.repository.CourseRepository;

import java.util.*;

/**
 * In-memory implementation of CourseRepository.
 */
public class InMemoryCourseRepository implements CourseRepository {
    
    // Selection: LinkedHashMap maps course code to Course for O(1) lookup speed.
    // It preserves the arrival order of courses, maintaining predictable list displays.
    private final Map<String, Course> courseMap = new LinkedHashMap<>();

    @Override
    public void save(Course course) {
        if (course != null) {
            courseMap.put(course.getCode(), course);
        }
    }

    @Override
    public void deleteByCode(String code) {
        courseMap.remove(code);
    }

    @Override
    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(courseMap.get(code));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courseMap.values());
    }
}
