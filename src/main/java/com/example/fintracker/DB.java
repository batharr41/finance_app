package com.example.fintracker;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class DB {

    private static final String INIT_QUERY = """
            CREATE TABLE IF NOT EXISTS records (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                date TEXT NOT NULL,
                category TEXT,
                info TEXT,
                amount REAL NOT NULL
            );
            """;

    private static final String URL = "jdbc:sqlite:fintracker.db"; // Creates 'fintracker.db' in project root
    Connection conn = null;

    public Connection connect() {
        try {
            conn = DriverManager.getConnection(URL);
            System.out.println("Connection to SQLite established.");
            try (Statement stmt = conn.createStatement()) {
                // execute() is used for DDL commands
                stmt.execute(INIT_QUERY);
                System.out.println("Table 'users' created.");
            } catch (SQLException e) {
                System.err.println("SQL execution error: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.err.println("Connection error: " + e.getMessage());
        }
        return conn;
    }

    public void addRecord(String date, String category, String info, double amount) {
        // SQL with '?' placeholders for secure, parameterized insertion
        String sql = "INSERT INTO records (date, category, info, amount) VALUES (?, ?, ?, ?)";

        // Use try-with-resources to ensure the PreparedStatement is closed
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // Set the values for the placeholders (parameters are 1-indexed)
            pstmt.setString(1, date);
            pstmt.setString(2, category);
            pstmt.setString(3, info);
            pstmt.setDouble(4, amount);

            // Execute the update query (INSERT, UPDATE, DELETE)
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Record added successfully: " + info);
            }

        } catch (SQLException e) {
            System.err.println("Database error while adding record: " + e.getMessage());
            // In a real application, you might throw a custom exception here
        }
    }

    public void addRecord(Record record) {
        addRecord(record.getDate(), record.getCategory(), record.getInfo(), record.getAmount());
    }

    public void deleteRecord(Record record) {
        try (Statement stmt = conn.createStatement()) {
            // execute() is used for DDL commands
            stmt.execute("DELETE FROM records WHERE id = %d".formatted(record.getId()));
            System.out.printf("Deleted %s%n", record);
        } catch (SQLException e) {
            System.err.println("SQL execution error: " + e.getMessage());
        }
    }
    public void deleteAll(){
        try (Statement stmt = conn.createStatement()) {
            // execute() is used for DDL commands
            stmt.execute("DELETE FROM records");
        } catch (SQLException e) {
            System.err.println("SQL execution error: " + e.getMessage());
        }
    }

    public List<Record> getAllRecords() {
        List<Record> records = new ArrayList<>();
        String sql = "SELECT id, date, category, info, amount FROM records ORDER BY date(date) DESC";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            // Loop through the result set and create Record objects
            while (rs.next()) {
                int id = rs.getInt("id");
                String date = rs.getString("date");
                String category = rs.getString("category");
                String info = rs.getString("info");
                double amount = rs.getDouble("amount");
                records.add(new Record(id, date, category, info, amount));
            }
        } catch (SQLException e) {
            System.err.println("Error querying all records: " + e.getMessage());
            // In a real application, you might show an alert to the user
        }
        return records;
    }

}
