package view.generic;

import controller.LevelManager;
import controller.SceneManager;
import controller.SoundManager;
import controller.player.PlayerInput;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import utilities.Utilities;
import view.animations.FireworksAnimation;

public class LevelComplete {
    private StackPane root = new StackPane();
    public Scene levelCompleteScene = new Scene(root);
    private ImageView backgroundImg = new ImageView(new Image("file:res/images/levelComplete.png"));
    Button continueBtn = new Button("Restart");
    VBox buttonContainer = new VBox();
    private SoundManager gameStatusMusic = new SoundManager();
    private SoundManager buttonMusic = new SoundManager();
    
    private FireworksAnimation firework1 = new FireworksAnimation(5, 5, -Utilities.W/4, -Utilities.H/3, 1200);
    private FireworksAnimation firework2 = new FireworksAnimation(7, 7, -Utilities.W/4, Utilities.H/5, 1500);
    private FireworksAnimation firework3 = new FireworksAnimation(10, 10, Utilities.W/4, -Utilities.H/6, 1700);

    public LevelComplete() {
        // Background music
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                gameStatusMusic.startEffect("res/songs/levelComplete.mp3");
            }
        });
        thread.start();
        
        // Set CSS
        levelCompleteScene.getStylesheets().add(getClass().getResource("styleLevelComplete.css").toExternalForm());
        continueBtn.setId("continueBtn");

        // Set background dimensions
        backgroundImg.fitWidthProperty().bind(root.widthProperty());
        backgroundImg.fitHeightProperty().bind(root.heightProperty());

        // Set button dimensions
        continueBtn.setPrefWidth(Utilities.W / 4);
        continueBtn.setPrefHeight(Utilities.H / 28);
        continueBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 28)));

        // Insert button
        buttonContainer.getChildren().add(continueBtn);

        // Set buttons container settings
        buttonContainer.setAlignment(Pos.BOTTOM_RIGHT);
        buttonContainer.setPadding(new Insets(0, Utilities.H / 84, Utilities.H / 84, 0));
        buttonContainer.setSpacing(Utilities.H / 50);

        // Set button container fade
        FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();

        // Set Window
        root.getChildren().add(backgroundImg);
        root.getChildren().add(buttonContainer);
        firework1.addfireworksImageToPane(root);
        firework2.addfireworksImageToPane(root);
        firework3.addfireworksImageToPane(root);

        // continueBtn event
        continueBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                LevelManager.resetLevels();
                PlayerInput.setRepeat(0);
                SceneManager.sceneSetter(LevelManager.chooseLevel().getGameScene());
            }
        });

        continueBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent e) {
                buttonMusic.startEffect("res/songs/buttonSound.mp3");
            }
        });
    }
}
