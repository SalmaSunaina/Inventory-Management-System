package com.inventory.UI;

import com.inventory.Database.ConnectionFactory;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class CheckUsers {
    public static void main(String[] args) {
        try {
            Connection conn = new ConnectionFactory().getConn();
            Statement st = conn.createStatement();
            String query = "SELECT username, user_type FROM users";
            ResultSet rs = st.executeQuery(query);
            System.out.println("--- Users ---");
            while (rs.next()) {
                System.out.println("User: " + rs.getString(1) + " | Type: " + rs.getString(2));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
