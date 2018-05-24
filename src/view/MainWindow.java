package view;

import javafx.application.Application;
import javafx.stage.Stage;
import utilities.Utilities;

public class MainWindow extends Application {
    
    public static Stage defaultStage;
    
    @Override
    public void start(Stage stage) {        
        defaultStage = stage;
        defaultStage.setTitle("Watch Your Way");
        defaultStage.setWidth(Utilities.W);
        defaultStage.setHeight(Utilities.H);
        defaultStage.centerOnScreen();
        defaultStage.setResizable(true);
        defaultStage.setScene(new StartMenu(defaultStage).menuScene);
        defaultStage.show();
    }
}