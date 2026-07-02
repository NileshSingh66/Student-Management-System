package com.studentmanagement.repository.impl;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;

import java.util.*;

/**
 * In-memory implementation of StudentRepository.
 */
public class InMemoryStudentRepository implements StudentRepository {

    // Selection: LinkedHashMap stores students mapping String (ID) to Student.
    // It provides O(1) time complexity for key lookups and mutations, whilst
    // keeping students in the sequence they were signed up.
    private final Map<String, Student> studentMap = new LinkedHashMap<>();

    @Override
    public void save(Student student) {
        if (student != null) {
            studentMap.put(student.getId(), student);
        }
    }

    @Override
    public void deleteById(String id) {
        studentMap.remove(id);
    }

    @Override
    public Optional<Student> findById(String id) {
        return Optional.ofNullable(studentMap.get(id));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(studentMap.values());
    }
}
