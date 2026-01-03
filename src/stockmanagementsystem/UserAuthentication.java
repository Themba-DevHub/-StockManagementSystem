package stockmanagementsystem;

import stockmanagementsystem.service.UserService;
import javax.swing.*;
import java.awt.*;

public class UserAuthentication extends javax.swing.JFrame {
    private final UserService userService = new UserService();
    private JTextField usernameField;
    private JPasswordField passwordField;

    public UserAuthentication() {
        buildUI();
    }

    private void buildUI() {
        setTitle("Stock System Login");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Login to System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        mainPanel.add(titleLabel, g);

        g.gridwidth = 1;
        g.gridy = 1; mainPanel.add(new JLabel("Username:"), g);
        usernameField = new JTextField(15);
        g.gridx = 1; mainPanel.add(usernameField, g);

        g.gridx = 0; g.gridy = 2; mainPanel.add(new JLabel("Password:"), g);
        passwordField = new JPasswordField(15);
        g.gridx = 1; mainPanel.add(passwordField, g);

        JButton logBtn = new JButton("Login");
        logBtn.addActionListener(e -> attemptLogin());
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        mainPanel.add(logBtn, g);

        add(mainPanel);
    }

    private void attemptLogin() {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());

        if (userService.login(user, pass)) {
            new MainDashboard().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Access Denied: Invalid credentials", "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new UserAuthentication().setVisible(true));
    }
}
