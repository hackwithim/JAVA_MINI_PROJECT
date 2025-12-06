package exception;

/**
 * Custom exception for question loading errors.
 */
public class QuestionLoadException extends Exception {
    public QuestionLoadException(String message) {
        super(message);
    }
    
    public QuestionLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
