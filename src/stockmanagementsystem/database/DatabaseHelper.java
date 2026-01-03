package stockmanagementsystem.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {
    // MySQL configuration - change user/pass if needed
    private static final String HOST = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "stock_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = ""; 

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.err.println("JDBC Driver Missing.");
        }
        return DriverManager.getConnection(HOST + DB_NAME, DB_USER, DB_PASS);
    }

    public static void initializeDatabase() {
        try (Connection con = DriverManager.getConnection(HOST, DB_USER, DB_PASS);
             Statement s = con.createStatement()) {
            
            s.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            s.execute("USE " + DB_NAME);

            // Products table
            s.execute("CREATE TABLE IF NOT EXISTS products ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "name VARCHAR(255) UNIQUE NOT NULL,"
                    + "description TEXT,"
                    + "category VARCHAR(100),"
                    + "price DOUBLE DEFAULT 0.0,"
                    + "quantity INT DEFAULT 0,"
                    + "supplier VARCHAR(255)"
                    + ")");

            // Users table
            s.execute("CREATE TABLE IF NOT EXISTS users ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "username VARCHAR(100) UNIQUE NOT NULL,"
                    + "password VARCHAR(255) NOT NULL,"
                    + "role VARCHAR(50) DEFAULT 'User'"
                    + ")");
            
            // Initial admin
            s.execute("INSERT IGNORE INTO users (username, password, role) VALUES ('admin', 'admin123', 'Admin')");
            
            // Load sample inventory
            s.execute("INSERT IGNORE INTO products (name, description, category, price, quantity, supplier) VALUES "
                    + "('MacBook Pro M2', '14-inch, 16GB RAM, 512GB SSD', 'Electronics', 35000.00, 10, 'Apple Store'),"
                    + "('Dell XPS 13', 'Intel i7, 16GB RAM, 1TB SSD', 'Electronics', 22500.00, 5, 'Dell Direct'),"
                    + "('HP Spectre x360', '2-in-1 Laptop, 4K Display', 'Electronics', 28000.00, 7, 'HP South Africa'),"
                    + "('ASUS ROG Strix', 'Gaming Laptop, RTX 3060', 'Electronics', 19500.00, 4, 'GameConsole'),"
                    + "('Samsung Galaxy S23', '256GB, Phantom Black', 'Electronics', 18500.00, 15, 'Samsung Mobile'),"
                    + "('iPhone 14 Pro', 'Deep Purple, 128GB', 'Electronics', 21000.00, 8, 'iStore'),"
                    + "('Sony WH-1000XM5', 'Noise Cancelling Headphones', 'Electronics', 5500.00, 20, 'Sony Hub'),"
                    + "('iPad Air', 'M1 Chip, Wi-Fi, 64GB', 'Electronics', 11500.00, 12, 'iStore'),"
                    + "('Kindle Paperwhite', '6.8\" display, 16GB', 'Electronics', 2500.00, 30, 'AmazonDirect'),"
                    + "('Logitech MX Master 3S', 'Wireless ergonomic mouse', 'Electronics', 1800.00, 25, 'TechSupply'),"
                    + "('Keychron K2', 'Mechanical Keyboard (Blue Switch)', 'Electronics', 1400.00, 18, 'GamerGear'),"
                    + "('Office Desk L-Shape', 'Modern wooden corner desk', 'Furniture', 4500.00, 6, 'OfficePro'),"
                    + "('ErgoChair Alpha', 'Adjustable lumbar support chair', 'Furniture', 3200.00, 10, 'ComfortStay'),"
                    + "('Filing Cabinet', '3-Drawer metallic cabinet', 'Furniture', 1800.00, 15, 'SecureStore'),"
                    + "('Bookshelf 5-Tier', 'Oak wood finish bookshelf', 'Furniture', 2200.00, 9, 'HomeDecor'),"
                    + "('Whiteboard 120x90', 'Magnetic dry erase board', 'Furniture', 850.00, 40, 'SchoolSupplies'),"
                    + "('LED Desk Lamp', 'Adjustable brightness & USB port', 'Furniture', 450.00, 50, 'BrightTech'),"
                    + "('Bean Bag Chair', 'Large memory foam bean bag', 'Furniture', 1200.00, 20, 'EasyChill'),"
                    + "('Nespresso Vertuo', 'Coffee & Espresso Machine', 'Appliances', 3800.00, 5, 'BrewMaster'),"
                    + "('Air Fryer 5.5L', 'Digital touch screen fryer', 'Appliances', 1900.00, 12, 'KitchenHero'),"
                    + "('Electric Kettle', '1.7L Stainless steel kettle', 'Appliances', 550.00, 30, 'HomeBasics'),"
                    + "('Rice Cooker', '10-cup automatic cooker', 'Appliances', 750.00, 25, 'KitchenHero'),"
                    + "('Smoothie Blender', 'High-speed 1000W blender', 'Appliances', 1400.00, 18, 'HealthyLife'),"
                    + "('Microwave Oven', '700W Solo Microwave', 'Appliances', 1600.00, 10, 'HomeBasics'),"
                    + "('Vacuum Cleaner', 'Bagless canister vacuum', 'Appliances', 2400.00, 6, 'CleanSweep'),"
                    + "('External SSD 1TB', 'USB 3.2 Portable Storage', 'Supplies', 1600.00, 40, 'DataStore'),"
                    + "('Power Bank 20000mAh', 'Fast charging portable battery', 'Supplies', 850.00, 60, 'JuiceBox'),"
                    + "('HDMI Cable 2m', '4K High speed gold plated', 'Supplies', 180.00, 100, 'CableStore'),"
                    + "('A4 Printer Paper', 'Ream of 500 sheets (80gsm)', 'Supplies', 95.00, 200, 'OfficeSupply'),"
                    + "('Sharpie Permanent Markers', 'Assorted Pack of 12', 'Supplies', 220.00, 80, 'OfficeSupply')");
            
        } catch (SQLException e) {
            System.err.println("DB Error: " + e.getMessage());
        }
    }
}
