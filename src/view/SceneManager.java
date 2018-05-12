package view;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage localStage;
    private static Scene localScene;
    
    public SceneManager(Stage stage, Scene scene) {
        localStage = stage;
        localScene = scene;
    }
    
    public static void sceneSetter(Stage stage, Scene scene) {
        localStage = stage;
        localScene = scene;
        
        localStage.setScene(localScene);
    }
    
    public Stage getLocalStage() {
        return localStage;
    }
        
    public void setLocalScene(Scene scene) {
        localScene = scene;
    }
    
    public Scene getLocalScene() {        
        return localScene;
    }
}