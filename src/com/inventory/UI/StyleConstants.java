package com.inventory.UI;

import java.awt.Color;
import java.awt.Font;
import javax.swing.border.Border;
import javax.swing.BorderFactory;

public class StyleConstants {
    // Colors
    public static final Color PRIMARY_COLOR = new Color(51, 102, 255); // Modern Blue
    public static final Color SECONDARY_COLOR = new Color(45, 45, 48); // Dark Gray
    public static final Color BACKGROUND_COLOR = new Color(30, 30, 30); // Dark Background
    public static final Color TEXT_COLOR = new Color(230, 230, 230); // Light Text
    public static final Color ACCENT_COLOR = new Color(0, 153, 204); // Cyan Accent

    // Table Colors
    public static final Color TABLE_HEADER_BG = new Color(51, 102, 255); // Primary Blue
    public static final Color TABLE_HEADER_FG = Color.WHITE;
    public static final Color TABLE_ROW_EVEN = Color.WHITE;
    public static final Color TABLE_ROW_ODD = new Color(248, 250, 255);
    public static final Color TABLE_SELECTION_BG = new Color(200, 220, 255);
    public static final Color TABLE_SELECTION_FG = new Color(0, 0, 0);
    public static final Color TABLE_GRID_COLOR = new Color(220, 220, 220);

    // Fonts
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font SUBHEADER_FONT = new Font("Segoe UI", Font.PLAIN, 18);
    public static final Font REGULAR_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font TABLE_HEADER_FONT = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font TABLE_CELL_FONT = new Font("Segoe UI", Font.PLAIN, 12);

    // Dimensions & Borders
    public static final int PADDING_SMALL = 5;
    public static final int PADDING_MEDIUM = 10;
    public static final int PADDING_LARGE = 20;
    
    public static final Border EMPTY_BORDER = BorderFactory.createEmptyBorder(PADDING_MEDIUM, PADDING_MEDIUM, PADDING_MEDIUM, PADDING_MEDIUM);
}
