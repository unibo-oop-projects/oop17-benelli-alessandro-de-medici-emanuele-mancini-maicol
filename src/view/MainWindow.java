package view;

import java.io.IOException;
import javafx.application.Application;
import javafx.stage.Stage;
import utilities.Utilities;

public class MainWindow extends Application {
    
    public Stage defaultStage;
    
    @Override
    public void start(Stage stage) throws IOException {        
        this.defaultStage = stage;
        defaultStage.setTitle("Watch Your Way");
        defaultStage.setWidth(Utilities.W);
        defaultStage.setHeight(Utilities.H);
        defaultStage.centerOnScreen();
        defaultStage.setResizable(true);
        defaultStage.setScene(new StartMenu(defaultStage).menuScene);
        defaultStage.show();
    }
}