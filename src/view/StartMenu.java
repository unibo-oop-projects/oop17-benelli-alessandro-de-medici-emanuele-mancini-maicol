package view;

import controller.SoundManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import utilities.Utilities;
import view.animations.CharAnimation;
import view.animations.FishAnimation;
import view.animations.OneDirectionAnimation;


public class StartMenu {
    //Magic Numbers
    private StackPane root = new StackPane();
    private SoundManager menuMusic = new SoundManager();
    private SoundManager buttonMusic = new SoundManager();
    public Scene menuScene = new Scene(root);

    public StartMenu(Stage stage) {
        //Declarations
        Button startBtn = new Button("Play!");
        Button settingsBtn = new Button("Settings");
        Button quitBtn = new Button("Quit");
        VBox buttonContainer = new VBox();
        ImageView backgroundStartMenu = new ImageView(new Image("file:res/images/backgroundStartMenu.png"));
        FishAnimation movingFish = new FishAnimation();
        FishAnimation noMovingFish = new FishAnimation();
        OneDirectionAnimation movingLeaf = new OneDirectionAnimation("file:res/images/leaf.png");
        CharAnimation noMovingChar = new CharAnimation();
        
        //Set song
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run(){
                menuMusic.startMusic("res/songs/menuMusic.mp3");
            }
        });
        thread.start();
                       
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
        
        movingLeaf.setOneDirectionImageDimension(84, 84);
        movingLeaf.setOneDirectionAnimation (- Utilities.W/2 + (Utilities.W/(42) * 4), Utilities.H/3, 215, 40000000);
        
        noMovingFish.setFishImageDimension(42, 42);
        noMovingFish.setFishAnimationNoMove(Utilities.W/4 + ((Utilities.W/42)*6), Utilities.H/9);

        movingFish.setFishImageDimension(42, 42);
        movingFish.setFishAnimationFourDirection(Utilities.H/4, -Utilities.H/6, Utilities.W/3, -Utilities.W/3);
        
        noMovingChar.setCharImageDimension(42, 21);
        noMovingChar.setCharAnimationNoMove(Utilities.W/2 - Utilities.W/(42), Utilities.H/10);
        
        //Add elements in stackpane
        root.getChildren().add(backgroundStartMenu);
        noMovingFish.addFishImageToPane(root);
        movingFish.addFishImageToPane(root);
        noMovingChar.addCharImageToPane(root);
        movingLeaf.addOneDirectionImageToPane(root);
        root.getChildren().add(buttonContainer);

        // Button events
        // startBtn event
        startBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                menuMusic.stopMusic();
                SceneManager.sceneSetter(stage, new Tutorial(stage).tutorialScene);
            }
        });
        
        // settingsBtn event
        settingsBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                SceneManager.sceneSetter(stage, new SettingsMenu(stage).settingsScene);
            }
        });
        
        // quitBtn event
        quitBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                Platform.exit();
            }
        });
        
        startBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
              public void handle(MouseEvent e) {
                    buttonMusic.startEffect("res/songs/buttonSound.mp3");            
              }
        });        
        settingsBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
              public void handle(MouseEvent e) {
                    buttonMusic.startEffect("res/songs/buttonSound.mp3");            
              }
        });        
        quitBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
              public void handle(MouseEvent e) {
                    buttonMusic.startEffect("res/songs/buttonSound.mp3");            
              }
        });
    }
}
