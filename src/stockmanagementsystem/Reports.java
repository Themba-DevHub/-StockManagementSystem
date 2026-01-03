package stockmanagementsystem;

import stockmanagementsystem.database.DatabaseHelper;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Reports extends javax.swing.JFrame {
    private JLabel lblTotal, lblValue, lblLow;

    public Reports() {
        initUI();
        syncData();
    }

    private void initUI() {
        setTitle("Inventory Stats");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTop = new JLabel("Stock Overview", SwingConstants.CENTER);
        lblTop.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTop.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTop, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        lblTotal = buildStatLabel("Unique Items: 0");
        lblValue = buildStatLabel("Valuation: R0.00");
        lblLow = buildStatLabel("Low Stock (<5): 0");

        infoPanel.add(lblTotal);
        infoPanel.add(lblValue);
        infoPanel.add(lblLow);

        add(infoPanel, BorderLayout.CENTER);

        JButton btnBack = new JButton("Dashboard");
        btnBack.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            this.dispose();
        });
        JPanel bot = new JPanel();
        bot.add(btnBack);
        add(bot, BorderLayout.SOUTH);
    }

    private JLabel buildStatLabel(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("Tahoma", Font.PLAIN, 18));
        l.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.GRAY), BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        l.setHorizontalAlignment(SwingConstants.CENTER);
        return l;
    }

    private void syncData() {
        try (Connection con = DatabaseHelper.getConnection();
             Statement s = con.createStatement()) {

            // Count
            ResultSet r1 = s.executeQuery("SELECT COUNT(*) FROM products");
            if (r1.next()) lblTotal.setText("Unique Items: " + r1.getInt(1));

            // Worth
            ResultSet r2 = s.executeQuery("SELECT SUM(price * quantity) FROM products");
            if (r2.next()) lblValue.setText("Valuation: R" + String.format("%.2f", r2.getDouble(1)));

            // Alert
            ResultSet r3 = s.executeQuery("SELECT COUNT(*) FROM products WHERE quantity < 5");
            if (r3.next()) lblLow.setText("Low Stock Alert (<5): " + r3.getInt(1));

        } catch (Exception x) { x.printStackTrace(); }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Reports().setVisible(true));
    }
}
