package Exceptions;

public class ExceptionExample {

    // Function that throws an exception if age is negative
    static void processAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        System.out.println("Age processed successfully: " + age);
    }

    public static void main(String[] args) {
        int userAge = -5;

        try {
            System.out.println("Processing age: " + userAge);
            processAge(userAge);
        } catch (IllegalArgumentException e) {
            // Catches the specific exception type
            System.err.println("Error: " + e.getMessage());
        } finally {
            // This always executes (unlike C++ which uses RAII)
            System.out.println("Finally block: Cleaning up resources if needed.");
        }

        System.out.println("Program continues.");
    }
}
