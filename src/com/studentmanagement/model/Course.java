package com.studentmanagement.model;

import java.util.Objects;

/**
 * Domain model representing a Course.
 */
public class Course {
    private String code;
    private String name;
    private int credits;

    /**
     * Default constructor.
     */
    public Course() {
    }

    /**
     * Overloaded constructor to initialize code and name with default credits.
     *
     * @param code Unique code for the course
     * @param name Name of the course
     */
    public Course(String code, String name) {
        this(code, name, 3); // Default credits to 3
    }

    /**
     * Overloaded constructor to initialize all fields.
     *
     * @param code Unique code for the course
     * @param name Name of the course
     * @param credits Academic credits for the course
     */
    public Course(String code, String name, int credits) {
        this.code = code;
        this.name = name;
        this.credits = credits;
    }

    // Getters and Setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(code, course.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return String.format("[Code: %s] %s (%d Credits)", code, name, credits);
    }
}
