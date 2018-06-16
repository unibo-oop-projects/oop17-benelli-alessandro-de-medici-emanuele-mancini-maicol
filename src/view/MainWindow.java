package view;

import controller.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;
import utilities.Utilities;
import view.menu.StartMenu;

public class MainWindow extends Application {

    private Stage defaultStage;

    @Override
    public void start(Stage stage) {
        this.defaultStage = stage;
        SceneManager.get().setApplicationStage(this.defaultStage);

        this.defaultStage.setTitle("Watch Your Way");
        this.defaultStage.setWidth(Utilities.W);
        this.defaultStage.setHeight(Utilities.H);
        this.defaultStage.centerOnScreen();
        this.defaultStage.setResizable(true);
        this.defaultStage.setScene(new StartMenu().menuScene);
        this.defaultStage.show();
    }
}