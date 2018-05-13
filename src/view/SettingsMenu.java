package view;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import utilities.Utilities;

public class SettingsMenu {
    
    public StackPane root = new StackPane();
    public Scene settingsScene = new Scene(root);
    Button returnBtn = new Button("Torna al Menu");
    VBox buttonContainer = new VBox();
    
    public SettingsMenu(Stage stage) {
        returnBtn.setId("settingsBtn");
        returnBtn.setPrefWidth(Utilities.W/3);
        returnBtn.setPrefHeight(Utilities.H/12);
        returnBtn.setStyle(String.format("-fx-font-size: %dpx;", (int)(Utilities.H/24)));
        
        // ButtonContainer settings
        buttonContainer.getChildren().add(returnBtn);
        buttonContainer.setAlignment(Pos.BOTTOM_CENTER);
        buttonContainer.setPadding(new Insets(0, 0, Utilities.H/5, 0));
        buttonContainer.setSpacing(Utilities.H/50);
        
        // ButtonContainer animation
        FadeTransition buttonContainerFadeIn = new FadeTransition(Duration.millis(1000), buttonContainer);
        buttonContainerFadeIn.setFromValue(0.0);
        buttonContainerFadeIn.setToValue(1.0);
        buttonContainerFadeIn.play();
        
        root.getChildren().add(buttonContainer); 
        
        // returnBtn event
        returnBtn.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                SceneManager.sceneSetter(stage, new StartMenu(stage).menuScene);
            }
        });
    }
}
