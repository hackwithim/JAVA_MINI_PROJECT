package model;

/**
 * True/False Question implementation.
 */
public class TrueFalseQuestion extends Question {
    private boolean correctAnswer;
    
    public TrueFalseQuestion(String id, String text, int marks, boolean correctAnswer) {
        super(id, text, marks);
        this.correctAnswer = correctAnswer;
    }
    
    @Override
    public boolean isCorrect(String userAnswer) {
        if (userAnswer == null || userAnswer.trim().isEmpty()) {
            return false;
        }
        boolean userBool = Boolean.parseBoolean(userAnswer);
        return userBool == correctAnswer;
    }
    
    @Override
    public String getType() {
        return "True/False";
    }
    
    @Override
    public String[] getDisplayOptions() {
        return new String[]{"True", "False"};
    }
    
    public boolean getCorrectAnswer() {
        return correctAnswer;
    }
}
