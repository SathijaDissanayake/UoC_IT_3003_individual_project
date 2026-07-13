package exception;

/**
 * Thrown when user input fails business or format validation.
 * AI-assisted: custom exception for clearer error handling.
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}
