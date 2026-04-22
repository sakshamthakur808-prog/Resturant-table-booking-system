#!/bin/bash
# Run the Restaurant Table Booking System

cd "$(dirname "$0")" || exit 1

# Ensure lib directory exists
mkdir -p lib out

# Check if jars are downloaded
if [ ! -f "lib/sqlite-jdbc-3.44.0.0.jar" ]; then
    echo "Downloading SQLite JDBC driver..."
    curl -L -o lib/sqlite-jdbc-3.44.0.0.jar https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar
fi

if [ ! -f "lib/slf4j-api-1.7.36.jar" ]; then
    echo "Downloading SLF4J API..."
    curl -L -o lib/slf4j-api-1.7.36.jar https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar
fi

if [ ! -f "lib/slf4j-simple-1.7.36.jar" ]; then
    echo "Downloading SLF4J Simple..."
    curl -L -o lib/slf4j-simple-1.7.36.jar https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/1.7.36/slf4j-simple-1.7.36.jar
fi

# Compile sources if needed
if [ ! -d "out" ] || [ -z "$(find out -name "*.class" 2>/dev/null)" ]; then
    echo "Compiling sources..."
    javac -d out $(find src -name "*.java")
fi

# Run the app
echo "Starting Restaurant Table Booking System..."
java -cp "out:lib/sqlite-jdbc-3.44.0.0.jar:lib/slf4j-api-1.7.36.jar:lib/slf4j-simple-1.7.36.jar" com.restaurantbooking.App
