package com.example.fintracker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class AddController {

    @FXML
    ComboBox<String> categoryCombo;

    public AddController() {
        System.out.println("Loaded add");
    }

    @FXML
    public void initialize() {
        ObservableList<String> options = FXCollections.observableArrayList("Shopping", "Salary", "Utilities", "Entertainment");
        categoryCombo.setItems(options);
        categoryCombo.getSelectionModel().selectFirst();
    }
}
