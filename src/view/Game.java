package view;

import controller.PlayerInput;
import controller.SoundManager;
import model.LevelGrid;
import utilities.Utilities;
import view.animations.OneDirectionAnimation;

import javafx.event.EventHandler;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Game {

    private AnchorPane root = new AnchorPane();
    public static GridPane myGrid = new GridPane();
    private LevelGrid levelGrid = new LevelGrid();
    public Scene gameScene = new Scene(root);    
    private ImageView backgroundLevel1 = new ImageView(new Image("file:res/levelOne/levelOne.png"));
    private SoundManager levelOneMusic = new SoundManager();
    OneDirectionAnimation movingShip = new OneDirectionAnimation("file:res/images/ship.png");
    public static ImageView character = new ImageView(new Image("file:res/images/charTest.png"));
      
    public Game(Stage stage) {
        
        levelOneMusic.startMusic("res/songs/levelOneMusic.mp3");

        stage.setScene(gameScene);
        levelGrid.makeGrid(myGrid, 21, 21);
        levelGrid.setGridVisible(myGrid, true);

        backgroundLevel1.fitWidthProperty().bind(root.widthProperty()); 
        backgroundLevel1.fitHeightProperty().bind(root.heightProperty());
        backgroundLevel1.preserveRatioProperty();        
        

        character.setFitWidth((double)Utilities.W/22);
        character.setFitHeight((double)Utilities.H/11);
        myGrid.add(character, 5, 5);
        GridPane.setValignment(character, VPos.BOTTOM);
                
        ImageView obstacle1 = new ImageView(new Image("file:res/images/TileTest.png"));            
        
        obstacle1.setFitWidth((double)Utilities.W/21);
        obstacle1.setFitHeight((double)Utilities.W/21);
        
        myGrid.add(obstacle1, 10, 10);  
        AnchorPane.setLeftAnchor(myGrid, 0.0);
        AnchorPane.setRightAnchor(myGrid, 0.0);
        AnchorPane.setTopAnchor(myGrid, 0.0);
        AnchorPane.setBottomAnchor(myGrid, 0.0);
        
        movingShip.setOneDirectionImageDimension(3.5, 3.5);
        movingShip.setOneDirectionAnimation(Utilities.W/2 - Utilities.W/7, +Utilities.H/12, 0, 20000000);
                       
        root.getChildren().add(backgroundLevel1);
        movingShip.addOneDirectionImageToPane(root);
        root.getChildren().add(myGrid);
        
        
        // Input
        gameScene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                PlayerInput.keyPressed(event);
            }
        });
        
        gameScene.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                PlayerInput.keyReleased(event);
            }
        });
    }
}