package com.example.fintracker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AddController {

    @FXML
    ComboBox<String> categoryCombo;
    @FXML
    DatePicker dateFld;
    @FXML
    TextField infoFld;
    @FXML
    TextField amountFld;

    @FXML
    Label infoLbl;
    Application app;

    public AddController() {
        System.out.println("Loaded add");
    }

    public void setApp(Application app) {
        this.app = app;
    }

    @FXML
    public void initialize() {
        ObservableList<String> options = FXCollections.observableArrayList("Shopping", "Salary", "Utilities", "Entertainment");
        categoryCombo.setItems(options);
        categoryCombo.getSelectionModel().selectFirst();

        String pattern = "yyyy-MM-dd";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        dateFld.setPromptText(pattern);
        dateFld.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate date) {
                return date != null ? formatter.format(date) : "";
            }
            @Override
            public LocalDate fromString(String text) {
                if (text == null || text.trim().isEmpty()) return null;
                return LocalDate.parse(text, formatter);
            }
        });
    }

    @FXML
    protected void onAddBtnClick() {
        infoLbl.setText("");
        infoLbl.setStyle("-fx-text-fill: red;");

        var dateStr = dateFld.getEditor().getText();
        var categoryStr = categoryCombo.getSelectionModel().getSelectedItem();
        var infoStr = infoFld.getText().trim();
        var amountStr = amountFld.getText().trim();

        if (dateStr.isEmpty() || categoryStr.isEmpty() || amountStr.isEmpty()) {
            System.err.println("Date: %s, cat: %s, amount: %s ".formatted(dateStr,categoryStr,amountStr));
            infoLbl.setText("Date, Category, and Amount fields are required.");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            infoLbl.setText("Invalid amount format. Please enter a valid number.");
            return;
        }

        try {
            app.db.addRecord( dateStr, categoryStr,  infoStr, amount );
            infoLbl.setText("Record added successfully!");
            infoLbl.setStyle("-fx-text-fill: green;");
            dateFld.getEditor().clear();
            categoryCombo.getEditor().clear();
            infoFld.clear();
            amountFld.clear();
        } catch (Exception e) {
            infoLbl.setText("Failed to save record: " + e.getMessage());
            System.err.println("Error saving record: " + e.getMessage());
        }
    }
}

