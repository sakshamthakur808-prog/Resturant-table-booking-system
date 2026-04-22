package com.restaurantbooking.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.restaurantbooking.model.DiningTable;
import com.restaurantbooking.util.DBConnection;

public class TableService {

    public void addTable(int tableId, int capacity, String status) throws SQLException {
        String sql = "INSERT INTO tables_info (table_id, capacity, status) VALUES (?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, tableId);
            statement.setInt(2, capacity);
            statement.setString(3, status);
            statement.executeUpdate();
        }
    }

    public void updateTableStatus(int tableId, String status) throws SQLException {
        String sql = "UPDATE tables_info SET status = ? WHERE table_id = ?";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setInt(2, tableId);
            statement.executeUpdate();
        }
    }

    public List<DiningTable> getAllTables() throws SQLException {
        List<DiningTable> tables = new ArrayList<>();
        String sql = "SELECT table_id, capacity, status FROM tables_info ORDER BY table_id";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                DiningTable table = new DiningTable();
                table.setTableId(resultSet.getInt("table_id"));
                table.setCapacity(resultSet.getInt("capacity"));
                table.setStatus(resultSet.getString("status"));
                tables.add(table);
            }
        }
        return tables;
    }
}
