package com.example.fintracker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ViewController {

    @FXML
    TableView<Record> listTbl;

    @FXML
    private TableColumn<Record, String> dateCol;
    @FXML
    private TableColumn<Record, String> categoryCol;
    @FXML
    private TableColumn<Record, String> infoCol;
    @FXML
    private TableColumn<Record, Double> amountCol; // Note: Double type

    private final ObservableList<Record> recordsList = FXCollections.observableArrayList();

    private Application app;

    public void setApp(Application app) {
        this.app = app;
    }

    @FXML
    public void initialize() {
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        infoCol.setCellValueFactory(new PropertyValueFactory<>("info"));
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        listTbl.setItems(recordsList);
    }

    public void loadInitialData() {
        for (var rec : app.db.getAllRecords()) {
            recordsList.add(rec);
        }
        recordsList.add(new Record("2025-11-15", "Salary", "Monthly Paycheck", 3500.00));
        recordsList.add(new Record("2025-11-16", "Groceries", "Weekly Food Run", -85.50));
        recordsList.add(new Record("2025-11-16", "Utilities", "Electricity Bill", -45.00));
    }

    public void addRecordToTable(Record record) {
        recordsList.add(record);
    }


}
