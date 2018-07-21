package view.generic;

import controller.LevelManager;
import controller.SceneManager;
import controller.Score;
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
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import utilities.Utilities;
import view.animations.FireworksAnimation;
import view.menu.StartMenu;

public class LevelComplete {

    private static final LevelComplete SINGLETON = new LevelComplete();
    private final Scene levelCompleteScene;
    private final FadeTransition buttonContainerFadeIn;
    private String backgroundImgPath;
    private final ImageView backgroundImg;

    public LevelComplete() {
        final StackPane root = new StackPane();
        levelCompleteScene = new Scene(root);
        this.backgroundImg = new ImageView(new Image("file:res/levelOne/levelOne.png"));
        final ImageView logoLevelComplete = new ImageView(new Image("file:res/images/levelCompleteLogo.png"));
        final Button continueBtn = new Button("Continue");
        final Button menuBtn = new Button("Back to menu");
        final HBox buttonContainer = new HBox();
        buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);
        final FireworksAnimation firework1 = new FireworksAnimation(5, 5, -Utilities.W / 4, -Utilities.H / 3, 1200);
        final FireworksAnimation firework2 = new FireworksAnimation(7, 7, -Utilities.W / 4, Utilities.H / 5, 1500);
        final FireworksAnimation firework3 = new FireworksAnimation(10, 10, Utilities.W / 4, -Utilities.H / 6, 1700);

        // Set CSS
        levelCompleteScene.getStylesheets().add(getClass().getResource("styleLevelComplete.css").toExternalForm());
        continueBtn.setId("continueBtn");
        menuBtn.setId("menuBtn");

        // Set background dimensions
        backgroundImg.fitWidthProperty().bind(root.widthProperty());
        backgroundImg.fitHeightProperty().bind(root.heightProperty());
        
        // Set logo dimensions
        logoLevelComplete.fitWidthProperty().bind(root.widthProperty());
        logoLevelComplete.fitHeightProperty().bind(root.heightProperty());

        // Set button dimensions
        continueBtn.setPrefWidth(Utilities.W / 3);
        continueBtn.setPrefHeight(Utilities.H / 28);
        continueBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 28)));
        menuBtn.setPrefWidth(Utilities.W / 3);
        menuBtn.setPrefHeight(Utilities.H / 28);
        menuBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 28)));

        // Insert button
        buttonContainer.getChildren().addAll(menuBtn, continueBtn);

        // Set buttons container settings
        buttonContainer.setAlignment(Pos.BOTTOM_CENTER);
        buttonContainer.setPadding(new Insets(0, Utilities.H / 84, Utilities.H / 84, Utilities.H / 84));
        buttonContainer.setSpacing(Utilities.H / 3);

        // Set button container fade
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();

        // Set Window
        root.getChildren().add(backgroundImg);
        root.getChildren().add(logoLevelComplete);
        root.getChildren().add(buttonContainer);
        firework1.addFireworksImageToPane(root);
        firework2.addFireworksImageToPane(root);
        firework3.addFireworksImageToPane(root);

        // menuBtn event
        menuBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                Score.get().resetTimer();
                LevelManager.get().resetLevelNumber();
                SoundManager.get().stopMusic();
                LevelManager.get().resetLevel();
                PlayerInput.get().setRepeat(false);
                StartMenu.get().soundRestart();
                SceneManager.get().sceneSetter(StartMenu.get().getScene());
            }
        });

        menuBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });

        // continueBtn event
        continueBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                SoundManager.get().stopMusic();
                LevelManager.get().resetLevel();
                PlayerInput.get().setRepeat(false);
                LevelManager.get().chooseLevel().playMusic();
                Score.get().startScore();
                SceneManager.get().sceneSetter(LevelManager.get().chooseLevel().getGameScene());
            }
        });

        continueBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });
    }

    public void fadeStart() {
        buttonContainerFadeIn.play();
    }
    
    public void setBackground() {
        this.backgroundImg.setImage(new Image(getBackgroundImgPath()));
    }

    public void soundStart() {
        SoundManager.get().startMusic("res/songs/levelComplete.mp3", false);
    }

    public String getBackgroundImgPath() {
        return backgroundImgPath;
    }

    public void setBackgroundImgPath(final String backgroundImgPath) {
        this.backgroundImgPath = backgroundImgPath;
    }

    public Scene getScene() {
        return levelCompleteScene;
    }

    public static LevelComplete get() {
        return SINGLETON;
    }
}
