package view.generic;

import controller.LevelManager;
import controller.SceneManager;
import controller.SoundManager;
import controller.player.PlayerInput;
import controller.player.PlayerPath;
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
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.Score;
import view.menu.StartMenu;

public class GameOver {
    private static final GameOver SINGLETON = new GameOver();
    private final Scene gameOverScene;
    private final FadeTransition buttonContainerFadeIn;

    public GameOver() {
        final StackPane root = new StackPane();
        gameOverScene = new Scene(root);
        final ImageView backgroundImg = new ImageView(new Image("file:res/images/gameOver.png"));
        final Button restartBtn = new Button("Restart");
        final Button menuBtn = new Button("Back to menu");
        final HBox buttonContainer = new HBox();
        buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);

        // Set CSS
        gameOverScene.getStylesheets().add(getClass().getResource("styleGameOver.css").toExternalForm());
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

        // menuBtn event
        menuBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                PlayerPath.get().clearPath();
                Obstacle.get().clearObstaclePositions();
                Score.get().stopTimer();
                Score.get().resetTimer();
                LevelManager.get().resetLevelNumber();
                SoundManager.get().stopMusic();
                LevelManager.get().resetLevel();
                PlayerInput.get().setRepeat(0);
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

        // restartBtn event
        restartBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                SoundManager.get().stopMusic();
                LevelManager.get().resetLevel();
                PlayerInput.get().setRepeat(0);
                LevelManager.get().chooseLevel().playMusic();
                SceneManager.get().sceneSetter(LevelManager.get().chooseLevel().getGameScene());
            }
        });

        restartBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });
    }
    
    public void fadeStart() {
        buttonContainerFadeIn.play();
    }

    public void soundStart() {
        SoundManager.get().startMusic("res/songs/gameOverSound.mp3", false);
    }

    public Scene getScene() {
        return gameOverScene;
    }

    public static GameOver get() {
        return SINGLETON;
    }
}