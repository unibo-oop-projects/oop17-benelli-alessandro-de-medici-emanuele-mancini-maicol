package view.menu;

import controller.SceneManager;
import controller.SoundManager;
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
import utilities.Utilities;

public class SettingsMenu {

    private static final SettingsMenu SINGLETON = new SettingsMenu();
    private StackPane root;
    public Scene settingsScene;
    private Button returnBtn;
    private VBox buttonContainer;
    private ImageView backgroundSettingsMenu;
    private Slider volumeSlider;
    private FadeTransition buttonContainerFadeIn;

    public SettingsMenu() {
        root = new StackPane();
        settingsScene = new Scene(root);
        returnBtn = new Button("Back to Menu");
        buttonContainer = new VBox();
        backgroundSettingsMenu = new ImageView(new Image("file:res/images/backgroundSettingsMenu.png"));
        volumeSlider = new Slider();
        buttonContainerFadeIn = new FadeTransition(Duration.millis(1000), buttonContainer);

        // Set CSS
        settingsScene.getStylesheets().add(getClass().getResource("styleSettings.css").toExternalForm());
        returnBtn.setId("returnBtn");

        // Set background
        backgroundSettingsMenu.fitWidthProperty().bind(root.widthProperty());
        backgroundSettingsMenu.fitHeightProperty().bind(root.heightProperty());

        // Set button
        returnBtn.setPrefWidth(Utilities.W / 3);
        returnBtn.setPrefHeight(Utilities.H / 12);
        returnBtn.setStyle(String.format("-fx-font-size: %dpx;", (int) (Utilities.H / 24)));

        // ButtonContainer settings
        buttonContainer.getChildren().add(returnBtn);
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
        volumeSlider.setValue(SoundManager.get().getMusicVolume());
        volumeSlider.setMaxWidth(Utilities.W / 5);
        volumeSlider.setTranslateY(Utilities.H / 37);

        volumeSlider.valueProperty().addListener(new ChangeListener<Number>() {
            public void changed(ObservableValue<? extends Number> ov, Number old_val, Number new_val) {
                SoundManager.get().updateMusicVolume((double) new_val);
                SoundManager.get()
                        .updateEffectVolume(SoundManager.get().getMusicVolume() + Utilities.EFFECT_VOLUME_DELTA);
            }
        });

        root.getChildren().add(backgroundSettingsMenu);
        root.getChildren().add(buttonContainer);
        root.getChildren().add(volumeSlider);

        // returnBtn event
        returnBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                SceneManager.get().sceneSetter(StartMenu.get().menuScene);
            }
        });

        returnBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent e) {
                SoundManager.get().startEffect("res/songs/buttonSound.mp3");
            }
        });
    }

    public static SettingsMenu get() {
        return SINGLETON;
    }
}
