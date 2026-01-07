package com.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/authdb";
    private static final String USER = "root";
    private static final String PASSWORD = "nandkishor12"; // CHANGE THIS to your MySQL password

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Step 1: Load Driver
            con = DriverManager.getConnection(URL, USER, PASSWORD); // Step 2: Connect
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return con;
    }
}