
package com.Tapforfood.util;

import java.sql.Connection;          // Interface for DB connection
import java.sql.DriverManager;       // Helps to get connection
import java.sql.SQLException;        // Handles SQL errors

public class DBConnection {

    // Database URL (change DB name if needed)
    private static final String URL = "jdbc:mysql://localhost:3306/tapforfood";

    // MySQL username
    private static final String USERNAME = "root";

    // MySQL password 
    private static final String PASSWORD = "Yashika@2203";

    // Method to get connection
    public static Connection getConnection() {

        Connection connection = null;   // Create connection object

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            System.out.println("Database Connected Successfully ✅");

        } catch (ClassNotFoundException e) {
            // If driver not found
            System.out.println("MySQL JDBC Driver not found ❌");
            e.printStackTrace();

        } catch (SQLException e) {
            // If DB connection fails
            System.out.println("Connection Failed ❌");
            e.printStackTrace();
        }

        return connection;   // return connection object
    }
}