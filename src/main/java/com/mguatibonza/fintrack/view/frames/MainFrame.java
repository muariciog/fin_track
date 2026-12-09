package com.mguatibonza.fintrack.view.frames;

import com.mguatibonza.fintrack.interfaces.IPresenter;
import com.mguatibonza.fintrack.model.Transaction;
import com.mguatibonza.fintrack.view.dialogs.LanguageSelectionDialog;
import com.mguatibonza.fintrack.view.panels.MainPanel;
import com.mguatibonza.fintrack.view.panels.NavigationPanel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class MainFrame extends JFrame {
    private IPresenter presenter;
    private MainPanel mainPanel;
    private NavigationPanel navigationPanel;

    public MainFrame(IPresenter presenter) {
        this.setSize(800, 600);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(5,5));
        this.initComponents(presenter);
        this.presenter = presenter;
    }

    private void initComponents(IPresenter presenter) {
        navigationPanel = new NavigationPanel(presenter);
        add(navigationPanel, BorderLayout.WEST);
        mainPanel = new MainPanel(presenter);
        add(mainPanel, BorderLayout.CENTER);
    }

    public void firstStartDialog() {
        new LanguageSelectionDialog(presenter);
    }

    public void initView() {
        presenter.fillTypeCombo();
        presenter.fillSortCriteriaCombo();
        this.setVisible(true);
    }

    public void changeTextsLanguage(HashMap<String, String> dictionary){
        presenter.fillSortCriteriaCombo();
        presenter.fillTypeCombo();
        navigationPanel.updateButtonsTexts(dictionary);
        mainPanel.updateAddPanelTexts(dictionary);
        mainPanel.updateRemovePanelTexts(dictionary);
        mainPanel.updateStatsPanelTexts(dictionary);
    }

    public void moveToAbout(){
        mainPanel.moveToAboutPanel();
    }

    public void moveToStats() {
        mainPanel.moveToStatsPanel();
    }

    public void moveToRemoveExpense() {
        mainPanel.moveToRemovePanel();
    }

    public void moveToAddExpense() {
        mainPanel.moveToAddPanel();
    }

    public void fillTransactionsCombo(ArrayList<Transaction> transactions) {
        mainPanel.fillTransactionsCombo(transactions);
    }

    public void fillTypeCombo(ArrayList<String> typeNames) {
        mainPanel.fillTypeCombo(typeNames);
    }

    public void fillCriteriaCombo(ArrayList<String> criteriaNames) {
        mainPanel.fillCriteriaCombo(criteriaNames);
    }

    public void showError(String numberFormatExceptionError) {
        JOptionPane.showMessageDialog(this, numberFormatExceptionError);
    }

    public void clearAddExpenseFields() {
        mainPanel.clearAddExpenseFields();
    }

    public void showStats(String stats) {
        mainPanel.showStats(stats);
    }
}
