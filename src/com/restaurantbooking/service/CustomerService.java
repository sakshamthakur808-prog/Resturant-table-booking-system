package com.restaurantbooking.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.restaurantbooking.util.DBConnection;

public class CustomerService {

    public int registerOrGetCustomer(String name, String phone) throws SQLException {
        Integer existingId = getCustomerIdByPhone(phone);
        if (existingId != null) {
            return existingId;
        }

        String insertSql = "INSERT INTO customers (name, phone) VALUES (?, ?)";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(insertSql)) {
            statement.setString(1, name);
            statement.setString(2, phone);
            statement.executeUpdate();

            // SQLite: get the last inserted row ID
            String idQuery = "SELECT last_insert_rowid() as id";
            try (Statement stmt = connection.createStatement();
                 ResultSet resultSet = stmt.executeQuery(idQuery)) {
                if (resultSet.next()) {
                    return resultSet.getInt("id");
                }
            }
        }

        throw new SQLException("Customer registration failed. Please try again.");
    }

    public Integer getCustomerIdByPhone(String phone) throws SQLException {
        String sql = "SELECT customer_id FROM customers WHERE phone = ?";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, phone);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("customer_id");
                }
            }
        }
        return null;
    }
}
