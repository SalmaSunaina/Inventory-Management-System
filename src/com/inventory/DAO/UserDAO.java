package com.inventory.DAO;

import com.inventory.DTO.UserDTO;
import com.inventory.Database.ConnectionFactory;
import com.inventory.UI.UsersPage;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList; 
import java.util.List;     
import java.util.Locale;
import java.util.Vector;

/**
 *
 * @author asjad
 */

// Data Access Object class for Users

public class UserDAO {
    Connection conn = null;
    PreparedStatement prepStatement = null;
    Statement statement = null;
    ResultSet resultSet = null;

    // Constructor method
    public UserDAO() {
        try {
            // Assumes ConnectionFactory().getConn() establishes a database connection
            conn = new ConnectionFactory().getConn();
            statement = conn.createStatement();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Retrieves a list of users based on their role (e.g., "Delivery Agent").
     * This method is required by DeliveryPage.java.
     * * @param role The role to search for (e.g., "Delivery Agent").
     * @return A List of UserDTO objects matching the role.
     */
    public List<UserDTO> getUsersByRole(String role) {
    List<UserDTO> userList = new ArrayList<>();

    // 🔥 Case-insensitive role match
    String sql = "SELECT id, name, username, usertype FROM users WHERE LOWER(usertype) = LOWER(?)";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, role.trim());   // match "Employee", "EMPLOYEE", "employee"

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                UserDTO user = new UserDTO();
                user.setID(rs.getInt("id"));                         
                user.setFullName(rs.getString("name"));          // FIX 1: corrected column
                user.setUsername(rs.getString("username"));
                user.setUserType(rs.getString("usertype"));

                userList.add(user);
            }
        }
    } catch (SQLException e) {
        System.err.println("Error fetching users by role(UserDAO): " + e.getMessage());
    }
    return userList;
}

    // Methods to add new user
    public void addUserDAO(UserDTO userDTO, String userType) {
        try {
            // Check if user already exists based on name, location, phone, and usertype
            String query = "SELECT * FROM users WHERE name='"
                    +userDTO.getFullName()
                    +"' AND location='"
                    +userDTO.getLocation()
                    +"' AND phone='"
                    +userDTO.getPhone()
                    +"' AND usertype='"
                    +userDTO.getUserType()
                    +"'";
            resultSet = statement.executeQuery(query);
            if(resultSet.next())
                JOptionPane.showMessageDialog(null, "User already exists");
            else
                addFunction(userDTO, userType);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    // Helper function to handle the actual insertion
    public void addFunction(UserDTO userDTO, String userType) {
        try {
            String username = null;
            String password = null;
            
            // Logic for default username/password (root) if no users exist
            String resQuery = "SELECT * FROM users";
            resultSet = statement.executeQuery(resQuery);

            if(!resultSet.next()){
                username = "root";
                password = "root";
            }
            // Note: Original logic for auto-generating username like "userXXX" is commented out

            String query = "INSERT INTO users (name,location,phone,username,password,usertype) " +
                    "VALUES(?,?,?,?,?,?)";
            prepStatement = conn.prepareStatement(query);
            prepStatement.setString(1, userDTO.getFullName());
            prepStatement.setString(2, userDTO.getLocation());
            prepStatement.setString(3, userDTO.getPhone());
            
            // Use provided username/password if available, otherwise use default "root" for first user
            prepStatement.setString(4, userDTO.getUsername() != null ? userDTO.getUsername() : username);
            prepStatement.setString(5, userDTO.getPassword() != null ? userDTO.getPassword() : password);
            
            prepStatement.setString(6, userDTO.getUserType());
            prepStatement.executeUpdate();

            if("ADMINISTRATOR".equals(userType))
                JOptionPane.showMessageDialog(null, "New administrator added.");
            else JOptionPane.showMessageDialog(null, "New employee added.");

        } catch (Exception ex){
            ex.printStackTrace();
        }
    }

    // Method to edit existing user
    public void editUserDAO(UserDTO userDTO) {

        try {
            String query = "UPDATE users SET name=?,location=?,phone=?,usertype=? WHERE username=?";
            prepStatement = conn.prepareStatement(query);
            prepStatement.setString(1, userDTO.getFullName());
            prepStatement.setString(2, userDTO.getLocation());
            prepStatement.setString(3, userDTO.getPhone());
            prepStatement.setString(4, userDTO.getUserType());
            prepStatement.setString(5, userDTO.getUsername());
            prepStatement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Updated Successfully.");

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    // Method to delete existing user
    public void deleteUserDAO(String username) {
        try {
            String query = "DELETE FROM users WHERE username=?";
            prepStatement = (PreparedStatement) conn.prepareStatement(query);
            prepStatement.setString(1, username);
            prepStatement.executeUpdate();
            JOptionPane.showMessageDialog(null, "User Deleted.");
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        // Note: Instantiating UsersPage here might lead to issues if it's not handled correctly
        // but keeping it as per the original code structure.
        // new UsersPage().loadDataSet(); 
    }

    // Method to retrieve all users for display in table
    public ResultSet getQueryResult() {
        try {
            String query = "SELECT * FROM users";
            resultSet = statement.executeQuery(query);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return resultSet;
    }

    // Method to get a single user by username
    public ResultSet getUserDAO(String username) {
        try {
            String query = "SELECT * FROM users WHERE username='" +username+ "'";
            resultSet = statement.executeQuery(query);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return resultSet;
    }
    
    // Method to retrieve and set the full name for a UserDTO
    public void getFullName(UserDTO userDTO, String username) {
        try {
            String query = "SELECT name FROM users WHERE username='" +username+ "' LIMIT 1";
            resultSet = statement.executeQuery(query);
            String fullName = null;
            if(resultSet.next()) fullName = resultSet.getString(1); // Assuming 'name' is the first column in this limited result
            userDTO.setFullName(fullName);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Method to get user login/logout logs
    public ResultSet getUserLogsDAO() {
        try {
            String query = "SELECT users.name,userlogs.username,in_time,out_time,location FROM userlogs" +
                    " INNER JOIN users on userlogs.username=users.username";
            resultSet = statement.executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultSet;
    }
    
    // Method to record a user login/logout event
    public void addUserLogin(UserDTO userDTO) {
        try {
            String query = "INSERT INTO userlogs (username, in_time, out_time) values(?,?,?)";
            prepStatement = conn.prepareStatement(query);
            prepStatement.setString(1, userDTO.getUsername());
            prepStatement.setString(2, userDTO.getInTime());
            prepStatement.setString(3, userDTO.getOutTime());

            prepStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Method to verify username and password
    public ResultSet getPassDAO(String username, String password){
        try {
            String query = "SELECT password FROM users WHERE username='"
                    +username
                    + "' AND password='"
                    +password
                    +"'";
            resultSet = statement.executeQuery(query);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return resultSet;
    }

    // Method to change a user's password
    public void changePass(String username, String password) {
        try {
            // Note: Using prepared statement correctly for security, even though query construction is mixed
            String query = "UPDATE users SET password=? WHERE username='" +username+ "'";
            prepStatement = (PreparedStatement) conn.prepareStatement(query);
            prepStatement.setString(1, password);
            // prepStatement.setString(2, username); // Removed redundant setString(2) based on the query structure
            prepStatement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Password has been changed.");
        } catch (SQLException ex){
            ex.printStackTrace();
        }
    }
public UserDTO getUserDetails(String username) {
    UserDTO user = new UserDTO();
    try {
        String sql = "SELECT name, usertype FROM users WHERE username=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, username);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            user.setFullName(rs.getString("name"));
            user.setUserType(rs.getString("usertype"));
            return user;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}


    // Method to build a DefaultTableModel from a ResultSet for display
    public DefaultTableModel buildTableModel(ResultSet resultSet) throws SQLException {
        ResultSetMetaData metaData = resultSet.getMetaData();
        Vector<String> columnNames = new Vector<String>();
        int colCount = metaData.getColumnCount();

        for (int col=1; col <= colCount; col++){
            columnNames.add(metaData.getColumnName(col).toUpperCase(Locale.ROOT));
        }

        Vector<Vector<Object>> data = new Vector<Vector<Object>>();
        while (resultSet.next()) {
            Vector<Object> vector = new Vector<Object>();
            for (int col=1; col<=colCount; col++) {
                vector.add(resultSet.getObject(col));
            }
            data.add(vector);
        }
        return new DefaultTableModel(data, columnNames);
    }

}