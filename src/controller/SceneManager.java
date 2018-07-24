package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Class that manages application's stage and scenes.
 *
 */
public class SceneManager {

    private static final SceneManager SINGLETON = new SceneManager();
    private Stage applicationStage;

    /**
     * Method called to set a scene in the stage.
     * 
     * @param scene
     *            to be set in the stage
     */
    public void sceneSetter(final Scene scene) {
        final Scene currentScene = scene;

        this.getApplicationStage().setScene(currentScene);
    }

    /**
     * Method that returns the application stage.
     * 
     * @return the application stage
     */
    public Stage getApplicationStage() {
        return this.applicationStage;
    }

    /**
     * Method called to set the application stage.
     * 
     * @param stage
     *            to be set in the application
     */
    public void setApplicationStage(final Stage stage) {
        this.applicationStage = stage;
    }

    /**
     * Method that returns an instance of SceneManager.
     * 
     * @return an instance of SceneManager
     */
    public static SceneManager get() {
        return SINGLETON;
    }
}
