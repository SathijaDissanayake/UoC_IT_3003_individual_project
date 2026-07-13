package exception;

/**
 * Thrown when a requested student, course, or registration does not exist.
 * AI-assisted: domain-specific not-found exception.
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
