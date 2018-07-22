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

public class GameComplete {

    private static final GameComplete SINGLETON = new GameComplete();
    private final Scene levelCompleteScene;
    private final FadeTransition buttonContainerFadeIn;

    public GameComplete() {
        final StackPane root = new StackPane();
        levelCompleteScene = new Scene(root);
        final ImageView backgroundImg = new ImageView(new Image("/images/gameComplete.png"));
        final Button restartBtn = new Button("Restart");
        final Button menuBtn = new Button("Back to menu");
        final HBox buttonContainer = new HBox();
        buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);
        final FireworksAnimation firework1 = new FireworksAnimation(5, 5, -Utilities.W / 4, -Utilities.H / 3, 1200);
        final FireworksAnimation firework2 = new FireworksAnimation(7, 7, -Utilities.W / 4, Utilities.H / 5, 1500);
        final FireworksAnimation firework3 = new FireworksAnimation(10, 10, Utilities.W / 4, -Utilities.H / 6, 1700);

        // Set CSS
        levelCompleteScene.getStylesheets().add(getClass().getResource("styleGameComplete.css").toExternalForm());
        restartBtn.setId("restartBtn");
        menuBtn.setId("menuBtn");

        // Set background dimensions
        backgroundImg.fitWidthProperty().bind(root.widthProperty());
        backgroundImg.fitHeightProperty().bind(root.heightProperty());

        // Set button dimensions
        restartBtn.setPrefWidth(Utilities.W / 3);
        restartBtn.setPrefHeight(Utilities.H / 28);
        restartBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 28)));
        menuBtn.setPrefWidth(Utilities.W / 3);
        menuBtn.setPrefHeight(Utilities.H / 28);
        menuBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 28)));

        // Insert button
        buttonContainer.getChildren().addAll(menuBtn, restartBtn);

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
        root.getChildren().add(buttonContainer);
        firework1.addFireworksImageToPane(root);
        firework2.addFireworksImageToPane(root);
        firework3.addFireworksImageToPane(root);
        Score.get().addLeaderboardToPane(root);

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
                SoundManager.get().startEffect("/songs/buttonSound.mp3");
            }
        });

        // restartBtn event
        restartBtn.setOnAction(new EventHandler<ActionEvent>() {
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

        restartBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("/songs/buttonSound.mp3");
            }
        });
    }

    public void fadeStart() {
        buttonContainerFadeIn.play();
    }

    public void soundStart() {
        SoundManager.get().startMusic("/songs/levelComplete.mp3", false);
    }

    public Scene getScene() {
        return levelCompleteScene;
    }

    public static GameComplete get() {
        return SINGLETON;
    }
}
