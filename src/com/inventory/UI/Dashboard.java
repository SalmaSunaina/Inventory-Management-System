package com.inventory.UI;

import com.inventory.DAO.ProductDAO;
import com.inventory.DAO.UserDAO;
import com.inventory.DTO.ProductDTO;
import com.inventory.DTO.UserDTO;
import com.inventory.Database.ConnectionFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author asjad
 */

// Main frame for the application after successful login
public class Dashboard extends javax.swing.JFrame {

    // --- Custom Fields ---
    CardLayout layout;
    String userSelect;
    String username;
    UserDTO userDTO;
    // We added this field to hold the user's unique ID.
    private int currentUserId;
    // Low stock notification
    private JPanel notificationPanel;
    private List<String> lowStockItems; 
    LocalDateTime outTime;
    // Store HomePage instance for refreshing
    private HomePageModern homePage;

    /**
     * Creates new form Dashboard
     */
    public Dashboard(String username, String userType, UserDTO userDTO) {
        // Initialize UI components (auto-generated code section)
        initComponents();

        // 1. Get the User ID from the DTO
        // Assuming your UserDTO has a getter for the user's ID (e.g., getID())
        // This is the CRITICAL change to retrieve the correct ID (20 for Trial Employee)
        try {
            this.currentUserId = userDTO.getID();
        } catch (Exception e) {
            System.err.println("Error retrieving User ID from DTO: " + e.getMessage());
            this.currentUserId = 0; // Fallback to 0 if DTO is null or ID is missing
        }
        
        // --- Setup Panel and Layout ---
        navPanel.setVisible(false);
        menuPanel.setVisible(true);
        layout = new CardLayout();
        userSelect = userType;
        this.username = username;
        this.userDTO = userDTO;
        if("EMPLOYEE".equalsIgnoreCase(userType))
            notForEmployee();
        currentUserSession();

        // Panel Layout set to Card Layout to allow switching between different sections
        displayPanel.setLayout(layout);
        // Note: For this code to compile, you must have all these Page classes available.
        // Store HomePageModern instance
        HomePageModern homePage = new HomePageModern(username);
        this.homePage = homePage;
        displayPanel.add("Home", homePage);
        displayPanel.add("Users", new UsersPage());
        displayPanel.add("Customers", new CustomerPage());
        displayPanel.add("Products", new ProductPage(username, this));
        displayPanel.add("Suppliers", new SupplierPage());
        displayPanel.add("Current Stock", new CurrentStockPage(username));
        displayPanel.add("Sales", new SalesPage(username, this));
        displayPanel.add("Purchase", new PurchasePage(this));
        
        // 2. CORRECTION: Pass the actual User ID to DeliveryPage
        // The currentUserId variable now holds the user's actual ID (e.g., 20)
        displayPanel.add("Delivery", new DeliveryPage(currentUserId, userSelect)); 
        
        displayPanel.add("Logs", new UserLogsPage());

        // --- Window Closing Listener for Session Logging ---
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                outTime = LocalDateTime.now();
                userDTO.setOutTime(String.valueOf(outTime));
                userDTO.setUsername(username);
                new UserDAO().addUserLogin(userDTO);
                super.windowClosing(e);
            }
        });

        setTitle("Inventory Manager");
        setVisible(true);
        
        // Load low stock alerts for administrators
        if ("ADMINISTRATOR".equalsIgnoreCase(userType)) {
            loadLowStockAlerts();
        }
    }

    // --- Refresh Daily Summary ---
    public void refreshDailySummary() {
        if (homePage != null) {
            homePage.loadDailySummary();
        }
        // Also refresh low stock alerts
        if ("ADMINISTRATOR".equalsIgnoreCase(userDTO.getUserType())) {
            loadLowStockAlerts();
        }
    }

    // Methods to display different sections in the mainframe
    public void addHomePage(){
        layout.show(displayPanel, "Home");
    }
    public void addUsersPage() {
        layout.show(displayPanel, "Users");
    }
    public void addCustPage() {
        layout.show(displayPanel, "Customers");
    }
    public void addProdPage() {
        layout.show(displayPanel, "Products");
    }
    public void addSuppPage() {
        layout.show(displayPanel, "Suppliers");
    }
    public void addStockPage() {
        layout.show(displayPanel, "Current Stock");
    }
    public void addSalesPage() {
        layout.show(displayPanel, "Sales");
    }
    public void addPurchasePage() {
        layout.show(displayPanel, "Purchase");
    }
    public void addDeliveryPage() { // *** NEW: METHOD FOR DELIVERY PAGE ***
        layout.show(displayPanel, "Delivery");
    }
    public void addLogsPage() {
        layout.show(displayPanel, "Logs");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     * * NOTE: This section contains the auto-generated code and is left as-is
     * based on your input structure to maintain compatibility with your GUI builder.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        menuPanel = new javax.swing.JPanel();
        menuButton = new javax.swing.JButton();
        navPanel = new javax.swing.JPanel();
        homeButton = new javax.swing.JButton();
        prodButton = new javax.swing.JButton();
        stockButton = new javax.swing.JButton();
        custButton = new javax.swing.JButton();
        suppButton = new javax.swing.JButton();
        salesButton = new javax.swing.JButton();
        usersButton = new javax.swing.JButton();
        purchaseButton = new javax.swing.JButton();
        deliveryButton = new javax.swing.JButton(); 
        logsButton = new javax.swing.JButton();
        displayPanel = new javax.swing.JPanel();
        userPanel = new javax.swing.JPanel();
        nameLabel = new javax.swing.JLabel();
        notificationPanel = createNotificationBell(); // Create notification bell
        logoutButton = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Inventory Manager");
        setBounds(new java.awt.Rectangle(400, 100, 0, 0));

        // --- Sidebar Colors ---
        Color sidebarColor = new Color(65, 105, 225); // Royal Blue
        Color sidebarTextColor = Color.BLACK; // Changed to BLACK for visibility

        menuPanel.setPreferredSize(new java.awt.Dimension(200, 60)); // Wider sidebar
        menuPanel.setBackground(sidebarColor);

        menuButton.setFont(new java.awt.Font("Segoe UI", 1, 18)); 
        menuButton.setText("MENU"); // Brand Name
        menuButton.setIcon(null); // Remove icon for now or use a brand logo
        menuButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        menuButton.setBackground(sidebarColor);
        menuButton.setForeground(sidebarTextColor);
        menuButton.setBorderPainted(false);
        menuButton.setFocusPainted(false);
        menuButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout menuPanelLayout = new javax.swing.GroupLayout(menuPanel);
        menuPanel.setLayout(menuPanelLayout);
        menuPanelLayout.setHorizontalGroup(
            menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(menuButton, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                .addContainerGap())
        );
        menuPanelLayout.setVerticalGroup(
            menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(menuButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        navPanel.setBorder(null);
        navPanel.setBackground(sidebarColor);

        // Helper to style sidebar buttons
        styleSidebarButton(homeButton, "Dashboard", sidebarColor, sidebarTextColor);
        styleSidebarButton(prodButton, "Products", sidebarColor, sidebarTextColor);
        styleSidebarButton(stockButton, "Current Stock", sidebarColor, sidebarTextColor);
        styleSidebarButton(custButton, "Customers", sidebarColor, sidebarTextColor);
        styleSidebarButton(suppButton, "Suppliers", sidebarColor, sidebarTextColor);
        styleSidebarButton(salesButton, "Sales", sidebarColor, sidebarTextColor);
        styleSidebarButton(usersButton, "Users", sidebarColor, sidebarTextColor);
        styleSidebarButton(purchaseButton, "Purchase", sidebarColor, sidebarTextColor);
        styleSidebarButton(deliveryButton, "Delivery", sidebarColor, sidebarTextColor);
        styleSidebarButton(logsButton, "User Logs", sidebarColor, sidebarTextColor);

        // Add Actions
        homeButton.addActionListener(evt -> homeButtonActionPerformed(evt));
        prodButton.addActionListener(evt -> prodButtonActionPerformed(evt));
        stockButton.addActionListener(evt -> stockButtonActionPerformed(evt));
        custButton.addActionListener(evt -> custButtonActionPerformed(evt));
        suppButton.addActionListener(evt -> suppButtonActionPerformed(evt));
        salesButton.addActionListener(evt -> salesButtonActionPerformed(evt));
        usersButton.addActionListener(evt -> usersButtonActionPerformed(evt));
        purchaseButton.addActionListener(evt -> purchaseButtonActionPerformed(evt));
        deliveryButton.addActionListener(evt -> deliveryButtonActionPerformed(evt));
        logsButton.addActionListener(evt -> logsButtonActionPerformed(evt));

        javax.swing.GroupLayout navPanelLayout = new javax.swing.GroupLayout(navPanel);
        navPanel.setLayout(navPanelLayout);
        navPanelLayout.setHorizontalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(homeButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(prodButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stockButton, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                    .addComponent(custButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(suppButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(salesButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(usersButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(purchaseButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(deliveryButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(logsButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        navPanelLayout.setVerticalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(homeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(prodButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(stockButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(custButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(suppButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(salesButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(purchaseButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(deliveryButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(usersButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(logsButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        displayPanel.setLayout(new java.awt.CardLayout());
        displayPanel.setBackground(new Color(244, 247, 254)); // Light Gray Content BG

        // --- Header Styling ---
        userPanel.setBackground(Color.WHITE);
        userPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230))); // Bottom border

        nameLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); 
        nameLabel.setForeground(new Color(50, 50, 50));
        nameLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/inventory/UI/Icons/user_icon_150670.png"))); 
        nameLabel.setText("User: ");

        logoutButton.setIcon(null); 
        logoutButton.setText("Logout");
        logoutButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logoutButton.setFont(new java.awt.Font("Segoe UI", 0, 12));
        logoutButton.setBackground(new Color(255, 255, 255));
        logoutButton.setForeground(new Color(100, 100, 100));
        logoutButton.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(200, 200, 200)));
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout userPanelLayout = new javax.swing.GroupLayout(userPanel);
        userPanel.setLayout(userPanelLayout);
        userPanelLayout.setHorizontalGroup(
            userPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userPanelLayout.createSequentialGroup()
                .addContainerGap(401, Short.MAX_VALUE)
                .addComponent(nameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(notificationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(logoutButton, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        userPanelLayout.setVerticalGroup(
            userPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(userPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(nameLabel)
                    .addComponent(notificationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(logoutButton, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(navPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(menuPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(displayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(userPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(userPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(menuPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE))
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(displayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(navPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        // setJMenuBar(jMenuBar1); // Optional: Hide standard menu bar for cleaner look

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }

    private void styleSidebarButton(javax.swing.JButton btn, String text, Color bg, Color fg) {
        btn.setText(text);
        btn.setBackground(Color.WHITE); // Changed to WHITE background for buttons
        btn.setForeground(fg);
        btn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // Bold font
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        // Add hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(230, 230, 230));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.WHITE);
            }
        });
    }// </editor-fold>//GEN-END:initComponents

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        int opt = JOptionPane.showConfirmDialog(
                null,
                "<html>Are you sure you want to logout?<br>You will have to login again.<html>",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
        // Note: For GUI applications, you should use a custom modal instead of JOptionPane for better control, 
        // but since you are using it throughout, I will keep it consistent here.
        if (opt==JOptionPane.YES_OPTION){
            outTime = LocalDateTime.now();
            userDTO.setOutTime(String.valueOf(outTime));
            userDTO.setUsername(username);
            new UserDAO().addUserLogin(userDTO);
            dispose();
            LoginPage logPage = new LoginPage();
            logPage.setVisible(true);
        }
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void usersButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usersButtonActionPerformed
        addUsersPage();
    }//GEN-LAST:event_usersButtonActionPerformed

    private void salesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesButtonActionPerformed
        addSalesPage();
    }//GEN-LAST:event_salesButtonActionPerformed

    private void suppButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_suppButtonActionPerformed
        addSuppPage();
    }//GEN-LAST:event_suppButtonActionPerformed

    private void custButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_custButtonActionPerformed
        addCustPage();
    }//GEN-LAST:event_custButtonActionPerformed

    private void stockButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockButtonActionPerformed
        addStockPage();
    }//GEN-LAST:event_stockButtonActionPerformed

    private void prodButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prodButtonActionPerformed
        addProdPage();
    }//GEN-LAST:event_prodButtonActionPerformed

    private void homeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeButtonActionPerformed
        //dispose();
        addHomePage();
    }//GEN-LAST:event_homeButtonActionPerformed

    private void menuButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuButtonActionPerformed
        navPanel.setVisible(!navPanel.isVisible());
    }//GEN-LAST:event_menuButtonActionPerformed

    private void purchaseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_purchaseButtonActionPerformed
        addPurchasePage();
    }//GEN-LAST:event_purchaseButtonActionPerformed
    
    // *** NEW: DELIVERY BUTTON ACTION LISTENER ***
    private void deliveryButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deliveryButtonActionPerformed
        addDeliveryPage();
    }//GEN-LAST:event_deliveryButtonActionPerformed
    // *** END NEW ***

    private void logsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logsButtonActionPerformed
        addLogsPage();
    }//GEN-LAST:event_logsButtonActionPerformed

    // Method to display the user currently logged in
    public void currentUserSession() {
        // You are calling UserDAO here, but the ID should already be in userDTO from login
        // Let's ensure the full name is set.
        new UserDAO().getFullName(userDTO, username); 
        nameLabel.setText("User: " + userDTO.getFullName() + " ("+userSelect+")");
    }

    // Allows only the ADMINISTRATOR type user to view and manipulate 'Users' and 'User Logs'
    public void notForEmployee(){
        navPanel.remove(usersButton);
        navPanel.remove(logsButton);
        //navPanel.remove(salesButton);
    }
    
    // Load low stock alerts
    private void loadLowStockAlerts() {
        try {
            ProductDAO productDAO = new ProductDAO();
            lowStockItems = productDAO.getLowStockProducts();
            updateNotificationBadge();
        } catch (Exception e) {
            System.err.println("Error loading low stock alerts: " + e.getMessage());
            lowStockItems = new ArrayList<>();
        }
    }
    
    // Create notification bell with badge
    private JPanel createNotificationBell() {
        JPanel bellPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw bell icon (simple bell shape)
                g2.setColor(new Color(100, 100, 100));
                g2.setStroke(new BasicStroke(2));
                
                // Bell body
                g2.drawArc(8, 5, 16, 16, 0, -180);
                g2.drawLine(8, 13, 6, 18);
                g2.drawLine(24, 13, 26, 18);
                g2.drawLine(6, 18, 26, 18);
                
                // Bell clapper
                g2.fillOval(14, 20, 4, 4);
                
                // Badge (if there are low stock items)
                if (lowStockItems != null && !lowStockItems.isEmpty()) {
                    g2.setColor(new Color(220, 53, 69)); // Red
                    g2.fillOval(20, 2, 16, 16);
                    
                    g2.setColor(Color.WHITE);
                    g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
                    String count = String.valueOf(Math.min(lowStockItems.size(), 99));
                    FontMetrics fm = g2.getFontMetrics();
                    int textWidth = fm.stringWidth(count);
                    g2.drawString(count, 28 - textWidth/2, 13);
                }
            }
        };
        
        bellPanel.setPreferredSize(new Dimension(40, 35));
        bellPanel.setOpaque(false);
        bellPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add click listener
        bellPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                showLowStockDialog();
            }
        });
        
        // Add tooltip
        updateNotificationTooltip(bellPanel);
        
        return bellPanel;
    }
    
    // Update notification badge
    private void updateNotificationBadge() {
        if (notificationPanel != null) {
            notificationPanel.repaint();
            updateNotificationTooltip(notificationPanel);
        }
    }
    
    // Update tooltip
    private void updateNotificationTooltip(JPanel panel) {
        if (lowStockItems == null || lowStockItems.isEmpty()) {
            panel.setToolTipText("No low stock alerts");
        } else {
            StringBuilder tooltip = new StringBuilder("<html><b>Low Stock Alerts (" + lowStockItems.size() + "):</b><br>");
            int count = Math.min(lowStockItems.size(), 3);
            for (int i = 0; i < count; i++) {
                tooltip.append(lowStockItems.get(i)).append("<br>");
            }
            if (lowStockItems.size() > 3) {
                tooltip.append("... and ").append(lowStockItems.size() - 3).append(" more<br>");
            }
            tooltip.append("<i>Click to see details</i></html>");
            panel.setToolTipText(tooltip.toString());
        }
    }
    
    // Show low stock dialog
    private void showLowStockDialog() {
        if (lowStockItems == null || lowStockItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No low stock items currently.", 
                "Low Stock Alerts", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Create dialog
        JDialog dialog = new JDialog(this, "Low Stock Alerts", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(220, 53, 69));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel titleLabel = new JLabel("⚠ Low Stock Alert ("+lowStockItems.size()+" items)");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        // Content
        JTextArea contentArea = new JTextArea();
        contentArea.setEditable(false);
        contentArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        StringBuilder content = new StringBuilder();
        for (int i = 0; i < lowStockItems.size(); i++) {
            content.append((i + 1)).append(". ").append(lowStockItems.get(i)).append("\n");
        }
        contentArea.setText(content.toString());
        
        JScrollPane scrollPane = new JScrollPane(contentArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton goToProductsButton = new JButton("Go to Products");
        goToProductsButton.setBackground(new Color(65, 105, 225));
        goToProductsButton.setForeground(Color.BLACK);
        goToProductsButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        goToProductsButton.setFocusPainted(false);
        goToProductsButton.setBorderPainted(false);
        goToProductsButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        goToProductsButton.addActionListener(e -> {
            dialog.dispose();
            addProdPage();
        });
        
        JButton closeButton = new JButton("Close");
        closeButton.setBackground(new Color(240, 240, 240));
        closeButton.setForeground(Color.BLACK);
        closeButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(goToProductsButton);
        buttonPanel.add(closeButton);
        
        dialog.add(headerPanel, BorderLayout.NORTH);
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setVisible(true);
    }

public Dashboard(UserDTO userDTO) {
    initComponents();

    ProductDAO dao = new ProductDAO();
    List<String> lowStock = dao.getLowStockProducts();

    System.out.println("Low Stock List in Dashboard = " + lowStock);

    if (userDTO.getUserType().equalsIgnoreCase("ADMINISTRATOR") 
            && lowStock != null && !lowStock.isEmpty()) {
System.out.println("User type = " + userDTO.getUserType());

        StringBuilder msg = new StringBuilder("⚠ LOW STOCK ALERT ⚠\n\n");

        for (String entry : lowStock) {
            msg.append(entry).append("\n");
        }

        JOptionPane.showMessageDialog(
                this,
                msg.toString(),
                "Low Stock Alert",
                JOptionPane.WARNING_MESSAGE
        );
    }
}


//     initComponents();
//     this.userDTO = userDTO;

//     ProductDAO dao = new ProductDAO();
//     List<ProductDTO> lowStock = dao.getLowStockProducts();

//     if (userDTO.getUserType().equals("ADMINISTRATOR") && !lowStock.isEmpty()) {

//         StringBuilder msg = new StringBuilder("⚠ LOW STOCK ALERT ⚠\n\n");

//         for (ProductDTO p : lowStock) {
//             msg.append(p.getProdName())
//                .append(" → Qty: ").append(p.getQuantity())
//                .append(" / Reorder Level: ").append(p.getReorderLevel())
//                .append("\n");
//         }

//         JOptionPane.showMessageDialog(this, msg.toString(), "Low Stock Alert", JOptionPane.WARNING_MESSAGE);
//     }
 


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton custButton;
    private javax.swing.JButton deliveryButton; // *** NEW: DELIVERY BUTTON DECLARATION ***
    private javax.swing.JPanel displayPanel;
    private javax.swing.JButton homeButton;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton logsButton;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JButton menuButton;
    private javax.swing.JPanel menuPanel;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JPanel navPanel;
    private javax.swing.JButton prodButton;
    private javax.swing.JButton purchaseButton;
    private javax.swing.JButton salesButton;
    private javax.swing.JButton stockButton;
    private javax.swing.JButton suppButton;
    private javax.swing.JPanel userPanel;
    private javax.swing.JButton usersButton;
    // End of variables declaration//GEN-END:variables
}