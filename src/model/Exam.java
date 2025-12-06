package model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an exam with questions and user answers.
 */
public class Exam {
    private List<Question> questions;
    private Map<String, String> userAnswers;
    private String candidateName;
    private long startTime;
    private long endTime;
    
    public Exam(List<Question> questions, String candidateName) {
        this.questions = questions;
        this.candidateName = candidateName;
        this.userAnswers = new HashMap<>();
        this.startTime = System.currentTimeMillis();
    }
    
    public void recordAnswer(String questionId, String answer) {
        userAnswers.put(questionId, answer);
    }
    
    public String getAnswer(String questionId) {
        return userAnswers.get(questionId);
    }
    
    public int calculateScore() {
        int score = 0;
        for (Question q : questions) {
            String userAnswer = userAnswers.get(q.getId());
            if (q.isCorrect(userAnswer)) {
                score += q.getMarks();
            }
        }
        return score;
    }
    
    public int getTotalMarks() {
        int total = 0;
        for (Question q : questions) {
            total += q.getMarks();
        }
        return total;
    }
    
    public int getCorrectAnswersCount() {
        int count = 0;
        for (Question q : questions) {
            String userAnswer = userAnswers.get(q.getId());
            if (q.isCorrect(userAnswer)) {
                count++;
            }
        }
        return count;
    }
    
    public double getPercentage() {
        return (calculateScore() * 100.0) / getTotalMarks();
    }
    
    public void finishExam() {
        this.endTime = System.currentTimeMillis();
    }
    
    public long getTimeTaken() {
        return (endTime - startTime) / 1000; // in seconds
    }
    
    public List<Question> getQuestions() {
        return questions;
    }
    
    public String getCandidateName() {
        return candidateName;
    }
    
    public Map<String, String> getUserAnswers() {
        return userAnswers;
    }
}
