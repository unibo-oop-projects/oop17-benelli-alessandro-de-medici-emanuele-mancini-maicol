package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static final SceneManager SINGLETON = new SceneManager();
    private Stage applicationStage;

    public void sceneSetter(final Scene scene) {
        final Scene currentScene = scene;

        this.getApplicationStage().setScene(currentScene);
    }

    public Stage getApplicationStage() {
        return this.applicationStage;
    }

    public void setApplicationStage(final Stage stage) {
        this.applicationStage = stage;
    }

    public static SceneManager get() {
        return SINGLETON;
    }
}
