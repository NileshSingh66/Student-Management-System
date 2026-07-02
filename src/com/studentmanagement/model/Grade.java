package com.studentmanagement.model;

/**
 * Represents academic grades and encapsulates conversion logic from marks.
 */
public enum Grade {
    A(90.0, "Excellent"),
    B(80.0, "Very Good"),
    C(70.0, "Good"),
    D(60.0, "Pass"),
    F(0.0, "Fail");

    private final double minMarks;
    private final String description;

    Grade(double minMarks, String description) {
        this.minMarks = minMarks;
        this.description = description;
    }

    public double getMinMarks() {
        return minMarks;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Determines the appropriate Grade for a given marks value.
     *
     * @param marks the numerical score
     * @return the corresponding Grade
     */
    public static Grade calculateGrade(double marks) {
        if (marks >= 90.0) {
            return A;
        } else if (marks >= 80.0) {
            return B;
        } else if (marks >= 70.0) {
            return C;
        } else if (marks >= 60.0) {
            return D;
        } else {
            return F;
        }
    }
}
