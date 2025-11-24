package com.example.fintracker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.SelectionMode;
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
        listTbl.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    public void loadInitialData() {
        for (var rec : app.db.getAllRecords()) {
            recordsList.add(rec);
        }
    }

    public void deleteSelected() {
        var selected = listTbl.getSelectionModel().getSelectedItems();
        if (selected == null) return;
        if (!Utils.showConfirm("Delete %d Records?".formatted(selected.size()))) return;
        for (var sel : selected) {
            recordsList.remove(sel);
            app.db.deleteRecord(sel);
        }
    }

    public void deleteAll() {
        if (!Utils.showConfirm("Delete All Records?")) return;
        recordsList.clear();
        app.db.deleteAll();
    }

}
