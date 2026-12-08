package com.mguatibonza.fintrack.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mguatibonza.fintrack.Interfaces.IPersistence;
import com.mguatibonza.fintrack.model.Transaction;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

public class JSONPersistence implements IPersistence {
    private static final String FILE_PATH = "data/expenses.json";

    private Gson gsonInstance;

    public JSONPersistence() {
        gsonInstance = new GsonBuilder().registerTypeAdapter(LocalDate.class, new LocalDateAdapterForJSON())
                .setPrettyPrinting().create();
    }

    private void ensureFileExists() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            return;
        }
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void saveExpenses(ArrayList<Transaction> expenses) {
        String jsonToSave = gsonInstance.toJson(expenses);
        ensureFileExists();
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            writer.write(jsonToSave);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<Transaction> readExpenses() {
        ArrayList<Transaction> expenses;
        ensureFileExists();
        try (FileReader reader = new FileReader(FILE_PATH)) {
            Transaction[] transactions = gsonInstance.fromJson(reader, Transaction[].class);
            expenses = transactions == null ? new ArrayList<>() : new ArrayList<>(Arrays.stream(transactions).toList());
        } catch (IOException e) {
            expenses = new ArrayList<>();
        }
        return expenses;
    }
}
