package stockmanagementsystem;

import stockmanagementsystem.database.DatabaseHelper;

public class StockManagementSystem {

    public static void main(String[] args) {
        // Setup database on startup
        DatabaseHelper.initializeDatabase();
        
        // Open the login window
        java.awt.EventQueue.invokeLater(() -> {
            new UserAuthentication().setVisible(true);
        });
    }
}
