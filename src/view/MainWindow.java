package view;

import java.awt.Toolkit;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainWindow extends Application {
    
    public Stage defaultStage;
    public static final double SCALE_FACTOR = 0.8;
    double W = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;
    double H = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;
    
    @Override
    public void start(Stage stage) throws Exception {
        this.defaultStage = stage;
        defaultStage.setTitle("Watch Your Way");
        defaultStage.setWidth(W);
        defaultStage.setHeight(H);
        defaultStage.centerOnScreen();
        defaultStage.setResizable(true);
        defaultStage.setScene(new StartMenu(defaultStage).menuScene);
        defaultStage.show();
    }
}