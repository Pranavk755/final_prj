package com.hospital.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionProvider {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hospitaldb";
    private static final String DB_USER = "root";   // change if needed
    private static final String DB_PASS = "admin";  // change if needed

    public static Connection getCon() {
        try {
            Class.forName("com.mysql.jdbc.Driver"); // for MySQL 8+
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
