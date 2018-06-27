package view;

import controller.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;
import utilities.Utilities;
import view.menu.StartMenu;

public class MainWindow extends Application {

    private Stage defaultStage;

    public void start(final Stage stage) {
        this.defaultStage = stage;
        SceneManager.get().setApplicationStage(this.defaultStage);

        this.defaultStage.setTitle("Watch Your Way");
        this.defaultStage.setWidth(Utilities.W);
        this.defaultStage.setHeight(Utilities.H);
        this.defaultStage.centerOnScreen();
        this.defaultStage.setResizable(true);
        SceneManager.get().sceneSetter(StartMenu.get().getScene());
        this.defaultStage.show();
    }
}