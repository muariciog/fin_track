package com.mguatibonza.fintrack.view.dialogs;

import com.mguatibonza.fintrack.Interfaces.IPresenter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class LanguageSelectionDialog extends JDialog {
    private static final String[][] LANGUAGES = {
            {"Español", "es"},
            {"English", "en"},
            {"Français", "fr"},
            {"Italiano", "it"},
            {"Português", "pt"}
    };

    private IPresenter presenter;
    private JLabel languageLabel;
    private JComboBox<String> languageComboBox;
    private JButton okButton;
    private JButton cancelButton;

    public LanguageSelectionDialog(IPresenter presenter) {
        this.presenter = presenter;
        this.setTitle("Welcome to FinTrack");
        this.setLayout(new GridBagLayout());
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                presenter.writeConfig("en");
            }
        });
        this.setResizable(false);
        GridBagConstraints gbc = new GridBagConstraints();
        initComponents(gbc);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void initComponents(GridBagConstraints gbc) {
        languageLabel(gbc);
        languageComboBox(gbc);
        okButton(gbc);
        cancelButton(gbc);
    }

    private void languageLabel(GridBagConstraints gbc) {
        gbc.fill = GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(10, 15, 0, 15);
        languageLabel = new JLabel("Please select your language:");
        add(languageLabel, gbc);
    }

    private void languageComboBox(GridBagConstraints gbc) {
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 1;
        languageComboBox = new JComboBox<>();
        for (String[] language : LANGUAGES) {
            languageComboBox.addItem(language[0]);
        }
        languageComboBox.setSelectedIndex(1);
        languageComboBox.setPreferredSize(new Dimension(100, 45));
        add(languageComboBox, gbc);
    }

    private void okButton(GridBagConstraints gbc) {
        gbc.insets = new Insets(30, 15, 15, 15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        okButton = new JButton("OK");
        okButton.setPreferredSize(new Dimension(100, 45));
        okButton.addActionListener(e -> {
            presenter.writeConfig(getSelectedLanguage());
            presenter.init();
            dispose();
        });
        add(okButton, gbc);
    }

    private void cancelButton(GridBagConstraints gbc) {
        gbc.gridx = 1;
        cancelButton = new JButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(100, 45));
        cancelButton.addActionListener(e -> {
            presenter.writeConfig("en");
            presenter.init();
            dispose();
        });
        add(cancelButton, gbc);
    }

    private String getSelectedLanguage() {
        return LANGUAGES[languageComboBox.getSelectedIndex()][1];
    }
}
