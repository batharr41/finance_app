package com.example.fintracker;

import javafx.scene.control.Alert;

public class Utils {
    public static String getFileExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "";
        }

        int lastDotIndex = filename.lastIndexOf('.');

        // Check if the dot exists and is not the very first character
        if (lastDotIndex > 0 && lastDotIndex < filename.length() - 1) {
            return filename.substring(lastDotIndex + 1);
        }

        return ""; // No extension found or invalid filename format
    }

    public static double tryParseDouble(String num) {
        return tryParseDouble(num, 0);
    }

    public static double tryParseDouble(String num, double def) {
        try {
            return Double.parseDouble(num);
        } catch (Exception e) {
            return def;
        }
    }

    public static void showInfoAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

}
