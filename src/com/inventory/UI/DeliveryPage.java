package com.inventory.UI;

import com.inventory.DAO.DeliveryDAO; 
import com.inventory.DAO.DeliveryDAO.DeliveryDetail;
import com.inventory.DAO.UserDAO; 
import com.inventory.DTO.UserDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

/**
 * JPanel for managing the Delivery section of the Inventory System.
 */
public class DeliveryPage extends JPanel {
    private JTable deliveryTable;
    private DefaultTableModel tableModel;
    private DeliveryDAO deliveryDAO; 
    private UserDAO userDAO; 
    private int currentUserId;
    private String currentUserRole;

    // Delivery Creation Form Components (Admin/Manager only)
    private JComboBox<UserDTO> agentComboBox;
    private JTextField inventoryIdField;
    private JTextField customerNameField;
    private JTextField deliveryDateField;
    
    // Agent-specific controls (for status updates)
    private JButton updateStatusButton;
    private JComboBox<String> statusComboBox;
    private JTextField signatureField;
    private JLabel infoLabel;

    public DeliveryPage(int userID, String userRole) {
        this.currentUserId = userID;
        this.currentUserRole = userRole.toUpperCase();
        this.deliveryDAO = new DeliveryDAO(); 
        this.userDAO = new UserDAO();
        
        initComponents();
        
        boolean isAdminOrManager = currentUserRole.contains("ADMINISTRATOR") || currentUserRole.contains("MANAGER");
        if (isAdminOrManager && agentComboBox != null) {
            try {
                List<UserDTO> agents = userDAO.getUsersByRole("EMPLOYEE"); 
                for (UserDTO agent : agents) {
                    agentComboBox.addItem(agent); 
                }
            } catch (Exception e) {
                System.err.println("Error loading delivery agents: " + e.getMessage());
            }
        }
        
        loadDeliveryData();
        
        if (!isAdminOrManager) {
            addTableSelectionListener();
        }
    }

    private void initComponents() {
        setBackground(new java.awt.Color(220, 230, 250));
        
        // Title
        javax.swing.JLabel jLabel1 = new javax.swing.JLabel("DELIVERY MANAGEMENT");
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24));
        jLabel1.setForeground(new java.awt.Color(50, 50, 50));
        
        // Table Card
        javax.swing.JPanel tableCard = new RoundedPanel(20);
        tableCard.setLayout(new java.awt.BorderLayout());
        tableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        String[] columns = {"ID", "Product", "Agent", "Customer", "Delivery Date", "Status", "Signature"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        deliveryTable = new JTable(tableModel);
        TableStyler.styleTable(deliveryTable);
        
        javax.swing.JScrollPane jScrollPane1 = new javax.swing.JScrollPane(deliveryTable);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
        
        tableCard.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        
        // Control Panel
        boolean isAdminOrManager = currentUserRole.contains("ADMINISTRATOR") || currentUserRole.contains("MANAGER");
        
        javax.swing.JPanel controlCard = new RoundedPanel(20);
        controlCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        controlCard.setLayout(new java.awt.BorderLayout());
        
        if (isAdminOrManager) {
            javax.swing.JPanel formPanel = new javax.swing.JPanel();
            formPanel.setLayout(new javax.swing.BoxLayout(formPanel, javax.swing.BoxLayout.Y_AXIS));
            formPanel.setOpaque(false);
            
            javax.swing.JLabel formTitle = new javax.swing.JLabel("Create Assignment");
            formTitle.setFont(new java.awt.Font("Segoe UI", 1, 16));
            formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            agentComboBox = new JComboBox<>();
            agentComboBox.setFont(new java.awt.Font("Segoe UI", 0, 14));
            agentComboBox.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            
            inventoryIdField = new JTextField();
            inventoryIdField.setFont(new java.awt.Font("Segoe UI", 0, 14));
            inventoryIdField.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            
            customerNameField = new JTextField();
            customerNameField.setFont(new java.awt.Font("Segoe UI", 0, 14));
            customerNameField.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            
            deliveryDateField = new JTextField(new Date(System.currentTimeMillis()).toString());
            deliveryDateField.setFont(new java.awt.Font("Segoe UI", 0, 14));
            deliveryDateField.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            
            JButton createButton = new JButton("Create Assignment");
            createButton.setBackground(new java.awt.Color(65, 105, 225));
            createButton.setForeground(java.awt.Color.BLACK);
            createButton.setFont(new java.awt.Font("Segoe UI", 1, 12));
            createButton.setFocusPainted(false);
            createButton.setBorderPainted(false);
            createButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            createButton.setAlignmentX(Component.LEFT_ALIGNMENT);
            createButton.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            createButton.addActionListener(this::handleCreateDelivery);
            
            formPanel.add(formTitle);
            formPanel.add(Box.createVerticalStrut(20));
            addFormField(formPanel, "Agent:", agentComboBox);
            addFormField(formPanel, "Inventory ID:", inventoryIdField);
            addFormField(formPanel, "Customer:", customerNameField);
            addFormField(formPanel, "Date (YYYY-MM-DD):", deliveryDateField);
            formPanel.add(Box.createVerticalStrut(20));
            formPanel.add(createButton);
            
            controlCard.add(formPanel, java.awt.BorderLayout.NORTH);
        } else {
            javax.swing.JPanel updatePanel = new javax.swing.JPanel();
            updatePanel.setLayout(new javax.swing.BoxLayout(updatePanel, javax.swing.BoxLayout.Y_AXIS));
            updatePanel.setOpaque(false);
            
            javax.swing.JLabel updateTitle = new javax.swing.JLabel("Update Status");
            updateTitle.setFont(new java.awt.Font("Segoe UI", 1, 16));
            updateTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            infoLabel = new JLabel("Select a delivery");
            infoLabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
            infoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            statusComboBox = new JComboBox<>(new String[]{"Pending", "In Transit", "Delivered", "Failed"});
            statusComboBox.setFont(new java.awt.Font("Segoe UI", 0, 14));
            statusComboBox.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            
            signatureField = new JTextField();
            signatureField.setFont(new java.awt.Font("Segoe UI", 0, 14));
            signatureField.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            
            updateStatusButton = new JButton("Update Status");
            updateStatusButton.setBackground(new java.awt.Color(65, 105, 225));
            updateStatusButton.setForeground(java.awt.Color.BLACK);
            updateStatusButton.setFont(new java.awt.Font("Segoe UI", 1, 12));
            updateStatusButton.setFocusPainted(false);
            updateStatusButton.setBorderPainted(false);
            updateStatusButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            updateStatusButton.setAlignmentX(Component.LEFT_ALIGNMENT);
            updateStatusButton.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
            updateStatusButton.setEnabled(false);
            updateStatusButton.addActionListener(this::handleUpdateStatus);
            
            updatePanel.add(updateTitle);
            updatePanel.add(Box.createVerticalStrut(20));
            updatePanel.add(infoLabel);
            updatePanel.add(Box.createVerticalStrut(15));
            addFormField(updatePanel, "Status:", statusComboBox);
            addFormField(updatePanel, "Signature:", signatureField);
            updatePanel.add(Box.createVerticalStrut(20));
            updatePanel.add(updateStatusButton);
            
            controlCard.add(updatePanel, java.awt.BorderLayout.NORTH);
        }
        
        // Main Layout - matching ProductPage proportions
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(tableCard, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
                        .addGap(20, 20, 20)
                        .addComponent(controlCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(controlCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tableCard))
                .addGap(20, 20, 20))
        );
    }
    
    private void addFormField(JPanel panel, String label, JComponent field) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lbl);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        panel.add(Box.createVerticalStrut(15));
    }

    private void addTableSelectionListener() {
        deliveryTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && deliveryTable.getSelectedRow() != -1) {
                int selectedRow = deliveryTable.getSelectedRow();
                try {
                    int deliveryId = (int) tableModel.getValueAt(selectedRow, 0); 
                    String currentStatus = (String) tableModel.getValueAt(selectedRow, 5);
                    String currentSignature = (String) tableModel.getValueAt(selectedRow, 6);
                    
                    infoLabel.setText("Delivery ID: " + deliveryId);
                    statusComboBox.setSelectedItem(currentStatus);
                    signatureField.setText((currentSignature == null || currentSignature.equalsIgnoreCase("N/A")) ? "" : currentSignature); 
                    updateStatusButton.setEnabled(true);
                } catch (Exception ex) {
                     System.err.println("Error reading row: " + ex.getMessage());
                     updateStatusButton.setEnabled(false);
                }
            } else {
                updateStatusButton.setEnabled(false);
                infoLabel.setText("Select a delivery");
                signatureField.setText("");
            }
        });
    }

    public void loadDeliveryData() {
        tableModel.setRowCount(0); 
        ArrayList<DeliveryDAO.DeliveryDetail> deliveryList; 
        
        boolean isManagerOrAdmin = currentUserRole.contains("MANAGER") || currentUserRole.contains("ADMINISTRATOR");
        
        if (isManagerOrAdmin) {
            deliveryList = deliveryDAO.getAllDeliveryDetails(); 
        } else {
            deliveryList = deliveryDAO.getDeliveriesByAgentId(currentUserId);
        }

        for (DeliveryDAO.DeliveryDetail detail : deliveryList) {
            tableModel.addRow(detail.toArray());
        }
    }
    
    private void handleUpdateStatus(ActionEvent event) {
        int selectedRow = deliveryTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a delivery to update.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int deliveryId = (int) tableModel.getValueAt(selectedRow, 0);
        String newStatus = (String) statusComboBox.getSelectedItem();
        String signature = signatureField.getText().trim();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            String.format("Confirm Status Change for Delivery ID %d?\nNew Status: %s", deliveryId, newStatus),
            "Confirm Status Update", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (deliveryDAO.updateDeliveryStatus(deliveryId, newStatus, signature)) {
                JOptionPane.showMessageDialog(this, "Delivery status updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadDeliveryData(); 
                deliveryTable.clearSelection();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update status.", "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void handleCreateDelivery(ActionEvent event) {
        try {
            String invIdText = inventoryIdField.getText().trim();
            if (invIdText.isEmpty()) {
                 JOptionPane.showMessageDialog(this, "Inventory ID is required.", "Input Error", JOptionPane.ERROR_MESSAGE);
                 return;
            }
            int inventoryId = Integer.parseInt(invIdText);
            
            String customerName = customerNameField.getText().trim();
            if (customerName.isEmpty()) {
                 JOptionPane.showMessageDialog(this, "Customer Name is required.", "Input Error", JOptionPane.ERROR_MESSAGE);
                 return;
            }

            java.sql.Date deliverySqlDate = java.sql.Date.valueOf(deliveryDateField.getText().trim()); 
            UserDTO selectedAgent = (UserDTO) agentComboBox.getSelectedItem();
            
            if (selectedAgent == null) {
                JOptionPane.showMessageDialog(this, "Please select a delivery agent.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int agentId = selectedAgent.getID(); 
            boolean success = deliveryDAO.addDelivery(inventoryId, agentId, customerName, deliverySqlDate);
            
            if (success) {
                JOptionPane.showMessageDialog(this, "Delivery assignment created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadDeliveryData();
                inventoryIdField.setText("");
                customerNameField.setText("");
                deliveryDateField.setText(new Date(System.currentTimeMillis()).toString());
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create assignment. Check inventory ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Inventory ID must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
             JOptionPane.showMessageDialog(this, "Date format must be YYYY-MM-DD.", "Date Format Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    // Custom Rounded Panel
    class RoundedPanel extends javax.swing.JPanel {
        private int radius = 15;
        private java.awt.Color backgroundColor = java.awt.Color.WHITE;

        public RoundedPanel(int radius) {
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(java.awt.Graphics g) {
            super.paintComponent(g);
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            
            g2.setColor(new java.awt.Color(200, 200, 200));
            g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, radius, radius);

            g2.setColor(backgroundColor);
            g2.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, radius, radius);
        }
    }
}