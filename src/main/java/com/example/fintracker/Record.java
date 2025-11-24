package com.example.fintracker;

import javafx.beans.property.*;

public class Record {
    private final IntegerProperty id;
    private final StringProperty date;
    private final StringProperty category;
    private final StringProperty info;
    private final DoubleProperty amount;

    public Record(int id, String date, String category, String info, double amount) {
        this.id = new SimpleIntegerProperty(id);
        this.date = new SimpleStringProperty(date);
        this.category = new SimpleStringProperty(category);
        this.info = new SimpleStringProperty(info);
        this.amount = new SimpleDoubleProperty(amount);
    }

    // --- Getters for the TableView ---

    public int getId() { return id.get(); }
    public String getDate() { return date.get(); }
    public String getCategory() { return category.get(); }
    public String getInfo() { return info.get(); }
    public double getAmount() { return amount.get(); }

    // --- Property Getters (Required for TableView binding) ---

    public StringProperty dateProperty() { return date; }
    public StringProperty categoryProperty() { return category; }
    public StringProperty infoProperty() { return info; }
    public DoubleProperty amountProperty() { return amount; }

    @Override
    public String toString() {
        return "Record{" +
                "id=" + id.get() +
                ", date='" + date.get() + '\'' +
                ", category='" + category.get() + '\'' +
                ", info='" + info.get() + '\'' +
                ", amount=" + amount.get() +
                '}';
    }
}