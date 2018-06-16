package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static final SceneManager sceneManager = new SceneManager();
    private Stage applicationStage;
    private Scene currentScene;

    public void sceneSetter(Scene scene) {
        currentScene = scene;
        
        getApplicationStage().setScene(currentScene);
    }
      
    public Stage getApplicationStage() {
        return applicationStage;
    }

    public void setApplicationStage(Stage stage) {
        applicationStage = stage;
    }
    
    public static SceneManager get() {
        return sceneManager;
    }
}