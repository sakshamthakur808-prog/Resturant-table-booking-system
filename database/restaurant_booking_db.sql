CREATE DATABASE IF NOT EXISTS restaurant_booking_db;
USE restaurant_booking_db;

CREATE TABLE IF NOT EXISTS customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS tables_info (
    table_id INT PRIMARY KEY,
    capacity INT NOT NULL,
    status ENUM('AVAILABLE', 'UNAVAILABLE') NOT NULL DEFAULT 'AVAILABLE'
);

CREATE TABLE IF NOT EXISTS reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    table_id INT NOT NULL,
    reservation_date DATE NOT NULL,
    reservation_time TIME NOT NULL,
    reservation_status ENUM('ACTIVE', 'CANCELLED') NOT NULL DEFAULT 'ACTIVE',
    CONSTRAINT fk_reservation_customer FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    CONSTRAINT fk_reservation_table FOREIGN KEY (table_id) REFERENCES tables_info(table_id),
    UNIQUE KEY uq_active_slot (table_id, reservation_date, reservation_time, reservation_status)
);

INSERT INTO tables_info (table_id, capacity, status) VALUES
(1, 2, 'AVAILABLE'),
(2, 4, 'AVAILABLE'),
(3, 4, 'AVAILABLE'),
(4, 6, 'AVAILABLE'),
(5, 8, 'AVAILABLE')
ON DUPLICATE KEY UPDATE capacity = VALUES(capacity), status = VALUES(status);
