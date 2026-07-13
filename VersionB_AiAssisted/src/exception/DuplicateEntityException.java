package exception;

/**
 * Thrown when creating an entity that already exists (e.g. duplicate ID or registration).
 * AI-assisted: prevents silent duplicate data.
 */
public class DuplicateEntityException extends RuntimeException {

    public DuplicateEntityException(String message) {
        super(message);
    }
}
