package com.mguatibonza.fintrack.model;

import com.mguatibonza.fintrack.enums.TransactionType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Transaction {
    private TransactionType type;
    private String description;
    private double amount;
    private LocalDate date;

    public Transaction(TransactionType type, LocalDate date, String description, double amount) {
        this.type = type;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return description;
    }
}
