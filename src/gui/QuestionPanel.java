package gui;

import model.Question;
import model.Exam;
import exception.InvalidAnswerException;

import javax.swing.*;
import java.awt.*;
import java.util.Enumeration;

/**
 * Panel for displaying questions and collecting answers.
 */
public class QuestionPanel extends JPanel {
    private Exam exam;
    private int currentQuestionIndex;
    
    private JLabel questionNumberLabel;
    private JLabel timerLabel;
    private JLabel questionTypeLabel;
    private JTextArea questionTextArea;
    private JPanel optionsPanel;
    private ButtonGroup optionsGroup;
    private JButton previousButton;
    private JButton nextButton;
    private JButton submitButton;
    private JProgressBar progressBar;
    
    private Timer timer;
    private long startTime;
    
    public QuestionPanel(Runnable onSubmit) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Top panel with question number and timer
        JPanel topPanel = new JPanel(new BorderLayout());
        questionNumberLabel = new JLabel("Question 1 of 10");
        questionNumberLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(questionNumberLabel, BorderLayout.WEST);
        
        timerLabel = new JLabel("Time: 00:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(timerLabel, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel with question
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        
        questionTypeLabel = new JLabel("Type: Multiple Choice");
        questionTypeLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        centerPanel.add(questionTypeLabel, BorderLayout.NORTH);
        
        questionTextArea = new JTextArea(3, 40);
        questionTextArea.setEditable(false);
        questionTextArea.setLineWrap(true);
        questionTextArea.setWrapStyleWord(true);
        questionTextArea.setFont(new Font("Arial", Font.PLAIN, 16));
        questionTextArea.setBackground(getBackground());
        JScrollPane scrollPane = new JScrollPane(questionTextArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Question"));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setBorder(BorderFactory.createTitledBorder("Options"));
        centerPanel.add(optionsPanel, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);
        
        // Bottom panel with navigation and progress
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        bottomPanel.add(progressBar, BorderLayout.NORTH);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        previousButton = new JButton("← Previous");
        previousButton.setFont(new Font("Arial", Font.PLAIN, 14));
        previousButton.addActionListener(e -> previousQuestion());
        buttonPanel.add(previousButton);
        
        nextButton = new JButton("Next →");
        nextButton.setFont(new Font("Arial", Font.PLAIN, 14));
        nextButton.addActionListener(e -> nextQuestion());
        buttonPanel.add(nextButton);
        
        submitButton = new JButton("Submit Test");
        submitButton.setFont(new Font("Arial", Font.BOLD, 14));
        submitButton.setBackground(new Color(76, 175, 80));
        submitButton.setForeground(Color.WHITE);
        submitButton.addActionListener(e -> {
            try {
                submitTest(onSubmit);
            } catch (InvalidAnswerException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), 
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        buttonPanel.add(submitButton);
        
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Timer
        timer = new Timer(1000, e -> updateTimer());
    }
    
    public void startExam(Exam exam) {
        this.exam = exam;
        this.currentQuestionIndex = 0;
        this.startTime = System.currentTimeMillis();
        timer.start();
        displayQuestion();
    }
    
    private void displayQuestion() {
        if (exam == null || exam.getQuestions().isEmpty()) {
            return;
        }
        
        Question question = exam.getQuestions().get(currentQuestionIndex);
        
        // Update labels
        questionNumberLabel.setText(String.format("Question %d of %d", 
            currentQuestionIndex + 1, exam.getQuestions().size()));
        questionTypeLabel.setText("Type: " + question.getType());
        questionTextArea.setText(question.getText());
        
        // Update progress
        int progress = (int) (((currentQuestionIndex + 1) * 100.0) / exam.getQuestions().size());
        progressBar.setValue(progress);
        progressBar.setString(String.format("Progress: %d%%", progress));
        
        // Update options
        optionsPanel.removeAll();
        optionsGroup = new ButtonGroup();
        
        String[] options = question.getDisplayOptions();
        String savedAnswer = exam.getAnswer(question.getId());
        
        for (int i = 0; i < options.length; i++) {
            JRadioButton radioButton = new JRadioButton(options[i]);
            radioButton.setFont(new Font("Arial", Font.PLAIN, 14));
            radioButton.setActionCommand(String.valueOf(i));
            
            // Restore saved answer
            if (savedAnswer != null && savedAnswer.equals(String.valueOf(i))) {
                radioButton.setSelected(true);
            }
            
            optionsGroup.add(radioButton);
            optionsPanel.add(radioButton);
            optionsPanel.add(Box.createVerticalStrut(5));
        }
        
        // Update button states
        previousButton.setEnabled(currentQuestionIndex > 0);
        nextButton.setEnabled(currentQuestionIndex < exam.getQuestions().size() - 1);
        
        optionsPanel.revalidate();
        optionsPanel.repaint();
    }
    
    private void saveCurrentAnswer() {
        if (exam == null) return;
        
        Question question = exam.getQuestions().get(currentQuestionIndex);
        
        for (Enumeration<AbstractButton> buttons = optionsGroup.getElements(); buttons.hasMoreElements();) {
            AbstractButton button = buttons.nextElement();
            if (button.isSelected()) {
                exam.recordAnswer(question.getId(), button.getActionCommand());
                return;
            }
        }
    }
    
    private void previousQuestion() {
        saveCurrentAnswer();
        if (currentQuestionIndex > 0) {
            currentQuestionIndex--;
            displayQuestion();
        }
    }
    
    private void nextQuestion() {
        saveCurrentAnswer();
        if (currentQuestionIndex < exam.getQuestions().size() - 1) {
            currentQuestionIndex++;
            displayQuestion();
        }
    }
    
    private void submitTest(Runnable onSubmit) throws InvalidAnswerException {
        saveCurrentAnswer();
        
        // Check for unanswered questions
        int unanswered = 0;
        for (Question q : exam.getQuestions()) {
            if (exam.getAnswer(q.getId()) == null) {
                unanswered++;
            }
        }
        
        if (unanswered > 0) {
            int choice = JOptionPane.showConfirmDialog(this,
                String.format("You have %d unanswered question(s).\nDo you want to submit anyway?", unanswered),
                "Unanswered Questions",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to submit the test?\nYou cannot change your answers after submission.",
            "Confirm Submission",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            timer.stop();
            exam.finishExam();
            onSubmit.run();
        }
    }
    
    private void updateTimer() {
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        long minutes = elapsed / 60;
        long seconds = elapsed % 60;
        timerLabel.setText(String.format("Time: %02d:%02d", minutes, seconds));
    }
    
    public void stopTimer() {
        if (timer != null) {
            timer.stop();
        }
    }
}
