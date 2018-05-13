package view;

import java.util.concurrent.ThreadLocalRandom;
import controller.SoundManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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
import javafx.application.Platform;
import utilities.Utilities;


public class StartMenu {
    
    //Magic Numbers
    private StackPane root = new StackPane();
    private SoundManager menuMusic = new SoundManager();
    public Scene menuScene = new Scene(root);

    private double fishX = (int) -Utilities.W/3;
    private double fishY = (int) -Utilities.H/6;
    private double leafY = (int) Utilities.H/3;
    private double leafX = (int) (- Utilities.W/2 + (Utilities.W/(42) * 4));
    private int directionFish = 0;
    private int directionLeaf = 0;
    private long lastUpdate = 0 ;
    
    public StartMenu(Stage stage){

        //Declarations
        Button startBtn = new Button("Play!");
        Button settingsBtn = new Button("Settings");
        Button quitBtn = new Button("Quit");
        VBox buttonContainer = new VBox();
        ImageView backgroundStartMenu = new ImageView(new Image("file:res/images/backgroundStartMenu.png"));
        ImageView fishImage = new ImageView(new Image("file:res/fish animation frame/fish_tiny.png"));
        ImageView fishStaticImage = new ImageView(new Image("file:res/fish animation frame/fish_tiny.png"));
        ImageView charImage = new ImageView(new Image("file:res/char animation frame/char.png"));
        ImageView waterlilyImage = new ImageView(new Image("file:res/images/waterlily.png"));

        //Set song
        menuMusic.startMusic("res/songs/menuMusic.mp3");
        //Fix song
        stage.setOnCloseRequest(windowEvent -> {
           SoundManager.mediaPlayer.stop();
        });
               
        //Set CSS
        menuScene.getStylesheets().add(getClass().getResource("styleStartMenu.css").toExternalForm());
        startBtn.setId("startBtn");
        settingsBtn.setId("settingsBtn");
        quitBtn.setId("quitBtn");
        
        //Set Window
        stage.setScene(menuScene);
        
        //Set background dimensions           
        backgroundStartMenu.fitWidthProperty().bind(root.widthProperty()); 
        backgroundStartMenu.fitHeightProperty().bind(root.heightProperty());
        
        //Set button dimensions
        startBtn.setPrefWidth(Utilities.W/2);
        startBtn.setPrefHeight(Utilities.H/6);
        startBtn.setStyle(String.format("-fx-font-size: %dpx;", (int)(Utilities.H/12)));
        settingsBtn.setPrefWidth(Utilities.W/4);
        settingsBtn.setPrefHeight(Utilities.H/12);
        settingsBtn.setStyle(String.format("-fx-font-size: %dpx;", (int)(Utilities.H/24)));
        quitBtn.setPrefWidth(Utilities.W/4);
        quitBtn.setPrefHeight(Utilities.H/12);
        quitBtn.setStyle(String.format("-fx-font-size: %dpx;", (int)(Utilities.H/24)));
        
        //Insert button
        buttonContainer.getChildren().addAll(startBtn, settingsBtn, quitBtn);
        
        //Set buttons container settings
        buttonContainer.setAlignment(Pos.BOTTOM_CENTER);
        buttonContainer.setPadding(new Insets(0, 0, Utilities.H/5, 0)); 
        buttonContainer.setSpacing(Utilities.H/50);
        
        //Set button container fade
        FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();  
        
        //Set waterlily
        waterlilyImage.setTranslateX(leafX);
        waterlilyImage.setTranslateY(leafY);
        waterlilyImage.setFitWidth(Utilities.W/84);
        waterlilyImage.setFitHeight(Utilities.H/84);
        //Set waterlily animation
        waterlilyImage.setRotate(215);
        AnimationTimer leaf = new AnimationTimer() {
        @Override
            public void handle(long now) {
                if (now - lastUpdate >= 50000000) {
                    
                    if (directionLeaf == 0) {
                        leafX += 0.1;
                        waterlilyImage.setTranslateX(leafX);
                        waterlilyImage.setTranslateY(leafY);
                        lastUpdate = now ;
                        if (leafX >= (int) (- Utilities.W/2 + (Utilities.W/(42) * 4)+5)) {
                            directionLeaf = 1;
                        }
                        
                    } else if (directionLeaf == 1) {
                        leafX -= 0.1;
                        waterlilyImage.setTranslateX(leafX);
                        waterlilyImage.setTranslateY(leafY);
                        lastUpdate = now ;
                        if (leafX <= (int) (- Utilities.W/2 + (Utilities.W/(42) * 4)-5)) {
                            directionLeaf = 0;
                        }
                    }
                
                }
                  
            }
        };
        leaf.start();
        
        //Set static fish animation
        final Animation fishStaticAnimation = new SpriteAnimation(
                fishStaticImage,
                Duration.millis(1500),
                8, 8,
                0, 0,
                26, 26);
        fishStaticAnimation.setCycleCount(Animation.INDEFINITE);
        fishStaticAnimation.play(); 
        fishStaticImage.setTranslateX(Utilities.W/4 + ((Utilities.W/42)*6));
        fishStaticImage.setTranslateY(Utilities.H/9);
        fishStaticImage.setRotate(270);
        FadeTransition fishStaticFadeIn = new FadeTransition(Duration.millis(3000), fishStaticImage);
        fishStaticFadeIn.setFromValue(0.0);
        fishStaticFadeIn.setToValue(1.0);
        fishStaticFadeIn.setCycleCount(Animation.INDEFINITE);
        fishStaticFadeIn.setAutoReverse(true);
        fishStaticFadeIn.play();
        //Set static fish dimension
        fishStaticImage.setFitWidth(Utilities.W/42);
        fishStaticImage.setFitHeight(Utilities.H/42);
        
        //Set fish animation
        final Animation fishAnimation = new SpriteAnimation(
                fishImage,
                Duration.millis(1500),
                8, 8,
                0, 0,
                26, 28);
        fishAnimation.setCycleCount(Animation.INDEFINITE);
        fishAnimation.play();         
        AnimationTimer fish = new AnimationTimer() {
        @Override
            public void handle(long now) {
            
                    if (directionFish == 0) {
                        fishY += 0.7;
                        fishImage.setTranslateY(fishY);
                        fishImage.setTranslateX(fishX);
                        fishImage.setRotate(0);
                        if (fishY >= (int) Utilities.H/4) {
                            directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                        
                    } else if (directionFish == 1) {
                        fishY -= 0.7;
                        fishImage.setTranslateY(fishY);
                        fishImage.setTranslateX(fishX);
                        fishImage.setRotate(180);
                        if (fishY <= (int) -Utilities.H/6) {
                            directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    } else if (directionFish == 2) {
                        fishX += 0.7;
                        fishImage.setTranslateY(fishY);
                        fishImage.setTranslateX(fishX);
                        fishImage.setRotate(270);
                        if (fishX >= (int) Utilities.W/3) {
                            directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                        }
                    } else if (directionFish == 3) {
                        fishX -= 0.7;
                        fishImage.setTranslateY(fishY);
                        fishImage.setTranslateX(fishX);
                        fishImage.setRotate(90);
                        if (fishX <= (int) -Utilities.W/3) {
                            directionFish = ThreadLocalRandom.current().nextInt(0, 4);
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
        //Set fish dimension
        fishImage.setFitWidth(Utilities.W/42);
        fishImage.setFitHeight(Utilities.H/42);
        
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
        charImage.setTranslateX(Utilities.W/2 - Utilities.W/(42));
        charImage.setTranslateY(Utilities.H/10);
        //Set char dimension
        charImage.setFitWidth((double)Utilities.W/(42));
        charImage.setFitHeight((double)Utilities.H/(21));
        
        //Add elements in stackpane
        root.getChildren().add(backgroundStartMenu);
        root.getChildren().add(fishImage);
        root.getChildren().add(fishStaticImage);
        root.getChildren().add(charImage);
        root.getChildren().add(waterlilyImage);
        root.getChildren().add(buttonContainer); 

        // startBtn event
        startBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                menuMusic.stopMusic();
                SceneManager.sceneSetter(stage, new Game(stage).gameScene);
            }
        });
        
        settingsBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                menuMusic.stopMusic();
                SceneManager.sceneSetter(stage, new SettingsMenu(stage).settingsScene);
            }
        });
        
        // quitBtn event
        quitBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                Platform.exit();
            }
        });
    }
}
