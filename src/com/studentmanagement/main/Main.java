package com.studentmanagement.main;

import com.studentmanagement.model.*;
import com.studentmanagement.repository.*;
import com.studentmanagement.repository.impl.*;
import com.studentmanagement.service.*;
import com.studentmanagement.service.impl.*;
import com.studentmanagement.menu.ConsoleMenu;
import com.studentmanagement.utility.ConsoleReader;

/**
 * Main application class containing the standard entry point. Bootstraps the
 * layered
 * architecture components and pre-registers sample seed data.
 */
public class Main {

    public static void main(String[] args) {
        // Instantiate data repositories
        CourseRepository courseRepo = new InMemoryCourseRepository();
        TeacherRepository teacherRepo = new InMemoryTeacherRepository();
        StudentRepository studentRepo = new InMemoryStudentRepository();

        // Inject repositories to construct implementation services
        CourseService courseService = new CourseServiceImpl(courseRepo);
        TeacherService teacherService = new TeacherServiceImpl(teacherRepo, courseRepo);
        StudentService studentService = new StudentServiceImpl(studentRepo, courseRepo);

        // Prepopulate database with mock seed data for demonstration
        loadSeedRegistrationData(courseService, teacherService, studentService);

        // Run menu console loop
        try (ConsoleReader reader = new ConsoleReader()) {
            ConsoleMenu menu = new ConsoleMenu(studentService, courseService, teacherService, reader);
            menu.start();
        } catch (Exception e) {
            System.err.println("Fatal system error: " + e.getMessage());
        }
    }

    private static void loadSeedRegistrationData(CourseService courseService,
            TeacherService teacherService,
            StudentService studentService) {
        try {
            // Seed Course units
            courseService.addCourse("CS101", "Introduction to Programming", 3);
            courseService.addCourse("CS102", "Data Structures & Algorithms", 4);
            courseService.addCourse("MA201", "Calculus and Linear Algebra", 3);

            // Seed Teacher records
            teacherService.addTeacher("T101", "Dr. Alan Turing", "Computer Science");
            teacherService.addTeacher("T102", "Prof. Emmy Noether", "Mathematics");

            // Assign Teacher allocations
            teacherService.assignTeacherToCourse("T101", "CS101");
            teacherService.assignTeacherToCourse("T101", "CS102");
            teacherService.assignTeacherToCourse("T102", "MA201");

            // Seed Student records
            studentService.addStudent(new Student("S1001", "Alice Smith", 20, "alice@test.edu", "9876543210"));
            studentService.addStudent(new Student("S1002", "Bob Johnson", 21, "bob@test.edu", "8765432109"));

            // Allocate Courses to Student enrollments
            studentService.allocateCourseToStudent("S1001", "CS101");
            studentService.allocateCourseToStudent("S1001", "MA201");
            studentService.allocateCourseToStudent("S1002", "CS101");
            studentService.allocateCourseToStudent("S1002", "CS102");

            // Register marks details
            studentService.recordMarks("S1001", "CS101", 92.5);
            studentService.recordMarks("S1001", "MA201", 88.0);
            studentService.recordMarks("S1002", "CS101", 76.0);
            studentService.recordMarks("S1002", "CS102", 81.5);

        } catch (Exception e) {
            // Silently complete seeding if any boundary rule checks raise errors
            System.out.println("Note: Seeding completed with default items.");
        }
    }
}
