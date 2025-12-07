package com.inventory.DAO;

import com.inventory.Database.ConnectionFactory;
import java.sql.*;

/**
 * DAO for generating summary reports and statistics.
 */
public class ReportDAO {
    
    private Connection conn;
    
    public ReportDAO() {
        conn = new ConnectionFactory().getConn();
    }
    
    /**
     * Get count of new consignments (purchases) added today.
     * @return count of purchases from today
     */
    public int getTodayConsignmentsCount() {
        String query = "SELECT COUNT(*) FROM purchaseinfo WHERE DATE(date) = CURDATE()";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error counting today's consignments: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Get list of new consignments (purchases) added today.
     * @return list of strings describing today's purchases
     */
    public java.util.List<String> getTodayConsignmentsList() {
        java.util.List<String> list = new java.util.ArrayList<>();
        String query = "SELECT p.PurchaseID, pr.ProductName, p.Quantity, p.Totalcost, s.fullname " +
                       "FROM purchaseinfo p " +
                       "INNER JOIN products pr ON p.productcode = pr.productcode " +
                       "INNER JOIN suppliers s ON p.suppliercode = s.suppliercode " +
                       "WHERE DATE(p.date) = CURDATE()";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            
            while (rs.next()) {
                String item = String.format("ID: %d | Product: %s | Qty: %d | Cost: %.2f | Supplier: %s",
                        rs.getInt("PurchaseID"),
                        rs.getString("ProductName"),
                        rs.getInt("Quantity"),
                        rs.getDouble("Totalcost"),
                        rs.getString("fullname"));
                list.add(item);
            }
            
        } catch (SQLException e) {
            System.err.println("Error listing today's consignments: " + e.getMessage());
        }
        
        return list;
    }

    /**
     * Get count of deliveries added today.
     * @return count of deliveries from today
     */
    public int getTodayDeliveriesCount() {
        String query = "SELECT COUNT(*) FROM delivery WHERE DATE(delivery_date) = CURDATE()";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error counting today's deliveries: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Get count of sales made today.
     * @return count of sales from today
     */
    public int getTodaySalesCount() {
        String query = "SELECT COUNT(*) FROM salesinfo WHERE DATE(date) = CURDATE()";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error counting today's sales: " + e.getMessage());
        }
        
        return 0;
    }
    
    /**
     * Get daily summary data.
     */
    public DailySummary getDailySummary() {
        ProductDAO productDAO = new ProductDAO();
        DeliveryDAO deliveryDAO = new DeliveryDAO();
        
        int lowStockCount = productDAO.getLowStockProducts().size();
        int pendingDeliveriesCount = deliveryDAO.getPendingDeliveriesCount();
        int newConsignmentsCount = getTodayConsignmentsCount();
        int todayDeliveriesCount = getTodayDeliveriesCount();
        int todaySalesCount = getTodaySalesCount();
        
        return new DailySummary(lowStockCount, pendingDeliveriesCount, newConsignmentsCount, todayDeliveriesCount, todaySalesCount);
    }
    
    /**
     * Inner class to hold daily summary data.
     */
    public static class DailySummary {
        private int lowStockCount;
        private int pendingDeliveriesCount;
        private int newConsignmentsCount;
        private int todayDeliveriesCount;
        private int todaySalesCount;
        
        public DailySummary(int lowStockCount, int pendingDeliveriesCount, int newConsignmentsCount, int todayDeliveriesCount, int todaySalesCount) {
            this.lowStockCount = lowStockCount;
            this.pendingDeliveriesCount = pendingDeliveriesCount;
            this.newConsignmentsCount = newConsignmentsCount;
            this.todayDeliveriesCount = todayDeliveriesCount;
            this.todaySalesCount = todaySalesCount;
        }
        
        public int getLowStockCount() {
            return lowStockCount;
        }
        
        public int getPendingDeliveriesCount() {
            return pendingDeliveriesCount;
        }
        
        public int getNewConsignmentsCount() {
            return newConsignmentsCount;
        }

        public int getTodayDeliveriesCount() {
            return todayDeliveriesCount;
        }

        public int getTodaySalesCount() {
            return todaySalesCount;
        }
    }
}
