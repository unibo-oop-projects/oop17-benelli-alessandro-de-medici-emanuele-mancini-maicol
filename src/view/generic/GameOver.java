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

public class GameOver {
    private static final GameOver SINGLETON = new GameOver();
    private final Scene gameOverScene;

    public GameOver() {
        final StackPane root = new StackPane();
        gameOverScene = new Scene(root);
        final ImageView backgroundImg = new ImageView(new Image("file:res/images/gameOver.png"));
        final Button continueBtn = new Button("Restart");
        final VBox buttonContainer = new VBox();
        final FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);

        // Set CSS
        gameOverScene.getStylesheets().add(getClass().getResource("styleGameOver.css").toExternalForm());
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
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();

        // Set Window
        root.getChildren().add(backgroundImg);
        root.getChildren().add(buttonContainer);

        // continueBtn event
        continueBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                SoundManager.get().stopMusic();
                LevelManager.get().resetLevel();
                PlayerInput.get().setRepeat(0);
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

    public void soundStart() {
        SoundManager.get().startMusic("res/songs/gameOverSound.mp3", 0);
    }

    public Scene getScene() {
        return gameOverScene;
    }

    public static GameOver get() {
        return SINGLETON;
    }
}