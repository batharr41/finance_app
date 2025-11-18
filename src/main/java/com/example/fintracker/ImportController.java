package com.example.fintracker;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.List;


public class ImportController {
    @FXML
    Label infoLbl;

    Application app;
    List<File> files = null;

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
        files = fileChooser.showOpenMultipleDialog(app.stage);
        System.out.println("File:" + files);
        if (files != null) {
            StringBuilder info = new StringBuilder("Selected:");
            for (var file : files) {
                info.append("\n\t%s".formatted(file.getName()));
            }
            infoLbl.setText(info.toString());
        }
    }

}
