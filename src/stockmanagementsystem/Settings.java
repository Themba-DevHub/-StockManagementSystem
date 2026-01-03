package stockmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class Settings extends javax.swing.JFrame {

    public Settings() {
        renderUI();
    }

    private void renderUI() {
        setTitle("System Settings");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel box = new JPanel(new GridLayout(3, 1, 10, 10));
        box.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JButton b1 = new JButton("User Management");
        JButton b2 = new JButton("Database Config");
        JButton b3 = new JButton("Back to Menu");

        b3.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            this.dispose();
        });

        box.add(b1);
        box.add(b2);
        box.add(b3);

        add(box, BorderLayout.CENTER);
    }
}
