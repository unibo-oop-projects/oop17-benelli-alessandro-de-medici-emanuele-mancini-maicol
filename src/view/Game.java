package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.LevelGrid;

public class Game {

    StackPane root = new StackPane();
    GridPane myGrid = new GridPane();
    public Scene gameScene = new Scene(root);
    LevelGrid levelGrid = new LevelGrid();
      
    public Game(Stage stage) {
        
        myGrid.setStyle(
                "   -fx-background-image: url(\"file:res/images/backgroundStartMenu.png\");" + 
                "    -fx-background-size: "+ 400 +", "+ 400 +" ;" + 
                "    -fx-background-repeat: no-repeat;" +
                " -fx-background-position: center;");
        stage.setScene(gameScene);
        levelGrid.makeGrid(myGrid, 5, 5, 400, 400);
        levelGrid.setGridVisible(myGrid, true);
        root.getChildren().add(myGrid);
        myGrid.setAlignment(Pos.CENTER);    
    }
}