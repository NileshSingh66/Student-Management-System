package com.studentmanagement.menu;

import com.studentmanagement.exception.*;
import com.studentmanagement.model.*;
import com.studentmanagement.service.*;
import com.studentmanagement.utility.ConsoleReader;
import com.studentmanagement.validation.InputValidator;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

/**
 * Controller menu class displaying choices and delegating actions to services.
 */
public class ConsoleMenu {

    private final StudentService studentService;
    private final CourseService courseService;
    private final TeacherService teacherService;
    private final ConsoleReader reader;

    public ConsoleMenu(StudentService studentService, CourseService courseService, 
                       TeacherService teacherService, ConsoleReader reader) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.teacherService = teacherService;
        this.reader = reader;
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int choice = reader.readInt("Select an option (1-9): ");
            try {
                exit = handleMainMenuChoice(choice);
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n==========================");
        System.out.println("Student Management System");
        System.out.println("==========================");
        System.out.println("1 Add Student");
        System.out.println("2 Update Student");
        System.out.println("3 Delete Student");
        System.out.println("4 Search Student");
        System.out.println("5 Display Students");
        System.out.println("6 Course Management");
        System.out.println("7 Teacher Management");
        System.out.println("8 Reports");
        System.out.println("9 Exit");
    }

    private boolean handleMainMenuChoice(int choice) {
        switch (choice) {
            case 1 -> addStudent();
            case 2 -> updateStudent();
            case 3 -> deleteStudent();
            case 4 -> searchStudent();
            case 5 -> displayStudents();
            case 6 -> courseMenu();
            case 7 -> teacherMenu();
            case 8 -> reportsMenu();
            case 9 -> {
                System.out.println("Exiting Student Management System. Goodbye!");
                return true;
            }
            default -> System.out.println("Invalid option. Please choose between 1 and 9.");
        }
        return false;
    }

    // Student CRUD handlers

    private void addStudent() {
        String id = reader.readString("Enter Student ID: ");
        if (id.isBlank()) throw new InvalidInputException("Student ID cannot be empty.");
        
        String name = getValidName();
        int age = getValidAge();
        String email = getValidEmail();
        String phone = getValidPhone();

        Student student = new Student(id, name, age, email, phone);
        studentService.addStudent(student);
        System.out.println("Student registered successfully.");
    }

    private void updateStudent() {
        String id = reader.readString("Enter Student ID to update: ");
        studentService.searchStudentById(id); // Validate exists

        String name = getValidName();
        int age = getValidAge();
        String email = getValidEmail();
        String phone = getValidPhone();

        studentService.updateStudent(id, name, age, email, phone);
        System.out.println("Student updated successfully.");
    }

    private void deleteStudent() {
        String id = reader.readString("Enter Student ID to delete: ");
        studentService.deleteStudent(id);
        System.out.println("Student deleted successfully.");
    }

    private void searchStudent() {
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        int sub = reader.readInt("Choice: ");
        if (sub == 1) {
            String id = reader.readString("Enter Student ID: ");
            System.out.println(studentService.searchStudentById(id));
        } else if (sub == 2) {
            String name = reader.readString("Enter Student Name containing string: ");
            List<Student> results = studentService.searchStudentsByName(name);
            results.forEach(System.out::println);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private void displayStudents() {
        System.out.println("Sort Students by:");
        System.out.println("1. ID (Natural Order)");
        System.out.println("2. Name");
        System.out.println("3. Average Marks");
        int sub = reader.readInt("Choice: ");
        
        Comparator<Student> comparator = switch (sub) {
            case 2 -> Comparator.comparing(Student::getName);
            case 3 -> Comparator.comparingDouble(Student::getAverageMarks).reversed();
            default -> Comparator.naturalOrder();
        };

        List<Student> sorted = studentService.listStudentsSorted(comparator);
        if (sorted.isEmpty()) {
            System.out.println("No students found.");
        } else {
            sorted.forEach(System.out::println);
        }
    }

    // Course Management Submenu

    private void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. Remove Course");
            System.out.println("3. Assign Course to Student");
            System.out.println("4. List Courses");
            System.out.println("5. Back to Main Menu");
            int choice = reader.readInt("Choice: ");
            try {
                back = handleCourseChoice(choice);
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private boolean handleCourseChoice(int choice) {
        switch (choice) {
            case 1 -> {
                String code = reader.readString("Enter Course Code: ");
                String name = reader.readString("Enter Course Name: ");
                int credits = reader.readInt("Enter Credits: ");
                courseService.addCourse(code, name, credits);
                System.out.println("Course added successfully.");
            }
            case 2 -> {
                String code = reader.readString("Enter Course Code to remove: ");
                courseService.removeCourse(code);
                System.out.println("Course removed.");
            }
            case 3 -> {
                String sid = reader.readString("Enter Student ID: ");
                String code = reader.readString("Enter Course Code: ");
                studentService.allocateCourseToStudent(sid, code);
                System.out.println("Course registered for student.");
            }
            case 4 -> courseService.listCourses().forEach(System.out::println);
            case 5 -> { return true; }
            default -> System.out.println("Invalid option.");
        }
        return false;
    }

    // Teacher Management Submenu

    private void teacherMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Teacher Management ---");
            System.out.println("1. Add Teacher");
            System.out.println("2. Assign Teacher to Course");
            System.out.println("3. Display Teacher Details");
            System.out.println("4. Back to Main Menu");
            int choice = reader.readInt("Choice: ");
            try {
                back = handleTeacherChoice(choice);
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private boolean handleTeacherChoice(int choice) {
        switch (choice) {
            case 1 -> {
                String id = reader.readString("Enter Teacher ID: ");
                String name = reader.readString("Enter Teacher Name: ");
                String dept = reader.readString("Enter Department: ");
                teacherService.addTeacher(id, name, dept);
                System.out.println("Teacher added successfully.");
            }
            case 2 -> {
                String tid = reader.readString("Enter Teacher ID: ");
                String code = reader.readString("Enter Course Code: ");
                teacherService.assignTeacherToCourse(tid, code);
                System.out.println("Course assigned to teacher.");
            }
            case 3 -> {
                String tid = reader.readString("Enter Teacher ID: ");
                Teacher teacher = teacherService.getTeacherDetails(tid);
                System.out.println(teacher);
                System.out.println("Assigned Courses:");
                teacher.getAssignedCourses().forEach(System.out::println);
            }
            case 4 -> { return true; }
            default -> System.out.println("Invalid option.");
        }
        return false;
    }

    // Reports Management Submenu

    private void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Reports ---");
            System.out.println("1. Calculate Student Average Marks");
            System.out.println("2. Student Grade Details");
            System.out.println("3. Record Student Marks");
            System.out.println("4. Record Student Attendance");
            System.out.println("5. Back to Main Menu");
            int choice = reader.readInt("Choice: ");
            try {
                back = handleReportsChoice(choice);
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private boolean handleReportsChoice(int choice) {
        switch (choice) {
            case 1 -> {
                String sid = reader.readString("Enter Student ID: ");
                double avg = studentService.getStudentAverageMarks(sid);
                System.out.printf("Average Marks for Student: %.2f\n", avg);
            }
            case 2 -> {
                String sid = reader.readString("Enter Student ID: ");
                Grade grade = studentService.getStudentGrade(sid);
                System.out.println("Student Grade: " + grade + " (" + grade.getDescription() + ")");
            }
            case 3 -> {
                String sid = reader.readString("Enter Student ID: ");
                String code = reader.readString("Enter Course Code: ");
                double score = reader.readDouble("Enter Marks (0-100): ");
                studentService.recordMarks(sid, code, score);
                System.out.println("Marks recorded successfully.");
            }
            case 4 -> {
                String sid = reader.readString("Enter Student ID: ");
                LocalDate date = reader.readDate("Enter Date");
                boolean present = reader.readBoolean("Was student present?");
                studentService.recordAttendance(sid, date, present);
                System.out.println("Attendance recorded successfully.");
            }
            case 5 -> { return true; }
            default -> System.out.println("Invalid option.");
        }
        return false;
    }

    // Validator Helper Prompts

    private String getValidName() {
        while (true) {
            String name = reader.readString("Enter Name: ");
            if (InputValidator.isValidName(name)) return name;
            System.out.println("Invalid Name: Name cannot be empty.");
        }
    }

    private int getValidAge() {
        while (true) {
            int age = reader.readInt("Enter Age: ");
            if (InputValidator.isValidAge(age)) return age;
            System.out.println("Invalid Age: Must be between 5 and 100.");
        }
    }

    private String getValidEmail() {
        while (true) {
            String email = reader.readString("Enter Email: ");
            if (InputValidator.isValidEmail(email)) return email;
            System.out.println("Invalid Email format (e.g. user@domain.com).");
        }
    }

    private String getValidPhone() {
        while (true) {
            String phone = reader.readString("Enter Phone (10-12 digits): ");
            if (InputValidator.isValidPhone(phone)) return phone;
            System.out.println("Invalid Phone format (10-12 numbers).");
        }
    }
}
