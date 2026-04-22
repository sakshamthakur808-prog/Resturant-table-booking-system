package com.restaurantbooking.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String DB_FILE = "restaurant_booking.db";
    private static final String URL = "jdbc:sqlite:" + DB_FILE;

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC driver not found on classpath.", e);
        }

        Connection conn = DriverManager.getConnection(URL);
        
        // Enable auto-commit and foreign keys
        conn.setAutoCommit(true);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }
        
        return conn;
    }

    public static void initializeDatabase() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Create tables if they don't exist
            stmt.execute("CREATE TABLE IF NOT EXISTS customers (" +
                    "customer_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "phone TEXT NOT NULL UNIQUE" +
                    ")");

            stmt.execute("CREATE TABLE IF NOT EXISTS tables_info (" +
                    "table_id INTEGER PRIMARY KEY, " +
                    "capacity INTEGER NOT NULL, " +
                    "status TEXT NOT NULL DEFAULT 'AVAILABLE'" +
                    ")");

            stmt.execute("CREATE TABLE IF NOT EXISTS reservations (" +
                    "reservation_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "customer_id INTEGER NOT NULL, " +
                    "table_id INTEGER NOT NULL, " +
                    "reservation_date TEXT NOT NULL, " +
                    "reservation_time TEXT NOT NULL, " +
                    "reservation_status TEXT NOT NULL DEFAULT 'ACTIVE', " +
                    "FOREIGN KEY(customer_id) REFERENCES customers(customer_id), " +
                    "FOREIGN KEY(table_id) REFERENCES tables_info(table_id), " +
                    "UNIQUE(table_id, reservation_date, reservation_time, reservation_status)" +
                    ")");

            // Insert initial table data if empty
            stmt.execute("INSERT OR IGNORE INTO tables_info (table_id, capacity, status) VALUES " +
                    "(1, 2, 'AVAILABLE'), (2, 4, 'AVAILABLE'), (3, 4, 'AVAILABLE'), " +
                    "(4, 6, 'AVAILABLE'), (5, 8, 'AVAILABLE')");
        }
    }
}
