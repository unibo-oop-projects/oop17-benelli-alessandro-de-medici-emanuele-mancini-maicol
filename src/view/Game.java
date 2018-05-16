package view;

import controller.SoundManager;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.LevelGrid;
import utilities.Utilities;
import view.animations.OneDirectionAnimation;

public class Game {

    private StackPane root = new StackPane();
    private GridPane myGrid = new GridPane();
    private LevelGrid levelGrid = new LevelGrid();
    public Scene gameScene = new Scene(root);    
    private ImageView backgroundLevel1 = new ImageView(new Image("file:res/levelOne/levelOne.png"));
    private SoundManager levelOneMusic = new SoundManager();
    OneDirectionAnimation movingShip = new OneDirectionAnimation("file:res/images/ship.png");
      
    public Game(Stage stage) {
        
        levelOneMusic.startMusic("res/songs/levelOneMusic.mp3");

        stage.setScene(gameScene);
        levelGrid.makeGrid(myGrid, 21, 21);
        levelGrid.setGridVisible(myGrid, true);

        backgroundLevel1.fitWidthProperty().bind(root.widthProperty()); 
        backgroundLevel1.fitHeightProperty().bind(root.heightProperty());
        backgroundLevel1.preserveRatioProperty();        
        
        movingShip.setOneDirectionImageDimension(3.5, 3.5);
        movingShip.setOneDirectionAnimation(0, -Utilities.H/4, 0, 20000000);;
                
        root.getChildren().add(backgroundLevel1);
        movingShip.addOneDirectionImageToPane(root);
        root.getChildren().add(myGrid);

    }
}