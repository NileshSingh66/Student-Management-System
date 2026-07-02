package com.studentmanagement.repository.impl;

import com.studentmanagement.model.Teacher;
import com.studentmanagement.repository.TeacherRepository;

import java.util.*;

/**
 * In-memory implementation of TeacherRepository.
 */
public class InMemoryTeacherRepository implements TeacherRepository {

    // Selection: LinkedHashMap is selected to store teachers mapping ID (String) to Teacher.
    // It provides O(1) time complexity for reads and writes, while preserving insertion order.
    private final Map<String, Teacher> teacherMap = new LinkedHashMap<>();

    @Override
    public void save(Teacher teacher) {
        if (teacher != null) {
            teacherMap.put(teacher.getId(), teacher);
        }
    }

    @Override
    public void deleteById(String id) {
        teacherMap.remove(id);
    }

    @Override
    public Optional<Teacher> findById(String id) {
        return Optional.ofNullable(teacherMap.get(id));
    }

    @Override
    public List<Teacher> findAll() {
        return new ArrayList<>(teacherMap.values());
    }
}
