package view;

import controller.LevelManager;
import controller.SoundManager;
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
import javafx.stage.Stage;
import javafx.util.Duration;
import utilities.Utilities;

public class GameStatus {
    private StackPane root = new StackPane();
    public Scene gameStatusScene = new Scene(root);
    private ImageView backgroundImg = new ImageView(new Image("file:res/images/gameStatus.png"));
    Button continueBtn = new Button("Continue");
    VBox buttonContainer = new VBox();
    private SoundManager buttonMusic = new SoundManager();
    
    public GameStatus(Stage stage) {

        // Set CSS
        gameStatusScene.getStylesheets().add(getClass().getResource("styleGameStatus.css").toExternalForm());
        continueBtn.setId("continueBtn");
        
        // Set background dimensions           
        backgroundImg.fitWidthProperty().bind(root.widthProperty());
        backgroundImg.fitHeightProperty().bind(root.heightProperty());
        
        // Set button dimensions
        continueBtn.setPrefWidth(Utilities.W/4);
        continueBtn.setPrefHeight(Utilities.H/28);
        continueBtn.setStyle(String.format("-fx-font-size: %dpx;", (int)(Utilities.H/28)));
        
        // Insert button
        buttonContainer.getChildren().add(continueBtn);
        
        // Set buttons container settings
        buttonContainer.setAlignment(Pos.BOTTOM_RIGHT);
        buttonContainer.setPadding(new Insets(0, Utilities.H/84, Utilities.H/84, 0));
        buttonContainer.setSpacing(Utilities.H/50);
        
        // Set button container fade
        FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1500), buttonContainer);
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();

        // Set Window
        stage.setScene(gameStatusScene);
        root.getChildren().add(backgroundImg);
        root.getChildren().add(buttonContainer);
        
        // continueBtn event
        continueBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                SceneManager.sceneSetter(stage, new LevelManager(stage).gameScene);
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
