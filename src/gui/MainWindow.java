package gui;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window using CardLayout for panel switching.
 */
public class MainWindow extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    public static final String START_PANEL = "START";
    public static final String QUESTION_PANEL = "QUESTION";
    public static final String RESULT_PANEL = "RESULT";
    
    public MainWindow() {
        setTitle("Online Examination System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        add(mainPanel);
    }
    
    public void addPanel(String name, JPanel panel) {
        mainPanel.add(panel, name);
    }
    
    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }
}
