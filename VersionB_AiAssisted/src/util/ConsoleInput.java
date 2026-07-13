package util;

import exception.ValidationException;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Shared console input helpers with validation.
 * AI-assisted: safer integer reading, non-blank strings, and email checks
 * (Version A had a simpler Input helper that was mostly unused).
 */
public final class ConsoleInput {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private ConsoleInput() {
        // utility class
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = SCANNER.nextInt();
                SCANNER.nextLine(); // consume newline
                return value;
            } catch (InputMismatchException ex) {
                SCANNER.nextLine();
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    public static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    public static String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be blank. Please try again.");
        }
    }

    public static String readEmail(String prompt) {
        while (true) {
            String email = readNonBlank(prompt);
            if (EMAIL_PATTERN.matcher(email).matches()) {
                return email;
            }
            System.out.println("Invalid email format. Example: name@university.edu");
        }
    }

    public static void requirePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new ValidationException(fieldName + " must be greater than zero.");
        }
    }
}
