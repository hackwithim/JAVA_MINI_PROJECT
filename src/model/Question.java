package model;

/**
 * Abstract base class for all question types.
 * Demonstrates inheritance and polymorphism.
 */
public abstract class Question {
    protected String id;
    protected String text;
    protected int marks;
    
    public Question(String id, String text, int marks) {
        this.id = id;
        this.text = text;
        this.marks = marks;
    }
    
    /**
     * Evaluates if the user's answer is correct.
     * Must be implemented by subclasses (polymorphism).
     * 
     * @param userAnswer The answer provided by the user
     * @return true if correct, false otherwise
     */
    public abstract boolean isCorrect(String userAnswer);
    
    /**
     * Returns the question type for display purposes.
     */
    public abstract String getType();
    
    /**
     * Returns formatted options for display.
     */
    public abstract String[] getDisplayOptions();
    
    public String getId() {
        return id;
    }
    
    public String getText() {
        return text;
    }
    
    public int getMarks() {
        return marks;
    }
}
