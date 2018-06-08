package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage applicationStage;
    private static Scene currentScene;
    
    public SceneManager(Scene scene) {
        currentScene = scene;
    }
    
    public static void sceneSetter(Scene scene) {
        currentScene = scene;
        
        getApplicationStage().setScene(currentScene);
    }
      
    public static Stage getApplicationStage() {
        return applicationStage;
    }

    public static void setApplicationStage(Stage stage) {
        applicationStage = stage;
    }
    
    public static Scene getLocalScene() {        
        return currentScene;
    }
    
    public static void setLocalScene(Scene scene) {
        currentScene = scene;
    }
}