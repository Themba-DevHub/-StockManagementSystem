package stockmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class Home extends javax.swing.JFrame {

    public Home() {
        showAbout();
    }

    private void showAbout() {
        setTitle("About System");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 20));

        JLabel l1 = new JLabel("Stock Manager v1.0", JLabel.CENTER);
        l1.setFont(new Font("Tahoma", Font.BOLD, 22));
        l1.setAlignmentX(CENTER_ALIGNMENT);

        JLabel l2 = new JLabel("<html><center>Inventory management and stock tracking solution for business operations.</center></html>");
        l2.setAlignmentX(CENTER_ALIGNMENT);
        l2.setPreferredSize(new Dimension(350, 80));

        JButton btn = new JButton("Open Dashboard");
        btn.setAlignmentX(CENTER_ALIGNMENT);
        btn.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            this.dispose();
        });

        p.add(l1);
        p.add(Box.createRigidArea(new Dimension(0, 20)));
        p.add(l2);
        p.add(Box.createRigidArea(new Dimension(0, 30)));
        p.add(btn);

        add(p, BorderLayout.CENTER);
    }
}
