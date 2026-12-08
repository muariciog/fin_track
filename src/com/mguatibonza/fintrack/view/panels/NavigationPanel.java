package com.mguatibonza.fintrack.view.panels;

import com.mguatibonza.fintrack.Interfaces.IPresenter;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class NavigationPanel extends JPanel {
    private static final String[][] LANGUAGES = {
            {"Español", "es"},
            {"English", "en"},
            {"Français", "fr"},
            {"Italiano", "it"},
            {"Português", "pt"}
    };

    private IPresenter presenter;
    private JButton addExpenseButton;
    private JButton removeExpenseButton;
    private JButton statsPanelButton;
    private JButton aboutButton;
    private JButton languageButton;

    public NavigationPanel(IPresenter presenter) {
        this.presenter = presenter;
        this.setLayout(new FlowLayout());
        this.setBackground(new Color(97, 97, 97));
        this.setPreferredSize(new Dimension(130, 600));
        initComponents();
    }

    private void initComponents() {
        addButton();
        removeButton();
        statsButton();
        aboutButton();
        languageButton();
    }

    private void addButton() {
        addExpenseButton = new JButton("");
        addExpenseButton.setPreferredSize(new Dimension(125, 50));
        addExpenseButton.setFont(new Font("Arial", Font.BOLD, 12));
        addExpenseButton.addActionListener(e -> presenter.moveToAddExpense());
        add(addExpenseButton);
    }

    private void removeButton() {
        removeExpenseButton = new JButton("");
        removeExpenseButton.setPreferredSize(new Dimension(125, 50));
        removeExpenseButton.setFont(new Font("Arial", Font.BOLD, 12));
        removeExpenseButton.addActionListener(e -> presenter.moveToRemoveExpense());
        add(removeExpenseButton);
    }

    private void statsButton() {
        statsPanelButton = new JButton("");
        statsPanelButton.setPreferredSize(new Dimension(125, 50));
        statsPanelButton.setFont(new Font("Arial", Font.BOLD, 12));
        statsPanelButton.addActionListener(e -> presenter.moveToStats());
        add(statsPanelButton);
    }

    private void aboutButton() {
        aboutButton = new JButton("");
        aboutButton.setPreferredSize(new Dimension(125, 50));
        aboutButton.setFont(new Font("Arial", Font.BOLD, 12));
        aboutButton.addActionListener(e -> presenter.moveToAbout());
        add(aboutButton);
    }

    private void languageButton() {
        languageButton = new JButton("");
        languageButton.setPreferredSize(new Dimension(125, 50));
        languageButton.setFont(new Font("Arial", Font.BOLD, 12));
        JPopupMenu languageMenu = new JPopupMenu();
        for (String[] language : LANGUAGES) {
            JMenuItem item = new JMenuItem(language[0]);
            item.addActionListener(e -> {
                presenter.writeConfig(language[1]);
                presenter.changeViewLanguage();
            });
            languageMenu.add(item);
        }
        languageButton.addActionListener(e -> languageMenu.show(languageButton, 0, languageButton.getHeight()));
        add(languageButton);
    }

    public void updateButtonsTexts(HashMap<String, String> dictionary) {
        addExpenseButton.setText(dictionary.get("addExpenseButton"));
        removeExpenseButton.setText(dictionary.get("removeExpenseButton"));
        statsPanelButton.setText(dictionary.get("statsPanelButton"));
        aboutButton.setText(dictionary.get("aboutButton"));
        languageButton.setText(dictionary.get("languageButton"));
        revalidate();
        repaint();
    }
}
