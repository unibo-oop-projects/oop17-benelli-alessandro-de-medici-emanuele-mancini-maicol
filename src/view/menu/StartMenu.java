package view.menu;

import controller.ControllerImpl;
import controller.SceneManager;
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
import javafx.util.Duration;
import javafx.animation.FadeTransition;
import utilities.Utilities;
import view.animations.CharAnimation;
import view.animations.FishAnimation;
import view.animations.OneDirectionAnimation;
import view.generic.Tutorial;

public class StartMenu {

    private static final StartMenu SINGLETON = new StartMenu();
    private final Scene menuScene;

    public StartMenu() {
        final StackPane root = new StackPane();
        menuScene = new Scene(root);
        final Button startBtn = new Button("Play!");
        final Button settingsBtn = new Button("Settings");
        final Button quitBtn = new Button("Quit");
        final VBox buttonContainer = new VBox();
        final FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);
        final ImageView backgroundStartMenu = new ImageView(new Image("file:res/images/backgroundStartMenu.png"));
        final FishAnimation movingFish = new FishAnimation(42, 42, Utilities.H / 4, -Utilities.H / 6, Utilities.W / 3,
                -Utilities.W / 3);
        final FishAnimation noMovingFish = new FishAnimation(42, 42, Utilities.W / 4 + ((Utilities.W / 42) * 6),
                Utilities.H / 9);
        final OneDirectionAnimation movingLeaf = new OneDirectionAnimation("file:res/images/leaf.png", 84, 84,
                -Utilities.W / 2 + (Utilities.W / (42) * 4), Utilities.H / 3, 215, 40000000);
        final CharAnimation noMovingChar = new CharAnimation(42, 21, Utilities.W / 2 - Utilities.W / (42),
                Utilities.H / 10);

        SoundManager.get().startMusic("res/songs/menuMusic.mp3", true);

        // Set CSS
        menuScene.getStylesheets().add(getClass().getResource("styleStartMenu.css").toExternalForm());
        startBtn.setId("startBtn");
        settingsBtn.setId("settingsBtn");
        quitBtn.setId("quitBtn");

        // Set background dimensions
        backgroundStartMenu.fitWidthProperty().bind(root.widthProperty());
        backgroundStartMenu.fitHeightProperty().bind(root.heightProperty());

        // Set button dimensions
        startBtn.setPrefWidth(Utilities.W / 2);
        startBtn.setPrefHeight(Utilities.H / 6);
        startBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 12)));
        settingsBtn.setPrefWidth(Utilities.W / 4);
        settingsBtn.setPrefHeight(Utilities.H / 12);
        settingsBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 24)));
        quitBtn.setPrefWidth(Utilities.W / 4);
        quitBtn.setPrefHeight(Utilities.H / 12);
        quitBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 24)));

        // Insert button
        buttonContainer.getChildren().addAll(startBtn, settingsBtn, quitBtn);

        // Set buttons container settings
        buttonContainer.setAlignment(Pos.BOTTOM_CENTER);
        buttonContainer.setPadding(new Insets(0, 0, Utilities.H / 5, 0));
        buttonContainer.setSpacing(Utilities.H / 50);

        // Set button container fade

        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();

        // Add elements in stackpane
        root.getChildren().add(backgroundStartMenu);
        noMovingFish.addFishImageToPane(root);
        movingFish.addFishImageToPane(root);
        noMovingChar.addCharImageToPane(root);
        movingLeaf.addOneDirectionImageToPane(root);
        root.getChildren().add(buttonContainer);

        // Button events
        // startBtn event
        startBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                SoundManager.get().stopMusic();
                SceneManager.get().sceneSetter(Tutorial.get().getScene());
            }
        });

        // settingsBtn event
        settingsBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                SceneManager.get().sceneSetter(SettingsMenu.get().getScene());
            }
        });

        // quitBtn event
        quitBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent e) {
                ControllerImpl.get().quit();
            }
        });

        startBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });

        settingsBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });

        quitBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });
    }

    public void soundRestart() {
        SoundManager.get().startMusic("res/songs/menuMusic.mp3", true);
    }

    public Scene getScene() {
        return menuScene;
    }

    public static StartMenu get() {
        return SINGLETON;
    }
}
