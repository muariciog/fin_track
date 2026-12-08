package com.mguatibonza.fintrack.view.panels;

import javax.swing.*;
import java.awt.*;

public class AboutPanel extends JPanel {
    private JLabel titleLabel;
    private JLabel versionLabel;
    private JLabel copyrightLabel;

    public AboutPanel() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(new Color(60, 60, 60));
        this.setVisible(true);
        initComponents();
    }

    private void initComponents() {
        titleLabel = new JLabel("<html><center>Financial Tracker<br></center></html>", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 38));
        add(titleLabel);
        versionLabel = new JLabel("<html><center>Version 1.0<br><br></center></html>", JLabel.CENTER);
        versionLabel.setFont(new Font("Arial", Font.ITALIC, 26));
        add(versionLabel);
        copyrightLabel = new JLabel("<html><center>License: MIT licence<br>Author: Mauricio Guatibonza<br>Copyright (c) 2026</center></html>", JLabel.CENTER);
        copyrightLabel.setFont(new Font("Arial", Font.BOLD, 22));
        add(copyrightLabel);
    }
}
