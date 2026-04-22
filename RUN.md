# Restaurant Table Booking System - Setup & Run Guide

## Project Status
✅ **Fully functional with SQLite database** (no server needed)

## Prerequisites
- Java 8 or higher installed

## Quick Start

### First Time Setup
Run these commands from the project root:

```bash
# Create directories
mkdir -p lib out

# Download required dependencies
curl -L -o lib/sqlite-jdbc-3.44.0.0.jar https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar
curl -L -o lib/slf4j-api-1.7.36.jar https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar
curl -L -o lib/slf4j-simple-1.7.36.jar https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/1.7.36/slf4j-simple-1.7.36.jar

# Compile all sources
javac -d out $(find src -name "*.java")

# Run the application
java -cp "out:lib/sqlite-jdbc-3.44.0.0.jar:lib/slf4j-api-1.7.36.jar:lib/slf4j-simple-1.7.36.jar" com.restaurantbooking.App
```

### Run Subsequent Times
```bash
java -cp "out:lib/sqlite-jdbc-3.44.0.0.jar:lib/slf4j-api-1.7.36.jar:lib/slf4j-simple-1.7.36.jar" com.restaurantbooking.App
```

## Features
- ✅ Book restaurant tables
- ✅ Register customers (auto-saved by phone)
- ✅ View all reservations
- ✅ Cancel existing reservations
- ✅ Add new tables
- ✅ Persistent SQLite database (`restaurant_booking.db`)

## Database
- **Type**: SQLite (file-based, no server needed)
- **Location**: `restaurant_booking.db` in project root
- **Auto-initialized** with 5 dining tables (capacity: 2, 4, 4, 6, 8)

## Project Structure
```
src/com/restaurantbooking/
├── App.java                 (Entry point)
├── controller/
│   └── BookingController.java
├── model/
│   ├── Customer.java
│   ├── DiningTable.java
│   └── Reservation.java
├── service/
│   ├── CustomerService.java
│   ├── ReservationService.java
│   └── TableService.java
├── ui/
│   └── MainFrame.java
└── util/
    └── DBConnection.java
```

## Troubleshooting
- **"no main manifest attribute"**: Use the full command with `-cp` and class name
- **"SQLite driver not found"**: Download jar to `lib/` folder
- **"Database locked"**: Close other instances of the app
- **"Connection refused"**: Not an issue with SQLite (file-based)
