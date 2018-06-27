package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static final SceneManager SINGLETON = new SceneManager();
    private Stage applicationStage;

    public void sceneSetter(final Scene scene) {
        final Scene currentScene = scene;

        getApplicationStage().setScene(currentScene);
    }

    public Stage getApplicationStage() {
        return applicationStage;
    }

    public void setApplicationStage(final Stage stage) {
        applicationStage = stage;
    }

    public static SceneManager get() {
        return SINGLETON;
    }
}