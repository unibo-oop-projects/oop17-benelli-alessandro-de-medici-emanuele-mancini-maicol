package view;

import java.awt.Toolkit;
import java.util.concurrent.ThreadLocalRandom;

import controller.ControllerImpl;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import javafx.animation.FadeTransition;

public class StartMenu extends Application {
    
    //Magic Numbers
    public static StackPane root = new StackPane();
    public static Scene menuScene = new Scene(root);
    public static final double SCALE_FACTOR = 0.8;
    double W = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;;
    double H = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;;   
    public int FISHX = (int) -W/4;
    public int FISHY = (int) -H/6;
    public int DIRECTION = 0;
    @Override
    public void start(Stage primaryStage) throws Exception {
        // TODO Auto-generated method stub
        
        //Declarations
        Button startBtn = new Button("Play!");
        Button settingsBtn = new Button("Settings");
        Button quitBtn = new Button("Quit");
        VBox buttonContainer = new VBox();
        ImageView backgroundStartMenu = new ImageView(new Image("file:res/images/backgroundStartMenu.png"));
        ImageView fishImage = new ImageView(new Image("file:res/fish animation frame/fish_tiny.png"));
        ImageView charImage = new ImageView(new Image("file:res/char animation frame/char.png"));
        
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
        
        //Set buttons container position
        buttonContainer.setAlignment(Pos.BOTTOM_CENTER);
        buttonContainer.setPadding(new Insets(0, 0, H/5, 0)); 
        
        //Set button fade
        FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();  
        
        //Set fish animation
        final Animation fishAnimation = new SpriteAnimation(
                fishImage,
                Duration.millis(1500),
                8, 8,
                0, 26,
                26, 26);
        fishAnimation.setCycleCount(Animation.INDEFINITE);
        fishAnimation.play();         
        AnimationTimer fish = new AnimationTimer() {
        @Override
            public void handle(long current) {
            
                    if (DIRECTION == 0) {
                        FISHY++;
                        fishImage.setTranslateY(FISHY);
                        fishImage.setTranslateX(FISHX);
                        fishImage.setRotate(270);
                        if (FISHY >= (int) H/4) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                        
                    } else if (DIRECTION == 1) {
                        FISHY--;
                        fishImage.setTranslateY(FISHY);
                        fishImage.setTranslateX(FISHX);
                        fishImage.setRotate(90);
                        if (FISHY <= (int) -H/6) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    } else if (DIRECTION == 2) {
                        FISHX++;
                        fishImage.setTranslateY(FISHY);
                        fishImage.setTranslateX(FISHX);
                        fishImage.setRotate(180);
                        if (FISHX >= (int) W/4) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    } else if (DIRECTION == 3) {
                        FISHX--;
                        fishImage.setTranslateY(FISHY);
                        fishImage.setTranslateX(FISHX);
                        fishImage.setRotate(0);
                        if (FISHX <= (int) -W/4) {
                            DIRECTION = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    }
            }
        };
        fish.start();
        //Fix fish animation
        FadeTransition fishFix = new FadeTransition(Duration.millis(150), fishImage);
        fishFix.setFromValue(0.0);
        fishFix.setToValue(0.0);
        fishFix.play();
        FadeTransition fishFadeIn = new FadeTransition(Duration.millis(1000), fishImage);
        fishFadeIn.setFromValue(0.0);
        fishFadeIn.setToValue(1.0);
        fishFadeIn.setDelay(Duration.millis(150));
        fishFadeIn.play();
        //Set char dimension
        fishImage.setFitWidth(W/42);
        fishImage.setFitHeight(H/42);
        
        //Set char animation
        final Animation charAnimation = new SpriteAnimation(
                charImage,
                Duration.millis(10000),
                4, 1,
                0, 0,
                28, 48);
        charAnimation.setCycleCount(Animation.INDEFINITE);
        charAnimation.play();

        //Fix char animation
        FadeTransition charFix = new FadeTransition(Duration.millis(2500), charImage);
        charFix.setFromValue(0.0);
        charFix.setToValue(0.0);
        charFix.play();
        FadeTransition charFadeIn = new FadeTransition(Duration.millis(1000), charImage);
        charFadeIn.setFromValue(0.0);
        charFadeIn.setToValue(1.0);
        charFadeIn.setDelay(Duration.millis(2500));
        charFadeIn.play();               
        //Set char position
        charImage.setTranslateX(W/2 - W/(42));
        charImage.setTranslateY(H/4);
        //Set char dimension
        charImage.setFitWidth(W/42);
        charImage.setFitHeight(H/21);
        
        //Add elements in stackpane
        root.getChildren().add(backgroundStartMenu);
        root.getChildren().add(fishImage);
        root.getChildren().add(charImage);
        root.getChildren().add(buttonContainer);

        // startBtn event
        startBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                try {
                    ControllerImpl.play();
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }
        });
    }
}
