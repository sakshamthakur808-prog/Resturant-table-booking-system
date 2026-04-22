-- PostgreSQL setup script for Restaurant Table Booking System
-- Create the database first, then connect to it and run this script.

CREATE TABLE IF NOT EXISTS customers (
    customer_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS tables_info (
    table_id INT PRIMARY KEY,
    capacity INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE' CHECK (status IN ('AVAILABLE', 'UNAVAILABLE'))
);

CREATE TABLE IF NOT EXISTS reservations (
    reservation_id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL,
    table_id INT NOT NULL,
    reservation_date DATE NOT NULL,
    reservation_time TIME NOT NULL,
    reservation_status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' CHECK (reservation_status IN ('ACTIVE', 'CANCELLED')),
    CONSTRAINT fk_reservation_customer FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    CONSTRAINT fk_reservation_table FOREIGN KEY (table_id) REFERENCES tables_info(table_id),
    CONSTRAINT uq_active_slot UNIQUE (table_id, reservation_date, reservation_time, reservation_status)
);

INSERT INTO tables_info (table_id, capacity, status) VALUES
(1, 2, 'AVAILABLE'),
(2, 4, 'AVAILABLE'),
(3, 4, 'AVAILABLE'),
(4, 6, 'AVAILABLE'),
(5, 8, 'AVAILABLE')
ON CONFLICT (table_id) DO UPDATE SET capacity = EXCLUDED.capacity, status = EXCLUDED.status;
