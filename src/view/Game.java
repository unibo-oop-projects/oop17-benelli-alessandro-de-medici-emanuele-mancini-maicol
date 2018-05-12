package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.LevelGrid;
import utilities.Utilities;

public class Game {

    StackPane root = new StackPane();
    GridPane myGrid = new GridPane();
    public Scene gameScene = new Scene(root);
    LevelGrid levelGrid = new LevelGrid();
    ImageView backgroundLevel1 = new ImageView(new Image("file:res/level1/Livello1.png"));
      
    public Game(Stage stage) {

        stage.setScene(gameScene);
        levelGrid.makeGrid(myGrid, 21, 21);
        levelGrid.setGridVisible(myGrid, true);

        root.getChildren().add(backgroundLevel1);
        backgroundLevel1.fitWidthProperty().bind(root.widthProperty()); 
        backgroundLevel1.fitHeightProperty().bind(root.heightProperty());
        backgroundLevel1.preserveRatioProperty();        
        root.getChildren().add(myGrid);

    }
}