# Restaurant Table Booking System (Java + MySQL)

A beginner-friendly desktop application built with Java Swing, MySQL, and JDBC.

## Features

- Customer registration (`name`, `phone`)
- Table management (`table_id`, `capacity`, `status`)
- Automatic table assignment based on requested capacity
- Booking creation with date and time
- Double-booking prevention (same table/date/time cannot be booked twice if active)
- Reservation cancellation
- Admin view for all reservations
- Input validation and database error handling

## Project Structure (3-Layer Architecture)

- `controller` - Handles UI actions and validation flow
- `service` - Contains business logic and JDBC operations
- `model` - Data model classes (`Customer`, `DiningTable`, `Reservation`)
- `ui` - Swing form screens
- `util` - Database connection utility

## Prerequisites

1. JDK 17 or later (JDK 8+ also works with small changes)
2. MySQL Server 8+
3. MySQL JDBC Driver (`mysql-connector-j`)

## Database Setup

1. Open MySQL Workbench (or command line client).
2. Run script:
   - `database/restaurant_booking_db.sql`
3. This creates:
   - `customers`
   - `tables_info`
   - `reservations`
4. Sample tables are inserted automatically.

## Configure Database Credentials

Open:

- `src/com/restaurantbooking/util/DBConnection.java`

Update if needed:

- `URL`
- `USER`
- `PASSWORD`

Default values in code:

- URL: `jdbc:mysql://localhost:3306/restaurant_booking_db?useSSL=false&serverTimezone=UTC`
- USER: `root`
- PASSWORD: `root`

## Add MySQL JDBC Driver

### IntelliJ IDEA

1. File -> Project Structure -> Modules -> Dependencies
2. Click `+` -> JARs or directories
3. Select `mysql-connector-j-<version>.jar`
4. Apply and close

### Eclipse

1. Right-click project -> Build Path -> Configure Build Path
2. Libraries -> Add External JARs
3. Select `mysql-connector-j-<version>.jar`
4. Apply and close

## Run the Application

1. Import/open this folder as a Java project.
2. Ensure MySQL is running.
3. Ensure JDBC driver is added to project classpath.
4. Run:
   - `src/com/restaurantbooking/App.java`
5. Main window opens with tabs:
   - `Book Table`
   - `Cancel Booking`
   - `Table Management`
   - `View Reservations`

## Input Format

- Date: `YYYY-MM-DD` (example: `2026-04-04`)
- Time: `HH:MM` in 24-hour format (example: `19:30`)
- Phone: 7 to 15 digits

## Notes

- Reservation cancellation marks booking as `CANCELLED` (history is preserved).
- Auto-assignment chooses the smallest available table that fits the group size.
- If no table is available, user sees a clear message.
