package com.safenest.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // ================================
    // ⚡ Updated for SQL Authentication
    // ================================
    private static final String DB_URL = "jdbc:sqlserver://LIVERPOOL:1433;"
            + "databaseName=SafeNestDatabase;"
            + "user=SafeNestUser;"
            + "password=StrongPassword123!;"
            + "encrypt=false;";

    // Replace these with your SQL login credentials
    private static final String DB_USER = "SafeNestUser"; 
    private static final String DB_PASS = "StrongPassword123!";

    private DatabaseConnection() {
        // Private constructor
    }

    public static Connection getConnection() throws SQLException {
        try {
            // Use SQL authentication (user/password)
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            System.err.println("❌ Connection Failed!");

            if (e.getMessage().contains("The TCP/IP connection to the host") ||
                e.getMessage().contains("Connection refused")) {
                System.err.println("\n--- ⚠️ CONNECTION DIAGNOSTICS ⚠️ ---");
                System.err.println("1. Is SQL Server RUNNING? Check 'Services' in Windows.");
                System.err.println("2. Did you RESTART the service after changing the port?");
                System.err.println("3. Did you clear 'TCP Dynamic Ports' (It must be BLANK, not 0) in IPAll?");
                System.err.println("-------------------------------------\n");
            }

            throw e;
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✅ Connected successfully to SafeNestDatabase!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
