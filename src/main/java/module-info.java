module com.example.fintracker {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires eu.hansolo.tilesfx;
    requires java.sql;
    requires javafx.base;
    requires org.apache.commons.csv;
    requires org.apache.pdfbox;

    opens com.example.fintracker to javafx.fxml;
    exports com.example.fintracker;
}