package com.studentmanagement.service.impl;

import com.studentmanagement.exception.CourseNotFoundException;
import com.studentmanagement.exception.DuplicateStudentException;
import com.studentmanagement.exception.InvalidMarksException;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.Grade;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.CourseRepository;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.service.StudentService;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for Student business operations.
 */
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    /**
     * Constructs StudentServiceImpl.
     *
     * @param studentRepository repository for student mutations
     * @param courseRepository  repository for course lookups during allocation
     */
    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student object cannot be null.");
        }
        if (studentRepository.findById(student.getId()).isPresent()) {
            throw new DuplicateStudentException("Student with ID " + student.getId() + " already exists.");
        }
        studentRepository.save(student);
    }

    @Override
    public void updateStudent(String id, String name, int age, String email, String phone) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found."));
        
        student.setName(name);
        student.setAge(age);
        student.setEmail(email);
        student.setPhone(phone);
        studentRepository.save(student);
    }

    @Override
    public void deleteStudent(String id) {
        studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found."));
        studentRepository.deleteById(id);
    }

    @Override
    public Student searchStudentById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found."));
    }

    @Override
    public List<Student> searchStudentsByName(String name) {
        if (name == null || name.isBlank()) {
            return studentRepository.findAll();
        }
        return studentRepository.findAll().stream()
                .filter(student -> student.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Student> listAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> listStudentsSorted(Comparator<Student> comparator) {
        return studentRepository.findAll().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    @Override
    public void allocateCourseToStudent(String studentId, String courseCode) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found."));

        Course course = courseRepository.findByCode(courseCode)
                .orElseThrow(() -> new CourseNotFoundException("Course with code " + courseCode + " not found."));

        student.allocateCourse(course);
        studentRepository.save(student);
    }

    @Override
    public void removeCourseFromStudent(String studentId, String courseCode) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found."));

        Course course = courseRepository.findByCode(courseCode)
                .orElseThrow(() -> new CourseNotFoundException("Course with code " + courseCode + " not found."));

        student.deallocateCourse(course);
        studentRepository.save(student);
    }

    @Override
    public void recordMarks(String studentId, String courseCode, double score) {
        if (score < 0.0 || score > 100.0) {
            throw new InvalidMarksException("Marks must be between 0.0 and 100.0. Provided: " + score);
        }

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found."));

        Course course = student.getCourses().stream()
                .filter(c -> c.getCode().equalsIgnoreCase(courseCode))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException("Course " + courseCode + " is not allocated to Student " + studentId));

        student.setMarksForCourse(course, score);
        studentRepository.save(student);
    }

    @Override
    public void recordAttendance(String studentId, LocalDate date, boolean isPresent) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found."));

        student.recordAttendance(date, isPresent);
        studentRepository.save(student);
    }

    @Override
    public double getStudentAverageMarks(String studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found."));
        return student.getAverageMarks();
    }

    @Override
    public Grade getStudentGrade(String studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found."));
        return student.getGrade();
    }
}
