package com.mguatibonza.fintrack.Interfaces;

import com.mguatibonza.fintrack.model.Transaction;

import java.util.ArrayList;

public interface IPersistence {
    void saveExpenses(ArrayList<Transaction> expenses);
    ArrayList<Transaction> readExpenses();
}
