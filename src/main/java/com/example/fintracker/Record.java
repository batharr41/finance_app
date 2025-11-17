package com.example.fintracker;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Record {
    private final StringProperty date;
    private final StringProperty category;
    private final StringProperty info;
    private final DoubleProperty amount;

    public Record(String date, String category, String info, double amount) {
        this.date = new SimpleStringProperty(date);
        this.category = new SimpleStringProperty(category);
        this.info = new SimpleStringProperty(info);
        this.amount = new SimpleDoubleProperty(amount);
    }

    // --- Getters for the TableView ---

    public String getDate() { return date.get(); }
    public String getCategory() { return category.get(); }
    public String getInfo() { return info.get(); }
    public double getAmount() { return amount.get(); }

    // --- Property Getters (Required for TableView binding) ---

    public StringProperty dateProperty() { return date; }
    public StringProperty categoryProperty() { return category; }
    public StringProperty infoProperty() { return info; }
    public DoubleProperty amountProperty() { return amount; }
}