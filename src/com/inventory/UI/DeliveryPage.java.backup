package com.inventory.UI;

import com.inventory.DAO.DeliveryDAO;
import com.inventory.DAO.DeliveryDAO.DeliveryDetail;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

/**
 * Delivery Management Panel
 */
public class Delivery extends JPanel {
    private JTable deliveryTable;
    private DefaultTableModel tableModel;
    private DeliveryDAO deliveryDAO;
    private int currentUserId;
    private String currentUserRole; // ADMINISTRATOR or EMPLOYEE
    
    private JButton updateStatusButton;
    private JComboBox<String> statusComboBox;
    private JTextField signatureField;
    private JLabel infoLabel;

    public Delivery(int userId, String userRole) {
        this.currentUserId = userId;
        this.currentUserRole = userRole;
        this.deliveryDAO = new DeliveryDAO();
        
        initializeUI();
        loadDeliveryData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Title
        String viewType = currentUserRole.equals("ADMINISTRATOR") ? "All Records" : "My Deliveries";
        JLabel titleLabel = new JLabel("Delivery Management - " + viewType);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(new Color(41, 128, 185));
        add(titleLabel, BorderLayout.NORTH);

        // Table
        String[] columnNames = {"ID", "Date", "Customer Name", "Product", "Agent", "Status", "Signature Notes"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        deliveryTable = new JTable(tableModel);
        deliveryTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        deliveryTable.setRowHeight(28);
        deliveryTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        JScrollPane scrollPane = new JScrollPane(deliveryTable);
        add(scrollPane, BorderLayout.CENTER);

        // Control Panel (only for EMPLOYEE)
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        controlPanel.setBackground(new Color(213, 219, 219));
        controlPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(41, 128, 185)),
                "Update Selected Delivery Status",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(41, 128, 185)
        ));

        infoLabel = new JLabel("Selected Delivery ID: N/A");
        infoLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        controlPanel.add(infoLabel);

        statusComboBox = new JComboBox<>(new String[]{"Pending", "Delivered", "Failed"});
        statusComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        controlPanel.add(new JLabel("New Status:"));
        controlPanel.add(statusComboBox);

        signatureField = new JTextField(18);
        signatureField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        signatureField.setToolTipText("Enter customer signature or notes");
        controlPanel.add(new JLabel("Signature/Notes:"));
        controlPanel.add(signatureField);

        updateStatusButton = new JButton("Update Status");
        updateStatusButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        updateStatusButton.setBackground(new Color(46, 204, 113));
        updateStatusButton.setForeground(Color.WHITE);
        updateStatusButton.addActionListener(this::handleUpdateStatus);
        updateStatusButton.setEnabled(false);
        controlPanel.add(updateStatusButton);

        deliveryTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && deliveryTable.getSelectedRow() != -1) {
                int selectedRow = deliveryTable.getSelectedRow();
                int deliveryId = (int) tableModel.getValueAt(selectedRow, 0);
                String currentStatus = (String) tableModel.getValueAt(selectedRow, 5);

                infoLabel.setText("Selected Delivery ID: " + deliveryId);
                statusComboBox.setSelectedItem(currentStatus);
                signatureField.setText("");
                updateStatusButton.setEnabled(true);
            } else {
                updateStatusButton.setEnabled(false);
                infoLabel.setText("Selected Delivery ID: N/A");
            }
        });

        if (currentUserRole.equals("EMPLOYEE")) {
            add(controlPanel, BorderLayout.SOUTH);
        }
    }

    private void loadDeliveryData() {
        tableModel.setRowCount(0);
        ArrayList<DeliveryDetail> deliveryList;

        if (currentUserRole.equals("ADMINISTRATOR")) {
            deliveryList = deliveryDAO.getAllDeliveryDetails();
        } else if (currentUserRole.equals("EMPLOYEE")) {
            deliveryList = deliveryDAO.getDeliveriesByAgentId(currentUserId);
        } else {
            return;
        }

        for (DeliveryDetail detail : deliveryList) {
            tableModel.addRow(detail.toArray());
        }
    }

    private void handleUpdateStatus(ActionEvent event) {
        int selectedRow = deliveryTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a delivery.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int deliveryId = (int) tableModel.getValueAt(selectedRow, 0);
        String newStatus = (String) statusComboBox.getSelectedItem();
        String signature = signatureField.getText().trim();

        if (newStatus.equals("Delivered") && signature.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Signature is required for Delivered status.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Update Delivery ID " + deliveryId + "?\nStatus: " + newStatus + "\nSignature: " +
                        (signature.isEmpty() ? "None" : signature),
                "Confirm Update",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (deliveryDAO.updateDeliveryStatus(deliveryId, newStatus, signature)) {
                JOptionPane.showMessageDialog(this, "Delivery updated.", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadDeliveryData();
                signatureField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Update failed.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
