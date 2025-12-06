package gui;

import javax.swing.*;
import java.awt.*;

/**
 * Start screen for entering candidate name and viewing instructions.
 */
public class StartPanel extends JPanel {
    private JTextField nameField;
    private JButton startButton;
    
    public StartPanel(Runnable onStart) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Online Examination System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);
        
        // Center panel with form
        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Instructions
        JTextArea instructions = new JTextArea(
            "Welcome to the Online Examination System!\n\n" +
            "Instructions:\n" +
            "• Enter your name below to begin\n" +
            "• Answer all questions to the best of your ability\n" +
            "• Use Next/Previous buttons to navigate\n" +
            "• Click Submit when you're done\n" +
            "• You can review your answers before submitting\n\n" +
            "Good luck!"
        );
        instructions.setEditable(false);
        instructions.setBackground(getBackground());
        instructions.setFont(new Font("Arial", Font.PLAIN, 14));
        instructions.setLineWrap(true);
        instructions.setWrapStyleWord(true);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        centerPanel.add(instructions, gbc);
        
        // Name label
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JLabel nameLabel = new JLabel("Candidate Name:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        centerPanel.add(nameLabel, gbc);
        
        // Name field
        gbc.gridx = 1;
        nameField = new JTextField(20);
        nameField.setFont(new Font("Arial", Font.PLAIN, 16));
        centerPanel.add(nameField, gbc);
        
        // Start button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        startButton = new JButton("Start Test");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));
        startButton.setPreferredSize(new Dimension(200, 50));
        startButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter your name to continue.", 
                    "Name Required", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                onStart.run();
            }
        });
        centerPanel.add(startButton, gbc);
        
        add(centerPanel, BorderLayout.CENTER);
    }
    
    public String getCandidateName() {
        return nameField.getText().trim();
    }
    
    public void reset() {
        nameField.setText("");
    }
}
