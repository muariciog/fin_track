package com.mguatibonza.fintrack.view.panels;

import com.mguatibonza.fintrack.Interfaces.IPresenter;
import com.mguatibonza.fintrack.enums.SortCriteria;
import com.mguatibonza.fintrack.enums.TransactionType;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class StatsPanel extends JPanel {
    private IPresenter presenter;
    private JLabel titleLabel;
    private JLabel typeLabel;
    private JLabel sortLabel;
    private JComboBox<String> typeComboBox;
    private JComboBox<String> sortComboBox;
    private JTextArea statsTextArea;
    private JButton applyButton;
    private JButton cancelButton;

    public StatsPanel(IPresenter presenter) {
        this.presenter = presenter;
        this.setBackground(new Color(60, 60, 60));
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        initComponents(gbc);
    }

    private void initComponents(GridBagConstraints gbc) {
        titleLabel(gbc);
        typeLabel(gbc);
        sortLabel(gbc);
        typeComboBox(gbc);
        sortComboBox(gbc);
        statsTextArea(gbc);
        applyButton(gbc);
        cancelButton(gbc);
    }

    private void titleLabel(GridBagConstraints gbc) {
        gbc.fill = GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 15, 60, 15);
        titleLabel = new JLabel("");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        add(titleLabel, gbc);
    }

    private void typeLabel(GridBagConstraints gbc) {
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 15, 0, 15);
        typeLabel = new JLabel("");
        add(typeLabel, gbc);
    }

    private void sortLabel(GridBagConstraints gbc) {
        gbc.gridy = 2;
        sortLabel = new JLabel("");
        add(sortLabel, gbc);
    }

    private void typeComboBox(GridBagConstraints gbc) {
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridy = 1;
        gbc.gridx = 1;
        typeComboBox = new JComboBox<>();
        typeComboBox.setPreferredSize(new Dimension(100, 45));
        add(typeComboBox, gbc);
    }

    private void sortComboBox(GridBagConstraints gbc) {
        gbc.gridy = 2;
        sortComboBox = new JComboBox<>();
        sortComboBox.setPreferredSize(new Dimension(100, 45));
        add(sortComboBox, gbc);
    }

    private void statsTextArea(GridBagConstraints gbc) {
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(30, 15, 30, 15);
        statsTextArea = new JTextArea();
        statsTextArea.setEditable(false);
        statsTextArea.setLineWrap(true);
        statsTextArea.setWrapStyleWord(true);
        add(new JScrollPane(statsTextArea), gbc);
    }

    private void applyButton(GridBagConstraints gbc) {
        gbc.gridwidth = 1;
        gbc.weighty = 0;
        gbc.insets = new Insets(0, 15, 15, 15);
        gbc.gridx = 0;
        gbc.gridy = 4;
        applyButton = new JButton("");
        applyButton.setPreferredSize(new Dimension(100, 45));
        applyButton.addActionListener(e -> presenter.showStats(TransactionType.values()[typeComboBox.getSelectedIndex()], SortCriteria.values()[sortComboBox.getSelectedIndex()]));
        add(applyButton, gbc);
    }

    private void cancelButton(GridBagConstraints gbc) {
        gbc.gridx = 1;
        cancelButton = new JButton("");
        cancelButton.setPreferredSize(new Dimension(100, 45));
        cancelButton.addActionListener(e -> presenter.moveToAddExpense());
        add(cancelButton, gbc);
    }

    public void showStats(String stats) {
        statsTextArea.setText(stats);
    }

    public void updatePanelTexts(HashMap<String, String> dictionary) {
        titleLabel.setText(dictionary.get("statsTittle"));
        typeLabel.setText(dictionary.get("statsType"));
        sortLabel.setText(dictionary.get("statsSort"));
        applyButton.setText(dictionary.get("applyButton"));
        cancelButton.setText(dictionary.get("cancelButton"));
        revalidate();
        repaint();
    }

    public void fillTypeCombo(ArrayList<String> types) {
        typeComboBox.removeAllItems();
        for (String type : types) {
            typeComboBox.addItem(type);
        }
    }

    public void fillCriteriaCombo(ArrayList<String> criteriaNames) {
        sortComboBox.removeAllItems();
        for (String criteria : criteriaNames) {
            sortComboBox.addItem(criteria);
        }
    }
}
