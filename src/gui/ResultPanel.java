package gui;

import model.Exam;
import model.Question;
import service.ResultSaver;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

/**
 * Panel for displaying exam results and detailed feedback.
 */
public class ResultPanel extends JPanel {
    private JLabel scoreLabel;
    private JLabel percentageLabel;
    private JTextArea detailsArea;
    private JButton retakeButton;
    private JButton exitButton;
    
    public ResultPanel(Runnable onRetake) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Test Results", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);
        
        // Center panel with results
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        
        // Score panel
        JPanel scorePanel = new JPanel(new GridLayout(3, 1, 10, 10));
        scorePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        scoreLabel = new JLabel("Score: 0/0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scorePanel.add(scoreLabel);
        
        percentageLabel = new JLabel("Percentage: 0%", SwingConstants.CENTER);
        percentageLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scorePanel.add(percentageLabel);
        
        centerPanel.add(scorePanel, BorderLayout.NORTH);
        
        // Details area
        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Detailed Results"));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(centerPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        retakeButton = new JButton("Retake Test");
        retakeButton.setFont(new Font("Arial", Font.BOLD, 16));
        retakeButton.addActionListener(e -> onRetake.run());
        buttonPanel.add(retakeButton);
        
        exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.PLAIN, 16));
        exitButton.addActionListener(e -> System.exit(0));
        buttonPanel.add(exitButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    public void displayResults(Exam exam) {
        int score = exam.calculateScore();
        int totalMarks = exam.getTotalMarks();
        double percentage = exam.getPercentage();
        int correctCount = exam.getCorrectAnswersCount();
        int totalQuestions = exam.getQuestions().size();
        
        // Update labels
        scoreLabel.setText(String.format("Score: %d / %d", score, totalMarks));
        percentageLabel.setText(String.format("Percentage: %.2f%%", percentage));
        
        // Set color based on percentage
        if (percentage >= 80) {
            percentageLabel.setForeground(new Color(76, 175, 80)); // Green
        } else if (percentage >= 60) {
            percentageLabel.setForeground(new Color(255, 152, 0)); // Orange
        } else {
            percentageLabel.setForeground(new Color(244, 67, 54)); // Red
        }
        
        // Build detailed results
        StringBuilder details = new StringBuilder();
        details.append(String.format("Candidate: %s\n", exam.getCandidateName()));
        details.append(String.format("Total Questions: %d\n", totalQuestions));
        details.append(String.format("Correct Answers: %d\n", correctCount));
        details.append(String.format("Incorrect Answers: %d\n", totalQuestions - correctCount));
        details.append(String.format("Time Taken: %d seconds\n\n", exam.getTimeTaken()));
        details.append("=" .repeat(60) + "\n");
        details.append("Question-wise Results:\n");
        details.append("=" .repeat(60) + "\n\n");
        
        for (int i = 0; i < exam.getQuestions().size(); i++) {
            Question q = exam.getQuestions().get(i);
            String userAnswer = exam.getAnswer(q.getId());
            boolean correct = q.isCorrect(userAnswer);
            
            details.append(String.format("Q%d. %s\n", i + 1, q.getText()));
            details.append(String.format("Type: %s | Marks: %d\n", q.getType(), q.getMarks()));
            
            String[] options = q.getDisplayOptions();
            if (userAnswer != null) {
                try {
                    int answerIndex = Integer.parseInt(userAnswer);
                    details.append(String.format("Your Answer: %s\n", options[answerIndex]));
                } catch (Exception e) {
                    details.append(String.format("Your Answer: %s\n", userAnswer));
                }
            } else {
                details.append("Your Answer: Not answered\n");
            }
            
            details.append(String.format("Result: %s\n", correct ? "✓ CORRECT" : "✗ INCORRECT"));
            details.append("\n");
        }
        
        detailsArea.setText(details.toString());
        detailsArea.setCaretPosition(0);
        
        // Save results
        try {
            ResultSaver.saveResult(exam);
            JOptionPane.showMessageDialog(this,
                "Results have been saved to results.csv",
                "Results Saved",
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Failed to save results: " + e.getMessage(),
                "Save Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
