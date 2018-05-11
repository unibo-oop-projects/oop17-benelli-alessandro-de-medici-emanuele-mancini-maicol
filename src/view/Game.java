package view;

import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.Map;

public class Game {

    StackPane root = new StackPane();
    GridPane myGrid = new GridPane();
    public Scene gameScene = new Scene(root);
    Map map = new Map();
    
    public Game(Stage stage) {
        stage.setScene(gameScene);
        map.makeGrid(myGrid, 5, 5);
        map.setGridVisible(myGrid, true);
        root.getChildren().add(myGrid);
    }
}