package com.inventory.Database;

import java.sql.*;
import javax.swing.JOptionPane;
public class ConnectionFactory {
    
    // Database Connection Constants
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    // CRITICAL: Updated URL for MySQL 8.0 compatibility and no password ('')
    private static final String URL = "jdbc:mysql://localhost:3306/inventory?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC&defaultAuthPlugin=mysql_native_password";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // Assuming a blank password for root based on previous steps
    
    private Connection connection = null;
    private Statement statement = null;
    private ResultSet resultSet = null;

    // Constructor attempts to establish the connection and create the statement
    public ConnectionFactory() {
        try {
            // 1. Load the JDBC Driver
            Class.forName(DRIVER); 
            
            // 2. Establish Connection
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            // 3. Create Statement
            statement = connection.createStatement();
            
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Driver Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            // Catches any connection error and provides debugging information
            JOptionPane.showMessageDialog(null, "Database Connection Failed: " + ex.getMessage(), "Connection Error", JOptionPane.ERROR_MESSAGE);
            System.err.println("SQL Exception during connection: " + ex.getMessage()); 
        }
    }

    // This method checks the login credentials against the 'users' table
    // This method now RETURNS the user_id instead of boolean
public int checkLogin(String username, String password, String role) {

    if (statement == null) {
        System.err.println("Database statement is null, connection failed previously.");
        return -1;
    }

    String query = "SELECT id FROM users WHERE username=? AND password=? AND usertype=?";
    
    try {
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, password);
        ps.setString(3, role);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt("id");  // RETURN USER ID
        }

    } catch (SQLException ex) {
        System.err.println("SQL Error during login check: " + ex.getMessage());
    }

    return -1; // Login failed
}

    // Getter for Connection object
    public Connection getConn() {
        return connection;
    }
    
    // Getter for statement
    public Statement getStatement() {
        return statement;
    }

    // Getter for resultSet
    public ResultSet getResultSet() {
        return resultSet;
    }

       public static Connection getConnection() throws SQLException {
        // Ensure the JDBC driver is loaded (optional for modern drivers, but good practice)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found.");
            throw new SQLException("Database driver missing.", e);
        }

        // Establish the connection
        try {
            // This is the static method the compiler was looking for!
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Database Connection Failed! Check the URL, User, and Password.");
            // Re-throw the exception so the calling DAO can handle it
            throw e; 
        }
    }
    
    // Method to safely close resources
    public void close() {
        try {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }
}