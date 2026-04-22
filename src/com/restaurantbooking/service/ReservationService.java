package com.restaurantbooking.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.restaurantbooking.util.DBConnection;

public class ReservationService {

    public Integer findBestAvailableTable(int numberOfPeople, LocalDate bookingDate, LocalTime bookingTime) throws SQLException {
        String sql = "SELECT t.table_id FROM tables_info t " +
                "WHERE t.capacity >= ? " +
                "AND t.status = 'AVAILABLE' " +
                "AND NOT EXISTS (" +
                "   SELECT 1 FROM reservations r " +
                "   WHERE r.table_id = t.table_id " +
                "   AND r.reservation_date = ? " +
                "   AND r.reservation_time = ? " +
                "   AND r.reservation_status = 'ACTIVE'" +
                ") " +
                "ORDER BY t.capacity ASC, t.table_id ASC LIMIT 1";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, numberOfPeople);
            statement.setString(2, bookingDate.toString());  // SQLite stores DATE as TEXT
            statement.setString(3, bookingTime.toString());  // SQLite stores TIME as TEXT
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("table_id");
                }
            }
        }
        return null;
    }

    public int createReservation(int customerId, int tableId, LocalDate bookingDate, LocalTime bookingTime)
            throws SQLException {
        String sql = "INSERT INTO reservations (customer_id, table_id, reservation_date, reservation_time, reservation_status) "
                + "VALUES (?, ?, ?, ?, 'ACTIVE')";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            statement.setInt(2, tableId);
            statement.setString(3, bookingDate.toString());  // SQLite stores DATE as TEXT
            statement.setString(4, bookingTime.toString());  // SQLite stores TIME as TEXT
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
        throw new SQLException("Reservation could not be saved.");
    }

    public boolean cancelReservation(int reservationId) throws SQLException {
        String sql = "UPDATE reservations SET reservation_status = 'CANCELLED' WHERE reservation_id = ? AND reservation_status = 'ACTIVE'";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, reservationId);
            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;
        }
    }

    public List<String> getAllReservations() throws SQLException {
        List<String> reservations = new ArrayList<>();
        String sql = "SELECT r.reservation_id, c.name, c.phone, r.table_id, r.reservation_date, r.reservation_time, r.reservation_status "
                + "FROM reservations r "
                + "JOIN customers c ON r.customer_id = c.customer_id "
                + "ORDER BY r.reservation_date DESC, r.reservation_time DESC";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                // SQLite stores DATE and TIME as TEXT
                String dateStr = resultSet.getString("reservation_date");
                String timeStr = resultSet.getString("reservation_time");
                LocalDate date = LocalDate.parse(dateStr);
                LocalTime time = LocalTime.parse(timeStr);
                
                String row = String.format(
                        "ID: %d | Customer: %s (%s) | Table: %d | Date: %s | Time: %s | Status: %s",
                        resultSet.getInt("reservation_id"),
                        resultSet.getString("name"),
                        resultSet.getString("phone"),
                        resultSet.getInt("table_id"),
                        date,
                        time,
                        resultSet.getString("reservation_status"));
                reservations.add(row);
            }
        }
        return reservations;
    }
}
