package com.inventory.UI;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.BorderLayout;

public class HomePage extends JPanel {
    public HomePage(String username) {
        setLayout(new BorderLayout());
        add(new JLabel("This is the old HomePage. Please use HomePageModern."), BorderLayout.CENTER);
    }
}
