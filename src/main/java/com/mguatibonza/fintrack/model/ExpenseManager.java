package com.mguatibonza.fintrack.model;

import com.mguatibonza.fintrack.enums.SortCriteria;

import java.util.ArrayList;
import java.util.HashMap;

public class ExpenseManager {
    private ArrayList<Transaction> expenses;

    public ExpenseManager() {
        this.expenses = new ArrayList<>();
    }

    public void addExpense(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException();
        }
        this.expenses.add(transaction);
    }

    public void deleteExpense(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException();
        }
        this.expenses.remove(transaction);
    }

    public void setExpenses(ArrayList<Transaction> expenses) {
        this.expenses = expenses;
    }

    public ArrayList<Transaction> getTransactions() {
        return expenses;
    }

    public String calculateStats(ArrayList<Transaction> transactions, HashMap<String, String> dictionary) {
        StringBuilder result = new StringBuilder();
        result.append(dictionary.get("transactions"));
        double totalSpent = transactions.stream().mapToDouble(Transaction::getAmount).sum();
        for (Transaction transaction : transactions) {
            result.append(transaction.getDescription()).append(": ").append(transaction.getAmount()).append(" ")
                    .append(dictionary.get("dated")).append(transaction.getDate().toString()).append("\n");
        }
        result.append(dictionary.get("totalSpend")).append(totalSpent);
        return result.toString();
    }
}
