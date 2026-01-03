package stockmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends javax.swing.JFrame {

    public MainDashboard() {
        createDashboard();
    }

    private void createDashboard() {
        setTitle("Stock Management Dashboard");
        setSize(850, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("System Management Control", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        add(lblTitle, BorderLayout.NORTH);

        JPanel btnGrid = new JPanel(new GridLayout(2, 2, 25, 25));
        btnGrid.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));

        JButton btnInv = new JButton("Product Inventory");
        btnInv.setFont(new Font("Tahoma", Font.PLAIN, 16));
        btnInv.addActionListener(e -> {
            new Inventory().setVisible(true);
            this.dispose();
        });

        JButton btnRep = new JButton("View Reports");
        btnRep.setFont(new Font("Tahoma", Font.PLAIN, 16));
        btnRep.addActionListener(e -> {
            new Reports().setVisible(true);
            this.dispose();
        });

        JButton btnSet = new JButton("Settings");
        btnSet.setFont(new Font("Tahoma", Font.PLAIN, 16));
        btnSet.addActionListener(e -> {
            new Settings().setVisible(true);
            this.dispose();
        });

        JButton btnOut = new JButton("Logout");
        btnOut.setFont(new Font("Tahoma", Font.PLAIN, 16));
        btnOut.addActionListener(e -> {
            new UserAuthentication().setVisible(true);
            this.dispose();
        });

        btnGrid.add(btnInv);
        btnGrid.add(btnRep);
        btnGrid.add(btnSet);
        btnGrid.add(btnOut);

        add(btnGrid, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new MainDashboard().setVisible(true));
    }
}
