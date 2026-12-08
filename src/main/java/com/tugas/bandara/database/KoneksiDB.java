package com.tugas.bandara.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    
    private static final String DRIVER = "org.postgresql.Driver";
    private static final String URL = "jdbc:postgresql://localhost:5432/db_bandara";
    private static final String USER = "postgres";
    private KoneksiDB() {
    }

    public static Connection getConnection() {
        Connection conn = null;
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            System.err.println("Koneksi Gagal: Set environment variable DB_PASSWORD.");
            return null;
        }

        try {
            Class.forName(DRIVER); 
            
            conn = DriverManager.getConnection(URL, USER, password);
            
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Koneksi Gagal: " + e.getMessage());
        }
        return conn;
    }
}