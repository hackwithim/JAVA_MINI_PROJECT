import gui.*;
import model.Exam;
import model.Question;
import service.QuestionLoader;
import exception.QuestionLoadException;

import javax.swing.*;
import java.util.List;

/**
 * Main entry point for the Online Examination System.
 */
public class Main {
    private static final String QUESTIONS_FILE = "questions.json";
    
    private static MainWindow mainWindow;
    private static StartPanel startPanel;
    private static QuestionPanel questionPanel;
    private static ResultPanel resultPanel;
    
    private static List<Question> questions;
    private static Exam currentExam;
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Use default look and feel
        }
        
        // Load questions
        try {
            questions = QuestionLoader.loadFromJSON(QUESTIONS_FILE);
            System.out.println("Loaded " + questions.size() + " questions successfully.");
        } catch (QuestionLoadException e) {
            JOptionPane.showMessageDialog(null,
                e.getMessage() + "\n\nPlease ensure " + QUESTIONS_FILE + " exists in the application directory.",
                "Error Loading Questions",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        
        // Create GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }
    
    private static void createAndShowGUI() {
        mainWindow = new MainWindow();
        
        // Create panels
        startPanel = new StartPanel(() -> startTest());
        questionPanel = new QuestionPanel(() -> showResults());
        resultPanel = new ResultPanel(() -> retakeTest());
        
        // Add panels to main window
        mainWindow.addPanel(MainWindow.START_PANEL, startPanel);
        mainWindow.addPanel(MainWindow.QUESTION_PANEL, questionPanel);
        mainWindow.addPanel(MainWindow.RESULT_PANEL, resultPanel);
        
        // Show start panel
        mainWindow.showPanel(MainWindow.START_PANEL);
        mainWindow.setVisible(true);
    }
    
    private static void startTest() {
        String candidateName = startPanel.getCandidateName();
        currentExam = new Exam(questions, candidateName);
        questionPanel.startExam(currentExam);
        mainWindow.showPanel(MainWindow.QUESTION_PANEL);
    }
    
    private static void showResults() {
        questionPanel.stopTimer();
        resultPanel.displayResults(currentExam);
        mainWindow.showPanel(MainWindow.RESULT_PANEL);
    }
    
    private static void retakeTest() {
        startPanel.reset();
        mainWindow.showPanel(MainWindow.START_PANEL);
    }
}
