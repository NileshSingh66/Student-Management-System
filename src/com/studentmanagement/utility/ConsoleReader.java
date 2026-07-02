package com.studentmanagement.utility;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Utility class wrapping Scanner to handle parsing exceptions and safely read inputs from the user.
 */
public class ConsoleReader implements AutoCloseable {

    private final Scanner scanner;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE; // YYYY-MM-DD

    public ConsoleReader() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Reads a plain string from the console.
     */
    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Safely reads an integer with validation and re-prompting.
     */
    public int readInt(String prompt) {
        while (true) {
            String input = readString(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    /**
     * Safely reads a double with validation and re-prompting.
     */
    public double readDouble(String prompt) {
        while (true) {
            String input = readString(prompt);
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
            }
        }
    }

    /**
     * Safely reads a LocalDate (YYYY-MM-DD) with parsing validation and re-prompting.
     */
    public LocalDate readDate(String prompt) {
        while (true) {
            String input = readString(prompt + " (YYYY-MM-DD): ");
            try {
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please check your input and use YYYY-MM-DD.");
            }
        }
    }

    /**
     * Safely reads a boolean option (Yes/No or True/False).
     */
    public boolean readBoolean(String prompt) {
        while (true) {
            String input = readString(prompt + " (y/n): ").toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Invalid input. Please enter 'y' or 'n'.");
        }
    }

    @Override
    public void close() {
        scanner.close();
    }
}
