package com.restaurantbooking.controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import com.restaurantbooking.service.CustomerService;
import com.restaurantbooking.service.ReservationService;
import com.restaurantbooking.service.TableService;

public class BookingController {
    private final CustomerService customerService;
    private final ReservationService reservationService;
    private final TableService tableService;

    public BookingController() {
        this.customerService = new CustomerService();
        this.reservationService = new ReservationService();
        this.tableService = new TableService();
    }

    public String bookTable(String name, String phone, String dateText, String timeText, String peopleText) {
        try {
            validateBookingInput(name, phone, dateText, timeText, peopleText);

            LocalDate date = LocalDate.parse(dateText);
            LocalTime time = LocalTime.parse(timeText);
            int people = Integer.parseInt(peopleText);

            int customerId = customerService.registerOrGetCustomer(name.trim(), phone.trim());
            Integer tableId = reservationService.findBestAvailableTable(people, date, time);

            if (tableId == null) {
                return "No table is available for " + people + " people at the selected time.";
            }

            int reservationId = reservationService.createReservation(customerId, tableId, date, time);
            return "Booking confirmed! Reservation ID: " + reservationId + ", Table ID: " + tableId;
        } catch (DateTimeParseException e) {
            return "Invalid date/time format. Use date as YYYY-MM-DD and time as HH:MM.";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Database error while booking: " + e.getMessage();
        } catch (Exception e) {
            return "Unexpected error: " + e.getMessage();
        }
    }

    public String cancelReservation(String reservationIdText) {
        try {
            if (reservationIdText == null || reservationIdText.trim().isEmpty()) {
                throw new IllegalArgumentException("Reservation ID is required.");
            }

            int reservationId = Integer.parseInt(reservationIdText.trim());
            boolean cancelled = reservationService.cancelReservation(reservationId);
            if (cancelled) {
                return "Reservation " + reservationId + " was cancelled successfully.";
            }
            return "No active reservation found with ID: " + reservationId;
        } catch (NumberFormatException e) {
            return "Reservation ID must be a number.";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Database error while cancelling: " + e.getMessage();
        }
    }

    public List<String> getAllReservations() throws SQLException {
        return reservationService.getAllReservations();
    }

    public String addTable(String tableIdText, String capacityText, String status) {
        try {
            if (tableIdText == null || tableIdText.trim().isEmpty()
                    || capacityText == null || capacityText.trim().isEmpty()) {
                throw new IllegalArgumentException("Table ID and capacity are required.");
            }

            int tableId = Integer.parseInt(tableIdText.trim());
            int capacity = Integer.parseInt(capacityText.trim());

            if (tableId <= 0) {
                throw new IllegalArgumentException("Table ID must be greater than 0.");
            }
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacity must be greater than 0.");
            }
            if (!"AVAILABLE".equals(status) && !"UNAVAILABLE".equals(status)) {
                throw new IllegalArgumentException("Status must be AVAILABLE or UNAVAILABLE.");
            }

            tableService.addTable(tableId, capacity, status);
            return "Table added successfully.";
        } catch (NumberFormatException e) {
            return "Table ID and capacity must be numbers.";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Database error while adding table: " + e.getMessage();
        }
    }

    private void validateBookingInput(String name, String phone, String dateText, String timeText, String peopleText) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name is required.");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number is required.");
        }
        if (!phone.trim().matches("\\d{7,15}")) {
            throw new IllegalArgumentException("Phone number should contain 7 to 15 digits.");
        }
        if (dateText == null || dateText.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking date is required.");
        }
        if (timeText == null || timeText.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking time is required.");
        }
        if (peopleText == null || peopleText.trim().isEmpty()) {
            throw new IllegalArgumentException("Number of people is required.");
        }
        int people = Integer.parseInt(peopleText);
        if (people <= 0) {
            throw new IllegalArgumentException("Number of people must be greater than 0.");
        }
    }
}
