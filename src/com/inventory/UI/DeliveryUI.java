// package com.inventory.UI;

// import javax.swing.*;
// import java.awt.*;

// /**
//  * Main application frame/dashboard after successful login.
//  * This class builds the main menu bar, which is role-dependent but includes
//  * the Delivery menu for all users. (This was previously MainFrame).
//  */
// public class DeliveryUI extends JFrame {
//     private String userRole; // Stores the role: "Administrator" or "Employee"

//     public DeliveryUI(String role) {
//         this.userRole = role;
//         setTitle("Inventory & Delivery Management System - Role: " + role);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setSize(1000, 700);
//         setLocationRelativeTo(null); // Center the window

//         // Initialize the main content panel
//         JPanel mainPanel = new JPanel(new BorderLayout());
//         JLabel welcomeLabel = new JLabel("Welcome to the Inventory System, " + role + "!", SwingConstants.CENTER);
//         welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
//         mainPanel.add(welcomeLabel, BorderLayout.CENTER);
//         add(mainPanel);

//         // Set up the menu bar
//         setJMenuBar(createMenuBar());

//         // Display the frame
//         setVisible(true);
//     }

//     /**
//      * Creates the menu bar with role-specific items.
//      */
//     private JMenuBar createMenuBar() {
//         JMenuBar menuBar = new JMenuBar();
        
//         // --- Inventory Menu (Products and Suppliers) ---
//         JMenu inventoryMenu = new JMenu("Inventory");
//         JMenuItem productItem = new JMenuItem("Products");
//         JMenuItem supplierItem = new JMenuItem("Suppliers");
        
//         productItem.addActionListener(e -> openPlaceholderWindow("Products"));
//         supplierItem.addActionListener(e -> openPlaceholderWindow("Suppliers"));
        
//         inventoryMenu.add(productItem);
//         inventoryMenu.add(supplierItem);
//         menuBar.add(inventoryMenu);

//         // --- Master Data Menu (Users and Customers) ---
//         // Users item is usually only for Administrator
//         if (userRole.equalsIgnoreCase("Administrator")) {
//             JMenu masterMenu = new JMenu("Master Data");
//             JMenuItem userItem = new JMenuItem("Users");
//             JMenuItem customerItem = new JMenuItem("Customers");
            
//             userItem.addActionListener(e -> openPlaceholderWindow("Users (Admin Only)"));
//             customerItem.addActionListener(e -> openPlaceholderWindow("Customers"));
            
//             masterMenu.add(userItem);
//             masterMenu.add(customerItem);
//             menuBar.add(masterMenu);
//         } else {
//             // Employees might still need access to customer data
//             JMenu customerMenu = new JMenu("Customers");
//             JMenuItem customerItem = new JMenuItem("View Customers");
//             customerItem.addActionListener(e -> openPlaceholderWindow("Customers"));
//             customerMenu.add(customerItem);
//             menuBar.add(customerMenu);
//         }

//         // ----------------------------------------------------------------
//         // --- Delivery Menu (MANDATORY FIX: Visible to BOTH Admin & Employee) ---
//         // ----------------------------------------------------------------
//         JMenu deliveryMenu = new JMenu("Delivery");
//         JMenuItem deliveryItem = new JMenuItem("Manage Deliveries");
        
//         // This action opens the actual Delivery management window
//         deliveryItem.addActionListener(e -> openDeliveryWindow());
        
//         deliveryMenu.add(deliveryItem);
//         menuBar.add(deliveryMenu); 

//         // --- Account Menu (Logout) ---
//         JMenu accountMenu = new JMenu("Account");
//         JMenuItem logoutItem = new JMenuItem("Logout");
        
//         logoutItem.addActionListener(e -> logout());
        
//         accountMenu.add(logoutItem);
//         menuBar.add(accountMenu);

//         return menuBar;
//     }

//     /** Helper to open the Delivery window (src/com/inventory/UI/Delivery.java) */
//     private void openDeliveryWindow() {
//         try {
//             // FIX: Pass the required int (using 0 as placeholder for User ID) and the userRole String.
//             new Delivery(0, this.userRole).setVisible(true);
//         } catch (Exception ex) {
//             JOptionPane.showMessageDialog(this, "Error opening Delivery window: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             ex.printStackTrace();
//         }
//     }
    
//     /** Helper for other windows */
//     private void openPlaceholderWindow(String windowName) {
//         JOptionPane.showMessageDialog(this, "Opening " + windowName + " window...");
//     }

//     /** Handles the logout process */
//     private void logout() {
//         this.dispose();
//         // Assuming LoginPage is the class used to start the application
//         new LoginPage().setVisible(true);
//     }
// }