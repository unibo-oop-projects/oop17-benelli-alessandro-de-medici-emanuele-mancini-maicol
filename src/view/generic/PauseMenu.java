package view.generic;

import controller.GameStatus;
import controller.LevelManager;
import controller.SceneManager;
import controller.Score;
import controller.SoundManager;
import controller.player.PlayerInput;
import controller.player.PlayerPath;
import javafx.animation.FadeTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.menu.StartMenu;

public class PauseMenu {

    private static final PauseMenu SINGLETON = new PauseMenu();
    private final Scene pauseScene;
    private final Slider volumeSlider;

    public PauseMenu() {
        final StackPane root = new StackPane();
        pauseScene = new Scene(root);
        final Button returnBtn = new Button("Back to Menu");
        final Button gameBtn = new Button("Back to Game");
        final VBox buttonContainer = new VBox();
        final ImageView backgroundPauseMenu = new ImageView(new Image("file:res/images/backgroundSettingsMenu.png"));
        volumeSlider = new Slider();
        final FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1000), buttonContainer);

        // Set CSS
        pauseScene.getStylesheets().add(getClass().getResource("stylePauseMenu.css").toExternalForm());
        returnBtn.setId("returnBtn");
        gameBtn.setId("gameBtn");

        // Set background
        backgroundPauseMenu.fitWidthProperty().bind(root.widthProperty());
        backgroundPauseMenu.fitHeightProperty().bind(root.heightProperty());

        // Set button
        returnBtn.setPrefWidth(Utilities.W / 3);
        returnBtn.setPrefHeight(Utilities.H / 12);
        returnBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 24)));
        gameBtn.setPrefWidth(Utilities.W / 3);
        gameBtn.setPrefHeight(Utilities.H / 12);
        gameBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 24)));

        // ButtonContainer settings
        buttonContainer.getChildren().add(returnBtn);
        buttonContainer.getChildren().add(gameBtn);
        buttonContainer.setAlignment(Pos.BOTTOM_CENTER);
        buttonContainer.setPadding(new Insets(0, 0, Utilities.H / 5, 0));
        buttonContainer.setSpacing(Utilities.H / 50);

        // ButtonContainer animation
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();

        // Music volume slider
        volumeSlider.setMin(0);
        volumeSlider.setMax(1);
        volumeSlider.setMaxWidth(Utilities.W / 5);
        volumeSlider.setTranslateY(Utilities.H / 37);

        volumeSlider.valueProperty().addListener(new ChangeListener<Number>() {
            public void changed(final ObservableValue<? extends Number> ov, final Number old_val,
                    final Number new_val) {
                SoundManager.get().updateMusicVolume(new_val.doubleValue());
            }
        });

        root.getChildren().add(backgroundPauseMenu);
        root.getChildren().add(buttonContainer);
        root.getChildren().add(volumeSlider);

        // returnBtn event
        returnBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                GameStatus.get().setGamePause(false);
                PlayerPath.get().clearPath();
                Obstacle.get().clearObstaclePositions();
                Score.get().resetTimer();
                LevelManager.get().resetLevelNumber();
                SoundManager.get().stopMusic();
                LevelManager.get().resetLevel();
                PlayerInput.get().setRepeat(false);
                StartMenu.get().soundRestart();
                SceneManager.get().sceneSetter(StartMenu.get().getScene());
            }
        });

        returnBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });

        gameBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                LevelManager.get().chooseLevel().playMusic();
                Score.get().startScore();
                GameStatus.get().setGamePause(false);
                SceneManager.get().sceneSetter(LevelManager.get().chooseLevel().getGameScene());
            }
        });

        gameBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });
    }

    public void updateVolumeSlider() {
        volumeSlider.setValue(SoundManager.get().getMusicVolume());
    }
    
    public Scene getScene() {
        return pauseScene;
    }

    public static PauseMenu get() {
        return SINGLETON;
    }
}
