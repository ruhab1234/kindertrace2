package KINDERTRACE;

import javax.swing.*;
import java.awt.*;

public class MainGUI {

    public MainGUI() {
        // Initialize frame
        JFrame frame = new JFrame("Kinder Trace System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(4, 1, 15, 15)); // 4 rows: title + 3 buttons
        frame.getContentPane().setBackground(new Color(245, 245, 245)); // light grey background

        // Title label
        JLabel titleLabel = new JLabel("Kinder Trace System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(new Color(60, 60, 60));
        frame.add(titleLabel);

        // Buttons
        JButton registerBtn = createButton("REGISTER", new Color(52, 152, 219));
        JButton signUpBtn = createButton("SIGN UP", new Color(46, 204, 113));
        JButton exitBtn = createButton("EXIT", new Color(231, 76, 60));

        // Exit action
        exitBtn.addActionListener(e -> frame.dispose());

        // Add buttons to frame
        frame.add(registerBtn);
        frame.add(signUpBtn);
        frame.add(exitBtn);

        // Center frame
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Helper method to create a minimal colored button
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.PLAIN, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // padding
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainGUI::new);
    }
}
