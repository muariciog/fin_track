package com.mguatibonza.fintrack.view.panels;

import com.mguatibonza.fintrack.Interfaces.IPresenter;
import com.mguatibonza.fintrack.model.Transaction;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class MainPanel extends JPanel {
    private static final String ABOUT_PANEL = "aboutPanel";
    private static final String ADD_PANEL = "addPanel";
    private static final String REMOVE_PANEL = "removePanel";
    private static final String STATS_PANEL = "statsPanel";

    private CardLayout cardLayout;
    private JPanel panelsManager;
    private AboutPanel aboutPanel;
    private AddExpensePanel addExpensePanel;
    private RemoveExpensePanel removeExpensePanel;
    private StatsPanel statsPanel;

    public MainPanel(IPresenter presenter) {
        this.setPreferredSize(new Dimension(670, 600));
        cardLayout = new CardLayout();
        panelsManager = new JPanel(cardLayout);
        this.setLayout(new BorderLayout());
        initComponents(presenter);
    }

    private void initComponents(IPresenter presenter) {
        addExpensePanel = new AddExpensePanel(presenter);
        panelsManager.add(addExpensePanel, ADD_PANEL);
        removeExpensePanel = new RemoveExpensePanel(presenter);
        panelsManager.add(removeExpensePanel, REMOVE_PANEL);
        statsPanel = new StatsPanel(presenter);
        panelsManager.add(statsPanel, STATS_PANEL);
        aboutPanel = new AboutPanel();
        panelsManager.add(aboutPanel, ABOUT_PANEL);
        cardLayout.show(panelsManager, ADD_PANEL);
        add(panelsManager, BorderLayout.CENTER);
    }

    public void moveToAboutPanel() {
        cardLayout.show(panelsManager, ABOUT_PANEL);
    }

    public void moveToAddPanel() {
        cardLayout.show(panelsManager, ADD_PANEL);
    }

    public void moveToRemovePanel() {
        cardLayout.show(panelsManager, REMOVE_PANEL);
    }

    public void moveToStatsPanel() {
        cardLayout.show(panelsManager, STATS_PANEL);
    }

    public void updateAddPanelTexts(HashMap<String, String> dictionary) {
        addExpensePanel.updatePanelTexts(dictionary);
    }

    public void updateRemovePanelTexts(HashMap<String, String> dictionary) {
        removeExpensePanel.updatePanelTexts(dictionary);
    }

    public void updateStatsPanelTexts(HashMap<String, String> dictionary) {
        statsPanel.updatePanelTexts(dictionary);
    }

    public void fillTransactionsCombo(ArrayList<Transaction> transactions) {
        removeExpensePanel.fillTransactionsCombo(transactions);
    }

    public void fillTypeCombo(ArrayList<String> typeNames) {
        statsPanel.fillTypeCombo(typeNames);
        addExpensePanel.fillTypeCombo(typeNames);
    }

    public void fillCriteriaCombo(ArrayList<String> criteriaNames) {
        statsPanel.fillCriteriaCombo(criteriaNames);
    }

    public void clearAddExpenseFields() {
        addExpensePanel.clearAllComponents();
    }

    public void showStats(String stats) {
        statsPanel.showStats(stats);
    }
}
