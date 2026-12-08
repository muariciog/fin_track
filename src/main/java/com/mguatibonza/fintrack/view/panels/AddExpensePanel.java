package com.mguatibonza.fintrack.view.panels;

import com.mguatibonza.fintrack.Interfaces.IPresenter;
import com.mguatibonza.fintrack.enums.TransactionType;
import com.mguatibonza.fintrack.model.Transaction;
import org.jdatepicker.JDatePicker;
import org.jdatepicker.LocalDateModel;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class AddExpensePanel extends JPanel {
    private IPresenter presenter;
    private JLabel titleLabel;
    private JLabel amountLabel;
    private JLabel dateLabel;
    private JLabel typeLabel;
    private JLabel descriptionLabel;
    private JTextField amountField;
    private JTextField descriptionField;
    private JComboBox<String> typeComboBox;
    private JDatePicker datePicker;
    private JButton addButton;
    private JButton cancelButton;
    private LocalDateModel model;

    public AddExpensePanel(IPresenter presenter) {
        this.presenter = presenter;
        this.setBackground(new Color(60, 60, 60));
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        initComponents(gbc);
    }

    private void initComponents(GridBagConstraints gbc) {
        titleLabel(gbc);
        amountLabel(gbc);
        dateLabel(gbc);
        typeLabel(gbc);
        descriptionLabel(gbc);
        amountField(gbc);
        descriptionField(gbc);
        typeComboBox(gbc);
        datePicker(gbc);
        addButton(gbc);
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

    private void amountLabel(GridBagConstraints gbc) {
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 15, 0, 15);
        amountLabel = new JLabel("");
        add(amountLabel, gbc);
    }

    private void dateLabel(GridBagConstraints gbc) {
        gbc.gridy = 2;
        dateLabel = new JLabel("");
        add(dateLabel, gbc);
    }

    private void typeLabel(GridBagConstraints gbc) {
        gbc.gridy = 3;
        typeLabel = new JLabel("");
        add(typeLabel, gbc);
    }

    private void descriptionLabel(GridBagConstraints gbc) {
        gbc.gridy = 4;
        descriptionLabel = new JLabel("");
        add(descriptionLabel, gbc);
    }

    private void amountField(GridBagConstraints gbc) {
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridy = 1;
        gbc.gridx = 1;
        amountField = new JTextField();
        amountField.setPreferredSize(new Dimension(100, 45));
        add(amountField, gbc);
    }

    private void descriptionField(GridBagConstraints gbc) {
        gbc.gridy = 4;
        descriptionField = new JTextField();
        descriptionField.setPreferredSize(new Dimension(100, 20));
        descriptionField.setPreferredSize(new Dimension(100, 45));
        add(descriptionField, gbc);
    }

    private void typeComboBox(GridBagConstraints gbc) {
        gbc.gridy = 3;
        typeComboBox = new JComboBox<>();
        typeComboBox.setPreferredSize(new Dimension(100, 45));
        add(typeComboBox, gbc);
    }

    private void datePicker(GridBagConstraints gbc) {
        gbc.gridy = 2;
        model = new LocalDateModel();
        model.setValue(LocalDate.now());
        datePicker = new JDatePicker(model);
        datePicker.setPreferredSize(new Dimension(100, 45));
        add(datePicker, gbc);
    }

    private void addButton(GridBagConstraints gbc) {
        gbc.insets = new Insets(130, 15, 0, 15);
        gbc.gridx = 0;
        gbc.gridy = 5;
        addButton = new JButton("");
        addButton.setPreferredSize(new Dimension(100, 45));
        addButton.addActionListener(e -> {
            sendTransaction();
        });
        add(addButton, gbc);
    }

    private void sendTransaction() {
        LocalDate dateToSend = model.getValue();
        if(amountField.getText().isEmpty() || descriptionField.getText().isEmpty()) {
            presenter.showError("blankFieldsError");
        }
        if(dateToSend.isAfter(LocalDate.now())) {
            presenter.showError("futureDateError");
        }
        else{
            presenter.addTransaction(amountField.getText(), dateToSend, TransactionType.values()[typeComboBox.getSelectedIndex()], descriptionField.getText());
        }
    }

    private void cancelButton(GridBagConstraints gbc) {
        gbc.gridx = 1;
        cancelButton = new JButton("");
        cancelButton.setPreferredSize(new Dimension(100, 45));
        cancelButton.addActionListener(e -> {
            clearAllComponents();
        });
        add(cancelButton, gbc);
    }

    public void clearAllComponents() {
        amountField.setText("");
        descriptionField.setText("");
        typeComboBox.setSelectedIndex(0);
    }

    public void updatePanelTexts(HashMap<String, String> dictionary) {
        titleLabel.setText(dictionary.get("addTittle"));
        amountLabel.setText(dictionary.get("addAmount"));
        dateLabel.setText(dictionary.get("addDate"));
        typeLabel.setText(dictionary.get("addType"));
        descriptionLabel.setText(dictionary.get("addDescription"));
        addButton.setText(dictionary.get("addButton"));
        cancelButton.setText(dictionary.get("cancelButton"));
        revalidate();
        repaint();
    }

    public void fillTypeCombo(ArrayList<String> types) {
        typeComboBox.removeAllItems();
        for(String type : types) {
            typeComboBox.addItem(type);
        }
    }
}
