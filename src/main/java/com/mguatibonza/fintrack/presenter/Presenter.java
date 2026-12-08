package com.mguatibonza.fintrack.presenter;

import com.mguatibonza.fintrack.Interfaces.IPersistence;
import com.mguatibonza.fintrack.Interfaces.IPresenter;
import com.mguatibonza.fintrack.enums.SortCriteria;
import com.mguatibonza.fintrack.enums.TransactionType;
import com.mguatibonza.fintrack.model.ExpenseManager;
import com.mguatibonza.fintrack.model.Transaction;
import com.mguatibonza.fintrack.persistence.ConfigManager;
import com.mguatibonza.fintrack.persistence.JSONPersistence;
import com.mguatibonza.fintrack.view.frames.MainFrame;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;

public class Presenter implements IPresenter {
    private ExpenseManager expenseManager;
    private final MainFrame view;
    private IPersistence persistence;
    private Locale locale = Locale.getDefault();

    public Presenter() {
        this.view = new MainFrame(this);
        if (ConfigManager.readConfigLanguage().isBlank()) {
            view.firstStartDialog();
        } else {
            localeSetter(ConfigManager.readConfigLanguage());
            init();
        }
    }

    @Override
    public void init() {
        this.persistence = new JSONPersistence();
        this.expenseManager = new ExpenseManager();
        this.expenseManager.setExpenses(persistence.readExpenses());
        this.changeViewLanguage();
        this.view.initView();
    }

    private void localeSetter(String language) {
        switch (language) {
            case "es":
                locale = Locale.forLanguageTag(language);
                break;
            case "en":
                locale = Locale.ENGLISH;
                break;
            case "fr":
                locale = Locale.FRENCH;
                break;
            case "it":
                locale = Locale.ITALIAN;
                break;
            case "pt":
                locale = Locale.forLanguageTag(language);
                break;
            default:
                locale = Locale.getDefault();
                break;
        }
    }

    @Override
    public void writeConfig(String language) {
        ConfigManager.writeConfig(language);
        localeSetter(ConfigManager.readConfigLanguage());
    }

    @Override
    public void closeApp() {
        System.exit(0);
    }

    @Override
    public void changeViewLanguage() {
        HashMap<String, String> dictionary = ConfigManager.readSelectedLanguage(locale);
        view.changeTextsLanguage(dictionary);
    }

    @Override
    public void moveToAbout() {
        view.moveToAbout();
    }

    @Override
    public void moveToAddExpense() {
        view.moveToAddExpense();
    }

    @Override
    public void moveToRemoveExpense() {
        fillTransactionCombo();
        view.moveToRemoveExpense();
    }

    @Override
    public void moveToStats() {
        view.moveToStats();
    }

    @Override
    public void fillTypeCombo() {
        TransactionType[] types = TransactionType.values();
        ArrayList<String> typeNames = new ArrayList<>();
        for(TransactionType type : types) {
            typeNames.add(ConfigManager.readKey(type.toString(), locale));
        }
        view.fillTypeCombo(typeNames);
    }

    @Override
    public void fillSortCriteriaCombo(){
        SortCriteria[] criteria =  SortCriteria.values();
        ArrayList<String> criteriaNames = new ArrayList<>();
        for(SortCriteria selectedCriteria : criteria) {
            criteriaNames.add(ConfigManager.readKey(selectedCriteria.toString(), locale));
        }
        view.fillCriteriaCombo(criteriaNames);
    }

    @Override
    public void addTransaction(String amount, LocalDate dateToSend, TransactionType type, String description) {
        try {
            Transaction transaction = new Transaction(type, dateToSend, description, Double.parseDouble(amount));
            expenseManager.addExpense(transaction);
        } catch (NumberFormatException e) {
            showError("numberFormatExceptionError");
        }
        view.clearAddExpenseFields();
        persistence.saveExpenses(expenseManager.getTransactions());
    }

    @Override
    public void removeTransaction(Transaction transactionToRemove){
        expenseManager.deleteExpense(transactionToRemove);
        fillTransactionCombo();
        persistence.saveExpenses(expenseManager.getTransactions());
    }

    @Override
    public void showError(String error) {
        view.showError(ConfigManager.readKey(error, locale));
    }

    @Override
    public void fillTransactionCombo(){
        view.fillTransactionsCombo(expenseManager.getTransactions());
    }

    @Override
    public void showStats(TransactionType type, SortCriteria criteria) {
        ArrayList<Transaction> transactions = expenseManager.getTransactions();
        switch (criteria) {
            case AMOUNT_ASCENDING ->
                    filterTypeTransaction(new ArrayList<>(transactions.stream().sorted(Comparator.comparing(Transaction::getAmount)).toList()), type);
            case CREATED_DATE_ASCENDING ->
                    filterTypeTransaction(new ArrayList<>(transactions.stream().sorted(Comparator.comparing(Transaction::getDate)).toList()), type);
            case AMOUNT_DESCENDING ->
                    filterTypeTransaction(new ArrayList<>(transactions.stream().sorted(Comparator.comparing(Transaction::getAmount).reversed()).toList()), type);
            case CREATED_DATE_DESCENDING ->
                    filterTypeTransaction(new ArrayList<>(transactions.stream().sorted(Comparator.comparing(Transaction::getDate).reversed()).toList()), type);
        }
    }

    private void filterTypeTransaction(ArrayList<Transaction> transactions, TransactionType type) {
        ArrayList<Transaction> filteredTransactions = new ArrayList<>(transactions.stream().filter(e -> e.getType().equals(type)).toList());
        view.showStats(expenseManager.calculateStats(filteredTransactions, ConfigManager.readSelectedLanguage(locale)));
    }
}
