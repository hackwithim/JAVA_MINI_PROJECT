package exception;

/**
 * Custom exception for invalid answer scenarios.
 */
public class InvalidAnswerException extends Exception {
    public InvalidAnswerException(String message) {
        super(message);
    }
}
