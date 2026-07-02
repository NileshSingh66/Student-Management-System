package com.studentmanagement.model;

import java.time.LocalDate;
import java.util.*;

/**
 * Domain model representing a Student.
 * Implements Comparable for sorting students by ID.
 */
public class Student implements Comparable<Student> {
    private String id;
    private String name;
    private int age;
    private String email;
    private String phone;

    // Selection: ArrayList preserves insertion sequence of allocated courses.
    private List<Course> courses;

    // Selection: LinkedHashMap preserves mapping of marks in course enrollment order.
    private Map<Course, Double> marks;

    // Selection: TreeMap stores attendance records sorted by date automatically.
    private Map<LocalDate, Boolean> attendance;

    /**
     * Default constructor.
     */
    public Student() {
        this.courses = new ArrayList<>();
        this.marks = new LinkedHashMap<>();
        this.attendance = new TreeMap<>();
    }

    /**
     * Overloaded constructor for ID and Name.
     *
     * @param id   Unique ID of the student
     * @param name Name of the student
     */
    public Student(String id, String name) {
        this(id, name, 18, "", "");
    }

    /**
     * Overloaded constructor for initializing all fields.
     */
    public Student(String id, String name, int age, String email, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.courses = new ArrayList<>();
        this.marks = new LinkedHashMap<>();
        this.attendance = new TreeMap<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses); // Defensive copy
    }

    public Map<Course, Double> getMarks() {
        return new LinkedHashMap<>(marks); // Defensive copy
    }

    public Map<LocalDate, Boolean> getAttendance() {
        return new TreeMap<>(attendance); // Defensive copy
    }

    // Encapsulated Behaviors

    public void allocateCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
        }
    }

    public void deallocateCourse(Course course) {
        courses.remove(course);
        marks.remove(course);
    }

    public void setMarksForCourse(Course course, double score) {
        if (courses.contains(course)) {
            marks.put(course, score);
        }
    }

    public void recordAttendance(LocalDate date, boolean isPresent) {
        attendance.put(date, isPresent);
    }

    /**
     * Calculates the average marks of the student using Java Streams.
     */
    public double getAverageMarks() {
        return marks.values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    /**
     * Calculates the grade of the student based on their average marks.
     */
    public Grade getGrade() {
        return Grade.calculateGrade(getAverageMarks());
    }

    /**
     * Calculates the attendance percentage using Java Streams.
     */
    public double getAttendancePercentage() {
        if (attendance.isEmpty()) {
            return 0.0;
        }
        long presentDays = attendance.values().stream()
                .filter(present -> present)
                .count();
        return (presentDays * 100.0) / attendance.size();
    }

    @Override
    public int compareTo(Student other) {
        return this.id.compareTo(other.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[ID: %-8s] Name: %-15s | Age: %2d | Avg Marks: %6.2f | Grade: %s | Attendance: %5.1f%%",
                id, name, age, getAverageMarks(), getGrade(), getAttendancePercentage());
    }
}
