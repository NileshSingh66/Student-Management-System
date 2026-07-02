package com.studentmanagement.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Domain model representing a Teacher.
 */
public class Teacher {
    private String id;
    private String name;
    private String department;
    
    // Selection: ArrayList is selected here to maintain insertion order of assigned courses.
    // List traversal is fast, which is critical for displaying assigned courses.
    private List<Course> assignedCourses;

    /**
     * Default constructor.
     */
    public Teacher() {
        this.assignedCourses = new ArrayList<>();
    }

    /**
     * Overloaded constructor to initialize id and name.
     *
     * @param id   Unique ID of the teacher
     * @param name Name of the teacher
     */
    public Teacher(String id, String name) {
        this(id, name, "General");
    }

    /**
     * Overloaded constructor to initialize all fields.
     *
     * @param id         Unique ID of the teacher
     * @param name       Name of the teacher
     * @param department Department of the teacher
     */
    public Teacher(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.assignedCourses = new ArrayList<>();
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Course> getAssignedCourses() {
        return new ArrayList<>(assignedCourses); // Return defensive copy to maintain encapsulation
    }

    /**
     * Assigns a course to the teacher.
     *
     * @param course The course to assign
     */
    public void assignCourse(Course course) {
        if (course != null && !assignedCourses.contains(course)) {
            assignedCourses.add(course);
        }
    }

    /**
     * Unassigns a course from the teacher.
     *
     * @param course The course to unassign
     */
    public void unassignCourse(Course course) {
        assignedCourses.remove(course);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Teacher teacher = (Teacher) o;
        return Objects.equals(id, teacher.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[ID: %s] Name: %s, Dept: %s, Courses Assigned: %d", 
                id, name, department, assignedCourses.size());
    }
}
