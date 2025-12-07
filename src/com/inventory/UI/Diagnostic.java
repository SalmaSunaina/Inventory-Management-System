package com.inventory.UI;

import com.inventory.Database.ConnectionFactory;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Diagnostic {
    public static void main(String[] args) {
        System.out.println("Starting Diagnostic...");
        try {
            Connection conn = new ConnectionFactory().getConn();
            Statement st = conn.createStatement();
            
            System.out.println("--- Delivery Statuses ---");
            String query = "SELECT delivery_status, COUNT(*) FROM delivery GROUP BY delivery_status";
            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {
                String status = rs.getString(1);
                int count = rs.getInt(2);
                System.out.println("Status: '" + status + "' Count: " + count);
            }
            
            System.out.println("\n--- Testing getPendingDeliveriesCount Query ---");
            String testQuery = "SELECT COUNT(*) FROM delivery WHERE delivery_status IN ('Pending', 'In Transit')";
            rs = st.executeQuery(testQuery);
            if (rs.next()) {
                System.out.println("Query Result: " + rs.getInt(1));
            }
            
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
