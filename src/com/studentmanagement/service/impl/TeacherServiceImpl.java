package com.studentmanagement.service.impl;

import com.studentmanagement.exception.CourseNotFoundException;
import com.studentmanagement.exception.InvalidInputException;
import com.studentmanagement.exception.TeacherNotFoundException;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.Teacher;
import com.studentmanagement.repository.CourseRepository;
import com.studentmanagement.repository.TeacherRepository;
import com.studentmanagement.service.TeacherService;

import java.util.List;

/**
 * Service implementation for Teacher business operations.
 */
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    /**
     * Constructs a TeacherServiceImpl.
     *
     * @param teacherRepository repository for teacher operations
     * @param courseRepository  repository for course lookups during assignment
     */
    public TeacherServiceImpl(TeacherRepository teacherRepository, CourseRepository courseRepository) {
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void addTeacher(String id, String name, String department) {
        if (id == null || id.isBlank()) {
            throw new InvalidInputException("Teacher ID cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Teacher name cannot be blank.");
        }
        if (department == null || department.isBlank()) {
            throw new InvalidInputException("Department cannot be blank.");
        }
        if (teacherRepository.findById(id).isPresent()) {
            throw new InvalidInputException("Teacher with ID " + id + " already exists.");
        }

        Teacher teacher = new Teacher(id, name, department);
        teacherRepository.save(teacher);
    }

    @Override
    public void assignTeacherToCourse(String teacherId, String courseCode) {
        if (teacherId == null || teacherId.isBlank()) {
            throw new InvalidInputException("Teacher ID cannot be blank.");
        }
        if (courseCode == null || courseCode.isBlank()) {
            throw new InvalidInputException("Course code cannot be blank.");
        }

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new TeacherNotFoundException("Teacher with ID " + teacherId + " not found."));

        Course course = courseRepository.findByCode(courseCode)
                .orElseThrow(() -> new CourseNotFoundException("Course with code " + courseCode + " not found."));

        teacher.assignCourse(course);
        teacherRepository.save(teacher);
    }

    @Override
    public Teacher getTeacherDetails(String id) {
        if (id == null || id.isBlank()) {
            throw new InvalidInputException("Teacher ID cannot be blank.");
        }
        return teacherRepository.findById(id)
                .orElseThrow(() -> new TeacherNotFoundException("Teacher with ID " + id + " not found."));
    }

    @Override
    public List<Teacher> listTeachers() {
        return teacherRepository.findAll();
    }
}
