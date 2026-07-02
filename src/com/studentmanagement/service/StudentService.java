package com.studentmanagement.service;

import com.studentmanagement.model.Grade;
import com.studentmanagement.model.Student;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

/**
 * Service interface encapsulating business operations for Student management.
 */
public interface StudentService {
    /**
     * Registers a new Student in the system.
     *
     * @param student the Student object to register
     */
    void addStudent(Student student);

    /**
     * Updates details of an existing Student.
     *
     * @param id    unique ID of the student to update
     * @param name  new name
     * @param age   new age
     * @param email new email address
     * @param phone new phone number
     */
    void updateStudent(String id, String name, int age, String email, String phone);

    /**
     * Deletes a student from the system.
     *
     * @param id unique ID of the student
     */
    void deleteStudent(String id);

    /**
     * Searches for a student by their unique ID.
     *
     * @param id unique ID of the student
     * @return the Student record
     */
    Student searchStudentById(String id);

    /**
     * Searches for students by name matching.
     *
     * @param name name query or substring
     * @return List of matching Students
     */
    List<Student> searchStudentsByName(String name);

    /**
     * Lists all students registered in the system.
     *
     * @return List of Students
     */
    List<Student> listAllStudents();

    /**
     * Lists students sorted by a specific comparator order.
     *
     * @param comparator comparison criteria (e.g. by Name, ID, or GPA)
     * @return Sorted List of Students
     */
    List<Student> listStudentsSorted(Comparator<Student> comparator);

    /**
     * Allocates a course to a student.
     *
     * @param studentId  unique ID of the student
     * @param courseCode unique code of the course to add
     */
    void allocateCourseToStudent(String studentId, String courseCode);

    /**
     * Deallocates/removes a course from a student.
     *
     * @param studentId  unique ID of the student
     * @param courseCode unique code of the course to remove
     */
    void removeCourseFromStudent(String studentId, String courseCode);

    /**
     * Records double score marks for a student in a course.
     *
     * @param studentId  unique ID of the student
     * @param courseCode unique code of the course
     * @param score      numerical score (0-100)
     */
    void recordMarks(String studentId, String courseCode, double score);

    /**
     * Logs attendance status for a student on a specific date.
     *
     * @param studentId unique ID of the student
     * @param date      date of attendance
     * @param isPresent true if present, false if absent
     */
    void recordAttendance(String studentId, LocalDate date, boolean isPresent);

    /**
     * Retrieves the average marks of a student.
     *
     * @param studentId unique ID of the student
     * @return average score
     */
    double getStudentAverageMarks(String studentId);

    /**
     * Retrieves the final Grade of a student.
     *
     * @param studentId unique ID of the student
     * @return academic Grade enum
     */
    Grade getStudentGrade(String studentId);
}
