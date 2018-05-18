package view;

import controller.PlayerInput;
import controller.SoundManager;
import model.LevelGrid;
import utilities.Utilities;
import view.animations.FishAnimation;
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
    public static final GridPane myGrid = new GridPane();
    private LevelGrid levelGrid = new LevelGrid();
    public Scene gameScene = new Scene(root);    
    private ImageView backgroundLevel1 = new ImageView(new Image("file:res/levelOne/levelOne.png"));
    private SoundManager levelOneMusic = new SoundManager();
    private OneDirectionAnimation movingShip = new OneDirectionAnimation("file:res/images/ship.png");
    private FishAnimation movingFish = new FishAnimation();
    private OneDirectionAnimation movingWaterFlowers = new OneDirectionAnimation("file:res/images/waterFlowers.png");
    public static ImageView characterUp = new ImageView(new Image("file:res/charMovementFrame/charBack.png"));
    public static ImageView characterDown = new ImageView(new Image("file:res/charMovementFrame/charFront.png"));
    public static ImageView characterLeft = new ImageView(new Image("file:res/charMovementFrame/charLeft.png"));
    public static ImageView characterRight = new ImageView(new Image("file:res/charMovementFrame/charRight.png"));
    public static final ImageView obstacle1 = new ImageView(new Image("file:res/obstacles/obstacleBarrel.png"));
      
    public Game(Stage stage) {
        levelOneMusic.startMusic("res/songs/levelOneMusic.mp3");

        stage.setScene(gameScene);
        levelGrid.makeGrid(myGrid, 21, 21);
        levelGrid.setGridVisible(myGrid, false);

        backgroundLevel1.fitWidthProperty().bind(root.widthProperty());
        backgroundLevel1.fitHeightProperty().bind(root.heightProperty());
        backgroundLevel1.preserveRatioProperty();

        characterUp.setFitWidth((double)Utilities.W/22);
        characterUp.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(characterUp, VPos.BOTTOM);
        
        characterDown.setFitWidth((double)Utilities.W/22);
        characterDown.setFitHeight((double)Utilities.H/11);
        myGrid.add(characterDown, 10, 16);
        GridPane.setValignment(characterDown, VPos.BOTTOM);
        
        characterLeft.setFitWidth((double)Utilities.W/22);
        characterLeft.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(characterLeft, VPos.BOTTOM);
        
        characterRight.setFitWidth((double)Utilities.W/22);
        characterRight.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(characterRight, VPos.BOTTOM);
                       
        obstacle1.setFitWidth((double)Utilities.W/21);
        obstacle1.setFitHeight((double)Utilities.W/14.61);
        GridPane.setValignment(obstacle1, VPos.BOTTOM);
        
        myGrid.add(obstacle1, 10, 13);
        AnchorPane.setLeftAnchor(myGrid, 0.0);
        AnchorPane.setRightAnchor(myGrid, 0.0);
        AnchorPane.setTopAnchor(myGrid, 0.0);
        AnchorPane.setBottomAnchor(myGrid, 0.0);
        
        movingShip.setOneDirectionImageDimension(3.5, 3.5);
        movingShip.setOneDirectionAnimation(Utilities.W/2 - Utilities.W/7, +Utilities.H/12, 0, 20000000);
        
        movingWaterFlowers.setOneDirectionImageDimension(21, 21);
        movingWaterFlowers.setOneDirectionAnimation(Utilities.W/1.3, Utilities.H/2, 0, 80000000);
        
        movingFish.setFishImageDimension(36, 36);
        movingFish.setFishAnimationFourDirection(Utilities.H/1.5, Utilities.H/6, Utilities.W/4, Utilities.W/6);
                       
        root.getChildren().add(backgroundLevel1);
        movingShip.addOneDirectionImageToPane(root);
        movingFish.addFishImageToPane(root);
        movingWaterFlowers.addOneDirectionImageToPane(root);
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