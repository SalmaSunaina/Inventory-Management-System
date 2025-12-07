package com.inventory.UI;

import com.inventory.DAO.UserDAO;
import com.inventory.DAO.ProductDAO;
import com.inventory.DAO.ReportDAO;
import com.inventory.DAO.DeliveryDAO;
import com.inventory.DTO.UserDTO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.util.List;

/**
 * Modern HomePage with enhanced UI - NO .form file dependency
 */
public class HomePageModern extends javax.swing.JPanel {

    private javax.swing.JLabel welcomeLabel;
    private javax.swing.JLabel lowStockLabel;
    private javax.swing.JPanel alertPanel;
    
    // Daily Summary Components
    private javax.swing.JPanel summaryCard;
    private javax.swing.JLabel lowStockCountLabel;
    private javax.swing.JLabel pendingDeliveriesCountLabel;
    private javax.swing.JLabel newDeliveriesCountLabel;
    private javax.swing.JLabel newConsignmentsCountLabel;

    public HomePageModern(String username) {
        initComponents();

        // Set welcome name
        UserDAO userDAO = new UserDAO();
        UserDTO userDTO = userDAO.getUserDetails(username);

        if (userDTO != null) {
            welcomeLabel.setText("Welcome, " + userDTO.getFullName());
        }

        // Low stock alert for administrators
        try {
            UserDTO fullUser = userDAO.getUserDetails(username);

            if (fullUser != null &&
                    fullUser.getUserType().equalsIgnoreCase("ADMINISTRATOR")) {

                ProductDAO dao = new ProductDAO();
                List<String> lowStock = dao.getLowStockProducts();

                if (lowStock != null && !lowStock.isEmpty()) {
                    alertPanel.setVisible(true);

                    StringBuilder msg = new StringBuilder("<html>");
                    msg.append("<b style='font-size:14px;color:#d32f2f;'>LOW STOCK ALERT</b><br><br>");

                    for (String item : lowStock) {
                        msg.append("• ").append(item).append("<br>");
                    }

                    msg.append("</html>");
                    lowStockLabel.setText(msg.toString());
                } else {
                    alertPanel.setVisible(false);
                }
                
                // Load data for summary card if it exists
                if (summaryCard != null) {
                    loadDailySummary();
                }
            } else {
                alertPanel.setVisible(false);
                if (summaryCard != null) summaryCard.setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
            alertPanel.setVisible(false);
        }
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));

        // Main scroll pane for entire content
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);
        
        // Set a reasonable preferred size for the scroll pane
        scrollPane.setPreferredSize(new Dimension(1000, 700));

        // Main content panel - Must implement Scrollable to track viewport width
        // This will now ONLY hold the scrollable content (Hero, Features, Logos)
        JPanel scrollableContent = new ScrollablePanel();
        scrollableContent.setLayout(new BoxLayout(scrollableContent, BoxLayout.Y_AXIS));
        scrollableContent.setBackground(new Color(245, 245, 250));
        
        // Top Section (Hero only) with Background Image
        JPanel topSection = createTopSection(scrollPane);
        scrollableContent.add(topSection);
        
        // Add spacing between sections
        scrollableContent.add(Box.createVerticalStrut(30));

        // Features Section (Below Background)
        JPanel featuresPanel = createFeaturesSection();
        // Wrap in a container to constrain width to 1400px (Wider) and center it
        JPanel featuresContainer = new JPanel();
        featuresContainer.setLayout(new BoxLayout(featuresContainer, BoxLayout.Y_AXIS));
        featuresContainer.setOpaque(false);
        featuresContainer.setMaximumSize(new Dimension(1400, 1000)); // Increased width for "horizontally big" look
        featuresContainer.add(featuresPanel);
        featuresContainer.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollableContent.add(featuresContainer);
        
        // Add spacing
        scrollableContent.add(Box.createVerticalStrut(30));
        
        // Daily Summary Section (Below Features)
        if (summaryCard != null) {
            JPanel summaryContainer = new JPanel();
            summaryContainer.setLayout(new BoxLayout(summaryContainer, BoxLayout.Y_AXIS));
            summaryContainer.setOpaque(false);
            summaryContainer.setMaximumSize(new Dimension(1000, 300));
            summaryContainer.add(summaryCard);
            summaryContainer.setAlignmentX(Component.CENTER_ALIGNMENT);
            scrollableContent.add(summaryContainer);
            scrollableContent.add(Box.createVerticalStrut(30));
        }

        // Company Logos Section
        JPanel logosPanel = createLogosSection();
        scrollableContent.add(logosPanel);
        
        // Add spacing at bottom of scrollable content so it doesn't look cramped against footer
        scrollableContent.add(Box.createVerticalStrut(30));

        // Footer Section - Created here but added to MAIN layout, not scroll pane
        JPanel footerPanel = createFooterSection();

        // Set the scrollable content as the viewport view
        scrollPane.setViewportView(scrollableContent);
        
        // Add ScrollPane to Center (takes all remaining space)
        add(scrollPane, BorderLayout.CENTER);
        
        // Add Footer to South (Fixed at bottom)
        add(footerPanel, BorderLayout.SOUTH);

        // Initialize alert components
        welcomeLabel = new JLabel();
        lowStockLabel = new JLabel();
        alertPanel = new JPanel();
    }

    // Custom panel that forces width to match viewport (fixes background stretch)
    private class ScrollablePanel extends JPanel implements Scrollable {
        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 20;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 100;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true; // Force full width
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    // Wrapper panel for Hero and Features to share the background image
    private JPanel createTopSection(JScrollPane scrollPane) {
        JPanel topPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Load and draw background image
                java.net.URL imgURL = getClass().getResource("/com/inventory/UI/Icons/warehouse_bg.png");
                if (imgURL != null) {
                    ImageIcon icon = new ImageIcon(imgURL);
                    Image img = icon.getImage();
                    g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
                    
                    // Semi-transparent overlay
                    g.setColor(new Color(255, 255, 255, 100));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        // Use GridBagLayout to center the content wrapper within the full-width background
        topPanel.setLayout(new GridBagLayout());
        
        // Initial height - use screen height as fallback
        int screenHeight = Toolkit.getDefaultToolkit().getScreenSize().height;
        int initialHeight = screenHeight - 100;
        
        topPanel.setPreferredSize(new Dimension(Integer.MAX_VALUE, initialHeight));
        topPanel.setMinimumSize(new Dimension(800, 600)); // Minimum reasonable height
        topPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        
        // Dynamic resizing to match viewport height (100vh)
        if (scrollPane != null) {
            scrollPane.getViewport().addComponentListener(new java.awt.event.ComponentAdapter() {
                @Override
                public void componentResized(java.awt.event.ComponentEvent e) {
                    int viewportHeight = scrollPane.getViewport().getHeight();
                    if (viewportHeight > 0) {
                        topPanel.setPreferredSize(new Dimension(Integer.MAX_VALUE, viewportHeight));
                        topPanel.revalidate();
                    }
                }
            });
        }
        
        // Content Wrapper to constrain width for laptop screens
        JPanel contentWrapper = new JPanel();
        contentWrapper.setLayout(new BoxLayout(contentWrapper, BoxLayout.Y_AXIS));
        contentWrapper.setOpaque(false);
        
        // Add Hero to wrapper
        JPanel hero = createHeroSection();
        hero.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentWrapper.add(hero);
        
        // Add wrapper to topPanel with GridBagConstraints for proper centering
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        topPanel.add(contentWrapper, gbc);
        
        return topPanel;
    }

    private JPanel createHeroSection() {
        JPanel hero = new JPanel();
        hero.setLayout(new GridBagLayout()); // Use GridBagLayout for precise centering
        hero.setOpaque(false); // Make transparent to show background

        // Container for welcome message and subtitle
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        // Welcome Label
        welcomeLabel = new JLabel("Welcome to Inventory Management System");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcomeLabel.setForeground(StyleConstants.PRIMARY_COLOR);
        welcomeLabel.setForeground(StyleConstants.PRIMARY_COLOR);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Daily Summary Card - Added here for visibility
        summaryCard = createDailySummaryCard();
        summaryCard.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle - directly below welcome message
        JLabel subtitle = new JLabel("<html><center>Streamline your stock tracking, product listing, supplier management,<br>and real-time inventory updates all in one powerful platform.</center></html>");
        subtitle.setFont(StyleConstants.SUBHEADER_FONT);
        subtitle.setForeground(new Color(50, 50, 50));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Alert Panel for low stock
        alertPanel = new JPanel();
        alertPanel.setBackground(new Color(255, 243, 224));
        alertPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 152, 0), 2),
            new EmptyBorder(10, 10, 10, 10)
        ));
        alertPanel.setLayout(new BorderLayout());
        alertPanel.setVisible(false);
        alertPanel.setMaximumSize(new Dimension(500, 150));
        alertPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        lowStockLabel = new JLabel();
        lowStockLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lowStockLabel.setForeground(new Color(120, 0, 0));
        lowStockLabel.setVerticalAlignment(SwingConstants.TOP);
        alertPanel.add(lowStockLabel, BorderLayout.CENTER);

        // Add components to content panel
        contentPanel.add(welcomeLabel);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(subtitle);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(alertPanel);

        // Center the content panel in the hero using GridBagLayout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        hero.add(contentPanel, gbc);

        return hero;
    }

    private JPanel createFeaturesSection() {
        JPanel section = new JPanel();
        section.setLayout(new BorderLayout());
        section.setOpaque(false); // Make transparent to show background
        section.setBorder(new EmptyBorder(10, 20, 40, 20)); // Reduced padding

        JLabel title = new JLabel("Key Features");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(50, 50, 50));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(new EmptyBorder(0, 0, 30, 0));

        // Reduced gap from 20 to 15 to fit better
        JPanel cardsPanel = new JPanel(new GridLayout(2, 3, 25, 25)); // Increased gap
        cardsPanel.setOpaque(false); // Make transparent
        cardsPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Feature cards with Icons - Using Unicode Escapes to avoid encoding issues
        cardsPanel.add(createFeatureCard("Product Management", "Efficiently manage your product catalog with detailed tracking and categorization.", "\uD83D\uDCE6", new Color(66, 133, 244))); // Package
        cardsPanel.add(createFeatureCard("Supplier Management", "Maintain comprehensive supplier information and streamline procurement processes.", "\uD83D\uDE9A", new Color(52, 168, 83))); // Truck
        cardsPanel.add(createFeatureCard("Stock Alerts", "Real-time notifications for low stock levels to prevent inventory shortages.", "\uD83D\uDD14", new Color(234, 67, 53))); // Bell
        cardsPanel.add(createFeatureCard("Category Management", "Organize products into categories for better inventory organization.", "\uD83C\uDFF7", new Color(251, 188, 5))); // Tag
        cardsPanel.add(createFeatureCard("Sales Tracking", "Monitor sales transactions and generate detailed sales reports.", "\uD83D\uDCC8", new Color(156, 39, 176))); // Chart
        cardsPanel.add(createFeatureCard("Purchase Tracking", "Track all purchase orders and maintain accurate inventory records.", "\uD83D\uDED2", new Color(255, 109, 0))); // Cart

        section.add(title, BorderLayout.NORTH);
        section.add(cardsPanel, BorderLayout.CENTER);

        return section;
    }

    private JPanel createFeatureCard(String title, String description, String iconSymbol, Color accentColor) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(15, 10)); // Gap between icon and text
        card.setBackground(new Color(255, 255, 255, 245)); // High opacity
        
        // Stylish Left Border Accent
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 5, 0, 0, accentColor), // Left accent border
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                new EmptyBorder(25, 20, 25, 20)
            )
        ));

        // Icon Label
        JLabel iconLabel = new JLabel(iconSymbol);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        iconLabel.setForeground(accentColor); // Match accent color
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setVerticalAlignment(SwingConstants.TOP);
        
        // Text Panel
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(40, 40, 40));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descLabel = new JLabel("<html>" + description + "</html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setForeground(new Color(100, 100, 100));
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(descLabel);

        card.add(iconLabel, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        // Add hover effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(255, 255, 255));
                // Thicker accent on hover
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 8, 0, 0, accentColor),
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                        new EmptyBorder(25, 17, 25, 20) // Adjust padding to keep content stable
                    )
                ));
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(new Color(255, 255, 255, 245));
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 5, 0, 0, accentColor),
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                        new EmptyBorder(25, 20, 25, 20)
                    )
                ));
            }
        });

        return card;
    }

    private JPanel createLogosSection() {
        JPanel section = new JPanel();
        section.setLayout(new BorderLayout());
        section.setBackground(Color.WHITE);
        section.setBorder(new EmptyBorder(50, 0, 50, 0));

        JLabel title = new JLabel("Our Trusted Suppliers");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(50, 50, 50));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(new EmptyBorder(0, 0, 30, 0));

        // Add all requested suppliers - TRIPLED for smooth scrolling loop
        String[] suppliers = {
            "Dell", "HP", "Samsung", "Apple", "Shelby", "Hewlett-Packard", "iWorld",
            "Dell", "HP", "Samsung", "Apple", "Shelby", "Hewlett-Packard", "iWorld",
            "Dell", "HP", "Samsung", "Apple", "Shelby", "Hewlett-Packard", "iWorld"
        };
        
        JPanel logosContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 10));
        logosContainer.setBackground(Color.WHITE);
        
        for (String supplier : suppliers) {
            logosContainer.add(createLogoPlaceholder(supplier));
        }

        JScrollPane scrollPane = new JScrollPane(logosContainer);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); // Hide scrollbar
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);
        scrollPane.setBackground(Color.WHITE);
        
        // Auto-scrolling Timer
        Timer scrollTimer = new Timer(40, e -> {
            JScrollBar horizontal = scrollPane.getHorizontalScrollBar();
            if (horizontal != null) {
                int max = horizontal.getMaximum();
                int val = horizontal.getValue();
                int extent = horizontal.getModel().getExtent();
                
                // Only scroll if there is content to scroll
                if (max > extent) {
                    if (val + extent >= max) {
                        horizontal.setValue(0); // Reset to start for loop effect
                    } else {
                        horizontal.setValue(val + 1); // Scroll right
                    }
                }
            }
        });
        scrollTimer.start();

        section.add(title, BorderLayout.NORTH);
        section.add(scrollPane, BorderLayout.CENTER);

        return section;
    }

    private JPanel createLogoPlaceholder(String name) {
        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BorderLayout());
        logoPanel.setBackground(new Color(250, 250, 250));
        logoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            new EmptyBorder(10, 10, 10, 10)
        ));
        logoPanel.setPreferredSize(new Dimension(150, 100));

        // Add hover effect
        logoPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                logoPanel.setBackground(new Color(240, 245, 255));
                logoPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(StyleConstants.PRIMARY_COLOR, 2),
                    new EmptyBorder(10, 10, 10, 10)
                ));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                logoPanel.setBackground(new Color(250, 250, 250));
                logoPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                    new EmptyBorder(10, 10, 10, 10)
                ));
            }
        });

        // Try to load image
        JLabel contentLabel;
        String imagePath = "/com/inventory/UI/SupplierLogos/" + name.toLowerCase().replace(" ", "") + ".png";
        java.net.URL imgURL = getClass().getResource(imagePath);
        
        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            // Scale image to fit
            Image img = icon.getImage();
            Image newImg = img.getScaledInstance(130, 80, Image.SCALE_SMOOTH);
            contentLabel = new JLabel(new ImageIcon(newImg));
        } else {
            // Fallback to text
            contentLabel = new JLabel(name, SwingConstants.CENTER);
            contentLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            contentLabel.setForeground(new Color(100, 100, 100));
        }
        
        logoPanel.add(contentLabel, BorderLayout.CENTER);

        return logoPanel;
    }

    private JPanel createFooterSection() {
        JPanel footer = new JPanel();
        footer.setLayout(new GridLayout(1, 3, 40, 0)); // 3 Columns
        footer.setBackground(Color.BLACK); // Pure black background
        footer.setBorder(new EmptyBorder(50, 50, 50, 50));

        // Column 1: About Us
        JPanel aboutPanel = new JPanel();
        aboutPanel.setLayout(new BoxLayout(aboutPanel, BoxLayout.Y_AXIS));
        aboutPanel.setBackground(Color.BLACK);

        JLabel aboutTitle = new JLabel("Inventory System");
        aboutTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        aboutTitle.setForeground(Color.WHITE);
        aboutTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel aboutText = new JLabel("<html><div style='width:250px; color:#cccccc;'>Empowering businesses with seamless inventory tracking, supplier management, and real-time analytics.</div></html>");
        aboutText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        aboutText.setAlignmentX(Component.LEFT_ALIGNMENT);

        aboutPanel.add(aboutTitle);
        aboutPanel.add(Box.createVerticalStrut(15));
        aboutPanel.add(aboutText);

        // Column 2: Contact Info
        JPanel contactPanel = new JPanel();
        contactPanel.setLayout(new BoxLayout(contactPanel, BoxLayout.Y_AXIS));
        contactPanel.setBackground(Color.BLACK);

        JLabel contactTitle = new JLabel("Contact Us");
        contactTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        contactTitle.setForeground(Color.WHITE);
        contactTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Using Unicode icons for contact info
        JLabel phone = createFooterLabel("\uD83D\uDCDE  +1 (555) 123-4567");
        JLabel email = createFooterLabel("\u2709\uFE0F  info@inventoryms.com");
        JLabel address = createFooterLabel("\uD83D\uDCCD  123 Business St, Suite 100, NY");

        contactPanel.add(contactTitle);
        contactPanel.add(Box.createVerticalStrut(15));
        contactPanel.add(phone);
        contactPanel.add(Box.createVerticalStrut(10));
        contactPanel.add(email);
        contactPanel.add(Box.createVerticalStrut(10));
        contactPanel.add(address);

        // Column 3: Social Media
        JPanel socialPanel = new JPanel();
        socialPanel.setLayout(new BoxLayout(socialPanel, BoxLayout.Y_AXIS));
        socialPanel.setBackground(Color.BLACK);

        JLabel socialTitle = new JLabel("Stay Connected");
        socialTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        socialTitle.setForeground(Color.WHITE);
        socialTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel socialLinks = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        socialLinks.setBackground(Color.BLACK);
        socialLinks.setMaximumSize(new Dimension(300, 100));
        socialLinks.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Brand Colors
        socialLinks.add(createSocialButton("Facebook", new Color(24, 119, 242)));
        socialLinks.add(createSocialButton("Twitter", new Color(20, 23, 26))); // Dark gray for X
        socialLinks.add(createSocialButton("Instagram", new Color(225, 48, 108)));
        socialLinks.add(createSocialButton("LinkedIn", new Color(10, 102, 194)));

        socialPanel.add(socialTitle);
        socialPanel.add(Box.createVerticalStrut(15));
        socialPanel.add(socialLinks);

        footer.add(aboutPanel);
        footer.add(contactPanel);
        footer.add(socialPanel);

        return footer;
    }

    private JLabel createFooterLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(new Color(200, 200, 200));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JButton createSocialButton(String platform, Color brandColor) {
        JButton button = new JButton(platform) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) {
                    g2.setColor(brandColor.brighter());
                } else {
                    g2.setColor(brandColor);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false); // Important for custom painting
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(100, 35));
        return button;
    }

    
    // ==========================================
    // DAILY SUMMARY METHODS
    // ==========================================
    
    public void loadDailySummary() {
        try {
            ReportDAO reportDAO = new ReportDAO();
            ReportDAO.DailySummary summary = reportDAO.getDailySummary();
            System.out.println("DEBUG: Daily Summary Loaded");
            System.out.println("DEBUG: Low Stock: " + summary.getLowStockCount());
            System.out.println("DEBUG: Pending Deliveries: " + summary.getPendingDeliveriesCount());
            System.out.println("DEBUG: New Deliveries: " + summary.getTodayDeliveriesCount());
            System.out.println("DEBUG: New Consignments: " + summary.getNewConsignmentsCount());
            
            if (lowStockCountLabel != null) lowStockCountLabel.setText(String.valueOf(summary.getLowStockCount()));
            if (pendingDeliveriesCountLabel != null) pendingDeliveriesCountLabel.setText(String.valueOf(summary.getPendingDeliveriesCount()));
            if (newDeliveriesCountLabel != null) newDeliveriesCountLabel.setText(String.valueOf(summary.getTodayDeliveriesCount()));
            if (newConsignmentsCountLabel != null) newConsignmentsCountLabel.setText(String.valueOf(summary.getNewConsignmentsCount()));
            
            if (summaryCard != null) summaryCard.setVisible(true);
        } catch (Exception e) {
            System.err.println("Error loading daily summary: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Create Daily Summary Card - HIGHLY VISIBLE VERSION
    private JPanel createDailySummaryCard() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, new Color(51, 102, 255), w, 0, new Color(0, 153, 204));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 102, 255), 3),
            new EmptyBorder(25, 30, 25, 30)
        ));
        card.setMaximumSize(new Dimension(800, 220));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setOpaque(false);
        
        // Title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        titlePanel.setOpaque(false);
        
        JLabel iconLabel = new JLabel("\uD83D\uDCCA"); // 📊
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        iconLabel.setForeground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("DAILY SUMMARY");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel refreshIcon = new JLabel("\uD83D\uDD04"); // 🔄
        refreshIcon.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        refreshIcon.setForeground(Color.WHITE);
        refreshIcon.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshIcon.setToolTipText("Refresh Summary");
        refreshIcon.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                loadDailySummary();
            }
        });
        
        titlePanel.add(iconLabel);
        titlePanel.add(titleLabel);
        titlePanel.add(refreshIcon);
        
        // Stats Panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setBorder(new EmptyBorder(20, 0, 20, 0));
        
        // Low Stock Stat
        lowStockCountLabel = new JLabel("0", SwingConstants.CENTER);
        lowStockCountLabel.setForeground(Color.WHITE);
        JPanel lowStockPanel = createStatPanelBright("\u26A0 Low Stock Items", lowStockCountLabel, Color.YELLOW);
        
        // Pending Deliveries Stat
        pendingDeliveriesCountLabel = new JLabel("0", SwingConstants.CENTER);
        pendingDeliveriesCountLabel.setForeground(Color.WHITE);
        JPanel pendingPanel = createStatPanelBright("\uD83D\uDE9A Pending Deliveries", pendingDeliveriesCountLabel, new Color(255, 215, 0));
        
        // New Deliveries Stat
        newDeliveriesCountLabel = new JLabel("0", SwingConstants.CENTER);
        newDeliveriesCountLabel.setForeground(Color.WHITE);
        JPanel newDeliveriesPanel = createStatPanelBright("\uD83D\uDCE6 New Deliveries", newDeliveriesCountLabel, new Color(0, 255, 255));

        // New Consignments Stat
        newConsignmentsCountLabel = new JLabel("0", SwingConstants.CENTER);
        newConsignmentsCountLabel.setForeground(Color.WHITE);
        JPanel consignmentsPanel = createStatPanelBright("\uD83D\uDCE6 New Consignments", newConsignmentsCountLabel, new Color(144, 238, 144));
        
        statsPanel.add(lowStockPanel);
        statsPanel.add(pendingPanel);
        statsPanel.add(newDeliveriesPanel);
        statsPanel.add(consignmentsPanel);
        
        // View Details Button
        JButton viewDetailsButton = new JButton("View Details");
        viewDetailsButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        viewDetailsButton.setBackground(Color.WHITE);
        viewDetailsButton.setForeground(StyleConstants.PRIMARY_COLOR);
        viewDetailsButton.setFocusPainted(false);
        viewDetailsButton.setBorderPainted(false);
        viewDetailsButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewDetailsButton.setPreferredSize(new Dimension(150, 40));
        
        // Add hover effect
        viewDetailsButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                viewDetailsButton.setBackground(new Color(240, 240, 240));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                viewDetailsButton.setBackground(Color.WHITE);
            }
        });
        
        viewDetailsButton.addActionListener(e -> showDetailsDialog());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(viewDetailsButton);
        
        card.add(titlePanel, BorderLayout.NORTH);
        card.add(statsPanel, BorderLayout.CENTER);
        card.add(buttonPanel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createStatPanelBright(String label, JLabel countLabel, Color accentColor) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel titleLabel = new JLabel(label);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(accentColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        countLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        countLabel.setForeground(Color.WHITE);
        countLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(countLabel);
        
        return panel;
    }
    
    // Show daily summary popup dialog on login
    private void showDailySummaryPopup() {
        try {
            ReportDAO reportDAO = new ReportDAO();
            ReportDAO.DailySummary summary = reportDAO.getDailySummary();
            
            // Create dialog
            JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Daily Summary", true);
            dialog.setLayout(new BorderLayout(10, 10));
            dialog.setSize(500, 400);
            dialog.setLocationRelativeTo(this);
            
            // Header panel
            JPanel headerPanel = new JPanel();
            headerPanel.setBackground(StyleConstants.PRIMARY_COLOR);
            headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
            
            JLabel titleLabel = new JLabel("\uD83D\uDCCA Daily Summary");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
            titleLabel.setForeground(Color.WHITE);
            headerPanel.add(titleLabel);
            
            // Content panel with stats
            JPanel contentPanel = new JPanel();
            contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
            contentPanel.setBackground(Color.WHITE);
            contentPanel.setBorder(new EmptyBorder(30, 40, 30, 40));
            
            // Low Stock
            JPanel lowStockPanel = createSummaryRow(
                "\u26A0 Low Stock Items",
                String.valueOf(summary.getLowStockCount()),
                new Color(220, 53, 69)
            );
            
            // Pending Deliveries
            JPanel pendingPanel = createSummaryRow(
                "\uD83D\uDE9A Pending Deliveries",
                String.valueOf(summary.getPendingDeliveriesCount()),
                new Color(255, 193, 7)
            );
            
            // New Consignments
            JPanel consignmentsPanel = createSummaryRow(
                "\uD83D\uDCE6 New Consignments Today",
                String.valueOf(summary.getNewConsignmentsCount()),
                new Color(40, 167, 69)
            );
            
            contentPanel.add(lowStockPanel);
            contentPanel.add(Box.createVerticalStrut(20));
            contentPanel.add(pendingPanel);
            contentPanel.add(Box.createVerticalStrut(20));
            contentPanel.add(consignmentsPanel);
            
            // Button panel
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            buttonPanel.setBorder(new EmptyBorder(10, 10, 20, 10));
            
            JButton viewDetailsButton = new JButton("View Full Details");
            viewDetailsButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
            viewDetailsButton.setBackground(StyleConstants.PRIMARY_COLOR);
            viewDetailsButton.setForeground(Color.WHITE);
            viewDetailsButton.setFocusPainted(false);
            viewDetailsButton.setBorderPainted(false);
            viewDetailsButton.setPreferredSize(new Dimension(150, 38));
            viewDetailsButton.addActionListener(e -> {
                dialog.dispose();
                showDetailsDialog();
            });
            
            JButton closeButton = new JButton("Close");
            closeButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            closeButton.setBackground(new Color(108, 117, 125));
            closeButton.setForeground(Color.WHITE);
            closeButton.setFocusPainted(false);
            closeButton.setBorderPainted(false);
            closeButton.setPreferredSize(new Dimension(100, 38));
            closeButton.addActionListener(e -> dialog.dispose());
            
            buttonPanel.add(viewDetailsButton);
            buttonPanel.add(closeButton);
            
            dialog.add(headerPanel, BorderLayout.NORTH);
            dialog.add(contentPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            dialog.setVisible(true);
            
        } catch (Exception e) {
            System.err.println("Error showing daily summary popup: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private JPanel createSummaryRow(String label, String count, Color color) {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            new EmptyBorder(15, 20, 15, 20)
        ));
        
        JLabel labelText = new JLabel(label);
        labelText.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        labelText.setForeground(new Color(50, 50, 50));
        
        JLabel countText = new JLabel(count);
        countText.setFont(new Font("Segoe UI", Font.BOLD, 28));
        countText.setForeground(color);
        
        panel.add(labelText, BorderLayout.WEST);
        panel.add(countText, BorderLayout.EAST);
        
        return panel;
    }
    
    private void showDetailsDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Daily Summary Details", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);
        
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Low Stock Tab
        JPanel lowStockPanel = new JPanel(new BorderLayout());
        JTextArea lowStockText = new JTextArea();
        lowStockText.setEditable(false);
        lowStockText.setFont(new Font("Monospaced", Font.PLAIN, 14));
        try {
            ProductDAO dao = new ProductDAO();
            List<String> items = dao.getLowStockProducts();
            StringBuilder sb = new StringBuilder();
            for (String item : items) sb.append(item).append("\n");
            lowStockText.setText(sb.toString());
        } catch (Exception e) { lowStockText.setText("Error loading data"); }
        lowStockPanel.add(new JScrollPane(lowStockText), BorderLayout.CENTER);
        tabbedPane.addTab("Low Stock", lowStockPanel);
        
        // Pending Deliveries Tab
        JPanel deliveriesPanel = new JPanel(new BorderLayout());
        JTextArea deliveriesText = new JTextArea();
        deliveriesText.setEditable(false);
        deliveriesText.setFont(new Font("Monospaced", Font.PLAIN, 14));
        try {
            DeliveryDAO dao = new DeliveryDAO();
            List<String> items = dao.getPendingDeliveriesList();
            if (items.isEmpty()) {
                deliveriesText.setText("No pending deliveries.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (String item : items) sb.append(item).append("\n\n");
                deliveriesText.setText(sb.toString());
            }
        } catch (Exception e) { deliveriesText.setText("Error loading data: " + e.getMessage()); }
        deliveriesPanel.add(new JScrollPane(deliveriesText), BorderLayout.CENTER);
        deliveriesPanel.add(new JScrollPane(deliveriesText), BorderLayout.CENTER);
        tabbedPane.addTab("Pending Deliveries", deliveriesPanel);
        
        // New Deliveries Tab (Today)
        JPanel newDeliveriesPanel = new JPanel(new BorderLayout());
        JTextArea newDeliveriesText = new JTextArea();
        newDeliveriesText.setEditable(false);
        newDeliveriesText.setFont(new Font("Monospaced", Font.PLAIN, 14));
        // Reuse getPendingDeliveriesList logic but filter for today? 
        // Or just show "See Pending Deliveries for details" since new deliveries are a subset.
        // For now, let's just list all pending as that's what the user cares about most.
        newDeliveriesText.setText("Please refer to Pending Deliveries tab for full details.\n\nThis tab tracks deliveries assigned specifically today.");
        newDeliveriesPanel.add(new JScrollPane(newDeliveriesText), BorderLayout.CENTER);
        tabbedPane.addTab("New Deliveries", newDeliveriesPanel);
        
        // New Consignments Tab
        JPanel consignmentsPanel = new JPanel(new BorderLayout());
        JTextArea consignmentsText = new JTextArea();
        consignmentsText.setEditable(false);
        consignmentsText.setFont(new Font("Monospaced", Font.PLAIN, 14));
        try {
            ReportDAO dao = new ReportDAO();
            List<String> items = dao.getTodayConsignmentsList();
            if (items.isEmpty()) {
                consignmentsText.setText("No new consignments today.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (String item : items) sb.append(item).append("\n\n");
                consignmentsText.setText(sb.toString());
            }
        } catch (Exception e) { consignmentsText.setText("Error loading data: " + e.getMessage()); }
        consignmentsPanel.add(new JScrollPane(consignmentsText), BorderLayout.CENTER);
        tabbedPane.addTab("New Consignments", consignmentsPanel);
        
        dialog.add(tabbedPane, BorderLayout.CENTER);
        
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        JPanel btnPanel = new JPanel();
        btnPanel.add(closeButton);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        
        dialog.setVisible(true);
    }
}
