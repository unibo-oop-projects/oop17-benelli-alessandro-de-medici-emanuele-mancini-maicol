package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class ControllerImpl {

    public static Stage localStage;
    public static Scene localScene;
    
    public ControllerImpl(Stage stage, Scene scene) {
        ControllerImpl.localStage = stage;
        ControllerImpl.localScene = scene;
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
        ControllerImpl.localScene = scene;
    }
    
    public Scene getLocalScene() {        
        return localScene;
    }
}