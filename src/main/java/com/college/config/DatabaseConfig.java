package com.college.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String DB_URL = System.getenv("SUPABASE_DB_URL");
    private static final String DB_USER = System.getenv("SUPABASE_DB_USER");
    private static final String DB_PASSWORD = System.getenv("SUPABASE_DB_PASSWORD");
    
    private static Connection connection;

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL Driver not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            if (DB_URL == null || DB_USER == null || DB_PASSWORD == null) {
                throw new SQLException("Database configuration missing. Please set SUPABASE_DB_URL, SUPABASE_DB_USER, and SUPABASE_DB_PASSWORD environment variables.");
            }
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        }
        return connection;
    }

    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}

