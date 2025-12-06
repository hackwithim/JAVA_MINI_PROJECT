package model;

import java.util.List;

/**
 * Multiple Choice Question implementation.
 */
public class MCQQuestion extends Question {
    private List<String> options;
    private int correctOptionIndex;
    
    public MCQQuestion(String id, String text, int marks, List<String> options, int correctOptionIndex) {
        super(id, text, marks);
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }
    
    @Override
    public boolean isCorrect(String userAnswer) {
        if (userAnswer == null || userAnswer.trim().isEmpty()) {
            return false;
        }
        try {
            int userIndex = Integer.parseInt(userAnswer);
            return userIndex == correctOptionIndex;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    @Override
    public String getType() {
        return "Multiple Choice";
    }
    
    @Override
    public String[] getDisplayOptions() {
        return options.toArray(new String[0]);
    }
    
    public List<String> getOptions() {
        return options;
    }
    
    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }
}
