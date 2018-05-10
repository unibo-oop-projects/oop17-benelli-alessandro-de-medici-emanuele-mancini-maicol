package view;

import java.awt.Toolkit;
import java.util.concurrent.ThreadLocalRandom;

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
import javafx.util.Duration;
import javafx.animation.Animation;
import javafx.animation.AnimationTimer;

public class StartMenu extends Application {
    
    //Magic Numbers
    public static final double SCALE_FACTOR = 0.8;
    double W = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;
    double H = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;   
    public int FISHX = (int) -W/4;
    public int FISHY = (int) -H/6;
    public int DIRECTION = 0;
    public int RANDOMNUM = ThreadLocalRandom.current().nextInt(0, 5);
    @Override
    public void start(Stage primaryStage) throws Exception {
        // TODO Auto-generated method stub
        
        //Declarations
        StackPane root = new StackPane();
        Scene menuScene = new Scene(root);
        Button startBtn = new Button("Play!");
        Button settingsBtn = new Button("Settings");
        Button quitBtn = new Button("Quit");
        VBox buttonContainer = new VBox();
        ImageView backgroundStartMenu = new ImageView(new Image("file:res/images/backgroundStartMenu.png"));
        ImageView fish_animation = new ImageView(new Image("file:res/fish animation frame/fish_tiny.png"));
        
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
        primaryStage.setResizable(false);  
        primaryStage.setScene(menuScene);;                
        primaryStage.show();
        
        //Set background               
        backgroundStartMenu.fitWidthProperty().bind(root.widthProperty()); 
        backgroundStartMenu.fitHeightProperty().bind(root.heightProperty());
        
        //Set button
        buttonContainer.setSpacing(H/50);
        buttonContainer.getChildren().addAll(startBtn, settingsBtn, quitBtn);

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
        
        //Set fish animation
        final Animation animation = new SpriteAnimation(
                fish_animation,
                Duration.millis(1500),
                8, 8,
                0, 26,
                26, 26);
        animation.setCycleCount(Animation.INDEFINITE);
        animation.play();        

        AnimationTimer timer = new AnimationTimer() {
        @Override
            public void handle(long current) {
            
                    if (DIRECTION == 0) {
                        FISHY++;
                        fish_animation.setTranslateY(FISHY);
                        fish_animation.setTranslateX(FISHX);
                        fish_animation.setRotate(270);
                        if (FISHY >= (int) H/4) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                        
                    } else if (DIRECTION == 1) {
                        FISHY--;
                        fish_animation.setTranslateY(FISHY);
                        fish_animation.setTranslateX(FISHX);
                        fish_animation.setRotate(90);
                        if (FISHY <= (int) -H/6) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    } else if (DIRECTION == 2) {
                        FISHX++;
                        fish_animation.setTranslateY(FISHY);
                        fish_animation.setTranslateX(FISHX);
                        fish_animation.setRotate(180);
                        if (FISHX >= (int) W/4) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    } else if (DIRECTION == 3) {
                        FISHX--;
                        fish_animation.setTranslateY(FISHY);
                        fish_animation.setTranslateX(FISHX);
                        fish_animation.setRotate(0);
                        if (FISHX <= (int) -W/4) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    }
            }
        };
        timer.start();
        
        //Add elements in stackpane
        root.getChildren().add(backgroundStartMenu);
        root.getChildren().add(fish_animation);
        root.getChildren().add(buttonContainer);

    }
}
