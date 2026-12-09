package com.mguatibonza.fintrack.view.panels;

import com.mguatibonza.fintrack.interfaces.IPresenter;
import com.mguatibonza.fintrack.model.Transaction;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class RemoveExpensePanel extends JPanel {
    private IPresenter presenter;
    private JLabel titleLabel;
    private JLabel selectionLabel;
    private JComboBox<Transaction> transactionComboBox;
    private JButton removeButton;
    private JButton cancelButton;

    public RemoveExpensePanel(IPresenter presenter) {
        this.presenter = presenter;
        this.setBackground(new Color(60, 60, 60));
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        initComponents(gbc);
    }

    private void initComponents(GridBagConstraints gbc) {
        titleLabel(gbc);
        selectionLabel(gbc);
        transactionComboBox(gbc);
        removeButton(gbc);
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

    private void selectionLabel(GridBagConstraints gbc) {
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 15, 0, 15);
        selectionLabel = new JLabel("");
        add(selectionLabel, gbc);
    }

    private void transactionComboBox(GridBagConstraints gbc) {
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridy = 1;
        gbc.gridx = 1;
        transactionComboBox = new JComboBox<>();
        transactionComboBox.setPreferredSize(new Dimension(100, 45));
        add(transactionComboBox, gbc);
    }

    private void removeButton(GridBagConstraints gbc) {
        gbc.insets = new Insets(130, 15, 0, 15);
        gbc.gridx = 0;
        gbc.gridy = 2;
        removeButton = new JButton("");
        removeButton.setPreferredSize(new Dimension(100, 45));
        removeButton.addActionListener(e -> presenter.removeTransaction((Transaction) transactionComboBox.getSelectedItem()));
        add(removeButton, gbc);
    }

    private void cancelButton(GridBagConstraints gbc) {
        gbc.gridx = 1;
        cancelButton = new JButton("");
        cancelButton.setPreferredSize(new Dimension(100, 45));
        cancelButton.addActionListener(e -> presenter.moveToAddExpense());
        add(cancelButton, gbc);
    }

    public void updatePanelTexts(HashMap<String, String> dictionary) {
        titleLabel.setText(dictionary.get("removeTittle"));
        selectionLabel.setText(dictionary.get("removeSelection"));
        removeButton.setText(dictionary.get("removeButton"));
        cancelButton.setText(dictionary.get("cancelButton"));
        revalidate();
        repaint();
    }

    public void fillTransactionsCombo(ArrayList<Transaction> transactions) {
        transactionComboBox.removeAllItems();
        for(Transaction transaction : transactions) {
            transactionComboBox.addItem(transaction);
        }
    }
}
