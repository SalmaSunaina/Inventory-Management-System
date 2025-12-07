package com.inventory.UI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * Utility class to apply modern styling to JTables
 */
public class TableStyler {
    
    /**
     * Apply modern styling to a JTable
     * @param table The JTable to style
     */
    public static void styleTable(JTable table) {
        // Table general settings
        table.setFont(StyleConstants.TABLE_CELL_FONT);
        table.setRowHeight(35);
        table.setShowGrid(true);
        table.setGridColor(StyleConstants.TABLE_GRID_COLOR);
        table.setSelectionBackground(StyleConstants.TABLE_SELECTION_BG);
        table.setSelectionForeground(StyleConstants.TABLE_SELECTION_FG);
        table.setIntercellSpacing(new Dimension(1, 1));
        
        // Header styling - using custom renderer to ensure blue background shows
        JTableHeader header = table.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        header.setReorderingAllowed(false);
        
        // Custom header renderer to force blue background
        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setOpaque(true);
                setBackground(new Color(200, 220, 255)); // Light blue
                setForeground(Color.BLACK);
                setFont(new Font("Segoe UI", Font.BOLD, 12));
                setHorizontalAlignment(CENTER);
                setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(200, 200, 200)),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));
                return this;
            }
        });
        
        // Custom cell renderer for alternating row colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(StyleConstants.TABLE_ROW_EVEN);
                    } else {
                        c.setBackground(StyleConstants.TABLE_ROW_ODD);
                    }
                    c.setForeground(Color.BLACK);
                } else {
                    c.setBackground(StyleConstants.TABLE_SELECTION_BG);
                    c.setForeground(StyleConstants.TABLE_SELECTION_FG);
                }
                
                // Add padding
                if (c instanceof JLabel) {
                    ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                }
                
                return c;
            }
        });
    }
    
    /**
     * Wrap a JTable in a styled JScrollPane
     * @param table The JTable to wrap
     * @return Styled JScrollPane containing the table
     */
    public static JScrollPane createStyledScrollPane(JTable table) {
        styleTable(table);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(StyleConstants.TABLE_GRID_COLOR, 1),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
}
