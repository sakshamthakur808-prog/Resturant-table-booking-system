package com.restaurantbooking;

import com.restaurantbooking.ui.MainFrame;
import com.restaurantbooking.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        // Initialize SQLite database and test connection
        try {
            DBConnection.initializeDatabase();
            System.out.println("✓ Database initialized successfully");
            
            try (Connection conn = DBConnection.getConnection()) {
                if (conn != null && !conn.isClosed()) {
                    System.out.println("✓ DB connection successful: " + conn.getMetaData().getURL());
                }
            }
        } catch (SQLException e) {
            System.err.println("✗ Failed to initialize database: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        MainFrame.launch();
    }
}
