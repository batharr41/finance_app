package com.example.fintracker;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    Stage stage;
    Scene mainScene;
    MainController mainController;
    DB db;

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("main.fxml"));
        mainScene = new Scene(fxmlLoader.load(), 800, 600);
        mainController = fxmlLoader.getController();
        mainController.setApp(this);
        stage.setTitle("Personal Finance App");
        stage.setScene(mainScene);
        stage.show();
        db = new DB();
        db.connect();
//        changeScene(SceneKind.DASHBOARD);
          changeScene(SceneKind.IMPORT);

    }

    public void changeScene(SceneKind sceneKind) {
        var name = switch (sceneKind) {
            case DASHBOARD -> "dashboard.fxml";
            case IMPORT -> "import.fxml";
            case ADD -> "add.fxml";
            case VIEW -> "view.fxml";
        };
        try {
            FXMLLoader loader = new FXMLLoader(Application.class.getResource(name));
            mainController.setCenterContent(loader.load());
            if (sceneKind == SceneKind.ADD) {
                var cont = (AddController) loader.getController();
                cont.setApp(this);
            }
            if (sceneKind == SceneKind.VIEW) {
                var cont = (ViewController) loader.getController();
                cont.setApp(this);
                cont.loadInitialData();
            }
            if (sceneKind == SceneKind.DASHBOARD) {
                var cont = (DashboardController) loader.getController();
                cont.setApp(this);
                cont.loadInitialData();
            }
            if (sceneKind == SceneKind.IMPORT) {
                var cont = (ImportController) loader.getController();
                cont.setApp(this);
            }

        } catch (Exception e) {
            e.printStackTrace();
//            System.out.println("No scene file:" + name);
        }
    }

}
