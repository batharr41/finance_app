package com.example.fintracker;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

public class MainController {
    @FXML
    private VBox center;
    Application app;

    public void setApp(Application app) {
        this.app = app;
    }

    @FXML
    protected void onDashboardBtnClick() {
        app.changeScene(SceneKind.DASHBOARD);
    }

    @FXML
    protected void onAddBtnClick() {
        app.changeScene(SceneKind.ADD);
    }

    @FXML
    protected void onViewBtnClick() {
        app.changeScene(SceneKind.VIEW);
    }

    @FXML
    protected void onImportBtnClick() {
        app.changeScene(SceneKind.IMPORT);
    }

    public void setCenterContent(Parent newContent) {
        center.getChildren().clear();
        center.getChildren().add(newContent);
        VBox.setVgrow(newContent, javafx.scene.layout.Priority.ALWAYS);
    }

}
