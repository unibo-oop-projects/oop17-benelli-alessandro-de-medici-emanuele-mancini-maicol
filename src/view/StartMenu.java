package view;

import java.awt.Toolkit;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
        ImageView backgroundStartMenu = new ImageView(new Image("file:res/backgroundStartMenu.png"));
        
        //Set CSS
        menuScene.getStylesheets().add(getClass().getResource("styleStartMenu.css").toExternalForm());
        startBtn.setId("startBtn");
        settingsBtn.setId("settingsBtn");
        quitBtn.setId("quitBtn");
        
        //Set Window
        primaryStage.setTitle("Watch Your Way");
        primaryStage.setWidth(W);
        primaryStage.setHeight(H);
        primaryStage.centerOnScreen();
        primaryStage.setResizable(true);  
        primaryStage.setScene(menuScene);                
        primaryStage.show();
        
        //Set background               
        backgroundStartMenu.fitWidthProperty().bind(root.widthProperty()); 
        backgroundStartMenu.fitHeightProperty().bind(root.heightProperty());
        root.getChildren().add(backgroundStartMenu);
        
        //Set button
        buttonContainer.setSpacing(H/50);
        buttonContainer.getChildren().addAll(startBtn, settingsBtn, quitBtn);
        root.getChildren().add(buttonContainer);

        //Set button dimensions
        startBtn.setPrefWidth(W/2);
        startBtn.setPrefHeight(H/6);
        settingsBtn.setPrefWidth(W/4);
        settingsBtn.setPrefHeight(H/12);
        quitBtn.setPrefWidth(W/4);
        quitBtn.setPrefHeight(H/12);
        
        //Set button container position
        buttonContainer.setAlignment(Pos.BOTTOM_CENTER);
        buttonContainer.setPadding(new Insets(0, 0, H/5, 0)); 
    }
    
    public static void main(String[] args) {
        launch(args);
    }

}
