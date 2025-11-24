package com.example.fintracker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.*;


public class ImportController {
    @FXML
    Label infoLbl;
    @FXML
    Label detectedColsLbl;
    @FXML
    TextField headersTxt;
    @FXML
    TextField ignoresTxt;
    @FXML
    ComboBox<String> dateCombo;
    @FXML
    ComboBox<String> categoryCombo;
    @FXML
    ComboBox<String> infoCombo;
    @FXML
    ComboBox<String> amountCombo;
    @FXML
    ComboBox<String> withdrawCombo;
    @FXML
    ComboBox<String> depositCombo;
    @FXML
    TableView<Record> listTbl;

    private TableColumn<Record, String> dateCol;
    private TableColumn<Record, String> categoryCol;
    private TableColumn<Record, String> infoCol;
    private TableColumn<Record, Double> amountCol; // Note: Double type
    private final ObservableList<Record> recordsList = FXCollections.observableArrayList();

    Application app;
    File file = null;

    Map<String, Csv> tables;

    public ImportController() {
        tables = new HashMap<>();
    }

    @FXML
    public void initialize() {
        dateCol = new TableColumn<>();
        categoryCol = new TableColumn<>();
        infoCol = new TableColumn<>();
        amountCol = new TableColumn<>();
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        infoCol.setCellValueFactory(new PropertyValueFactory<>("info"));
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        dateCol.setText("Date");
        categoryCol.setText("Category");
        infoCol.setText("Description");
        amountCol.setText("Amount");
        var cols = List.of(dateCol, categoryCol, infoCol, amountCol);
        for (var col : cols) {
            col.setPrefWidth(150);
            listTbl.getColumns().add(col);
        }
        infoCol.setPrefWidth(250);
        categoryCol.setPrefWidth(200);
        listTbl.setItems(recordsList);

        updateFields();
    }

    public void setApp(Application app) {
        this.app = app;
    }

    public void onSelectFileClicked() {
        System.out.println("Select file");
        var fileChooser = new FileChooser();
        fileChooser.setTitle("Select Data File to Import");
        fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
        String description = "Data Files (CSV, PDF)";
        String csvPattern = "*.csv";
        String pdfPattern = "*.pdf";
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter(description, csvPattern, pdfPattern);
        fileChooser.getExtensionFilters().add(extFilter);
        file = fileChooser.showOpenDialog(app.stage);
        System.out.println("File:" + file);
        if (file != null) {
            infoLbl.setText("Selected file: %s".formatted(file.getName()));
        }
    }

    public void onLoadClicked() {
        if (file == null) return;
        readFile(file);
    }

    public void onViewClicked() {
        viewData();
    }

    public void onSaveClicked() {
        saveData();
    }

    void readFile(File file) {
        ReadCSV merger = new ReadCSV();
        if (Utils.getFileExtension(file.getName()).equals("csv")) {
            var headers = Arrays.stream(headersTxt.getText()
                            .split(","))
                    .map(s -> s.toLowerCase().trim())
                    .toList();
            tables = merger.readMixed(file, headers);
            updateFields();
        }
        if (Utils.getFileExtension(file.getName()).equals("pdf")) {
            TabulaExtractor extractor = new TabulaExtractor();
            List<File> filesToProcess = new ArrayList<>();
            filesToProcess.add(file);
            List<String> results = extractor.extractTables(filesToProcess);
            if (!results.isEmpty()) {
                var headers = Arrays.stream(headersTxt.getText()
                                .split(","))
                        .map(s -> s.toLowerCase().trim())
                        .toList();
                tables = merger.readMixed(new File(results.getFirst()), headers);
                updateFields();
            }
        }

    }

    void updateFields() {
        var table = getTable();
        if (table == null) return;
        detectedColsLbl.setText("Detected Columns: %s".formatted(table.header.toString()));
        var combos = List.of(dateCombo, categoryCombo, infoCombo, amountCombo, depositCombo, withdrawCombo);
        for (var i = 0; i < combos.size(); i++) {
            var combo = combos.get(i);
            var options = new ArrayList<>(table.header);
            options.add("<ignore>");
            combo.setItems(FXCollections.observableArrayList(options));
            var index = Math.min(i, options.size() - 1);
            combo.getSelectionModel().select(index);
        }
    }

    Csv getTable() {
        if (tables == null || tables.isEmpty()) return null;
        var keys = tables.keySet().toArray();
        return tables.get(keys[0]);
    }

    void viewData() {
        var table = getTable();
        if (table == null) return;
        var combos = List.of(dateCombo, categoryCombo, infoCombo, amountCombo, depositCombo, withdrawCombo);
        recordsList.clear();
        var dateIdx = getColIndex(dateCombo.getSelectionModel().getSelectedItem());
        var categoryIdx = getColIndex(categoryCombo.getSelectionModel().getSelectedItem());
        var infoIdx = getColIndex(infoCombo.getSelectionModel().getSelectedItem());
        var amountIdx = getColIndex(amountCombo.getSelectionModel().getSelectedItem());
        var depositIdx = getColIndex(depositCombo.getSelectionModel().getSelectedItem());
        var withdrawIdx = getColIndex(withdrawCombo.getSelectionModel().getSelectedItem());
        var ignores = Arrays.stream(ignoresTxt.getText().toLowerCase().split(",")).filter(s -> !s.trim().isEmpty()).toList();
        for (var row : table.rows) {
            if (!ignores.isEmpty()) {
                var skip = false;
                var allRowData = row.toString().toLowerCase();
                for (var ignore : ignores) {
                    if (allRowData.contains(ignore)) {
                        skip = true;
                        break;
                    }
                }
                if (skip) {
                    continue;
                }
            }
            var date = dateIdx == -1 ? "" : row.get(dateIdx);
            var info = infoIdx == -1 ? "" : row.get(infoIdx);
            var category = categoryIdx == -1 ? "" : row.get(categoryIdx);
            var amount = amountIdx == -1 ? 0 : Utils.tryParseDouble(row.get(amountIdx));
            var deposit = depositIdx == -1 ? "" : row.get(depositIdx);
            var withdraw = withdrawIdx == -1 ? "" : row.get(withdrawIdx);
            if (amountIdx == -1) {
                amount = Utils.tryParseDouble(deposit) - Utils.tryParseDouble(withdraw);
            }
            var record = new Record(0, date, category, info, amount);
            recordsList.add(record);
        }
    }

    void saveData() {
        for (var record : recordsList) {
            app.db.addRecord(record);
        }
        Utils.showInfoAlert("Finance Tracker", "Save Successful", "Saved %d records!".formatted(recordsList.size()));
    }

    int getColIndex(String colName) {
        var table = getTable();
        if (table == null) return -1;
        return table.header.indexOf(colName);
    }

}
