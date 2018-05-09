package view;

import java.awt.Toolkit;
import javafx.scene.input.KeyEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StartMenu extends Application {
    
    //Magic Numbers
    public static final double SCALE_FACTOR = 0.8;
    double W = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;
    double H = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // TODO Auto-generated method stub
        StackPane root = new StackPane();
        Scene menuScene = new Scene(root);
        Button startBtn = new Button("Play!");
        Button settingsBtn = new Button("Settings");
        Button quitBtn = new Button("Quit");
        VBox buttonContainer = new VBox();
        
        //Set CSS
        menuScene.getStylesheets().add(
                getClass().getResource("styleStartMenu.css").toExternalForm()
        );
        startBtn.setId("startBtn");
        settingsBtn.setId("settingsBtn");
        quitBtn.setId("quitBtn");
        
        primaryStage.setTitle("Watch Your Way");
        primaryStage.setWidth(W);
        primaryStage.setHeight(H);
        primaryStage.centerOnScreen();
        primaryStage.setResizable(false);  
        primaryStage.setScene(menuScene);                
        primaryStage.show();
              
        buttonContainer.setSpacing(10);
        buttonContainer.getChildren().add(startBtn);
        buttonContainer.getChildren().add(settingsBtn);
        buttonContainer.getChildren().add(quitBtn);
        root.getChildren().add(buttonContainer);
        buttonContainer.setAlignment(Pos.CENTER);
    }
    
    
    public static void main(String[] args) {
        launch(args);
    }

}
