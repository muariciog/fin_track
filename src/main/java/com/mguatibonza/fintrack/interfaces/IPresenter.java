package com.mguatibonza.fintrack.interfaces;

import com.mguatibonza.fintrack.enums.SortCriteria;
import com.mguatibonza.fintrack.enums.TransactionType;
import com.mguatibonza.fintrack.model.Transaction;

import java.time.LocalDate;

public interface IPresenter {
    void init();

    void writeConfig(String language);

    void closeApp();

    void changeViewLanguage();

    void moveToAbout();

    void moveToAddExpense();

    void moveToRemoveExpense();

    void moveToStats();

    void fillTypeCombo();

    void fillSortCriteriaCombo();

    void addTransaction(String amount, LocalDate dateToSend, TransactionType type, String description);

    void removeTransaction(Transaction transactionToRemove);

    void showError(String error);

    void fillTransactionCombo();

    void showStats(TransactionType type, SortCriteria criteria);
}
