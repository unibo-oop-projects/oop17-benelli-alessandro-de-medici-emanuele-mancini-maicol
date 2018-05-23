package controller;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.LevelGrid;
import view.LevelOne;

public class LevelManager {
    private static int levelNumber = 1; // Incrementare a fine livello
    public static SoundManager levelStepSound = new SoundManager();
    public static final AnchorPane root = new AnchorPane();
    public static final GridPane myGrid = new GridPane();
    public Scene gameScene = new Scene(root);
    public static ImageView backgroundLevel = new ImageView();
    public static int mapBoundMinX;
    public static int mapBoundMaxX;
    public static int mapBoundMinY;
    public static int mapBoundMaxY;
    public static int charStartCol;
    public static int charStartRow;
    public static int charFinishRow;
    
    public LevelManager(Stage stage) {
        LevelGrid.makeGrid(myGrid, 21, 21);
        AnchorPane.setLeftAnchor(myGrid, 0.0);
        AnchorPane.setRightAnchor(myGrid, 0.0);
        AnchorPane.setTopAnchor(myGrid, 0.0);
        AnchorPane.setBottomAnchor(myGrid, 0.0);
        LevelGrid.setGridVisible(myGrid, true);
        
        stage.setScene(gameScene);       
        
        buildLevel();
        
        backgroundLevel.fitWidthProperty().bind(root.widthProperty());
        backgroundLevel.fitHeightProperty().bind(root.heightProperty());
        backgroundLevel.preserveRatioProperty();
       
        root.getChildren().add(LevelManager.myGrid);
        
        // Input
        gameScene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                LevelManager.getLevelStepSound().stopEffect();
                PlayerInput.keyPressed(event);
                LevelManager.getLevelStepSound().startEffect("res/songs/step.wav");     // Funzione per gettare stringa in base al livello
            }
        });
        
        gameScene.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                PlayerInput.keyReleased(event);
            }
        });
    }
    
    private int getLevel() {
        return levelNumber;
    }
    
    private void buildLevel() {
        if (getLevel() == 1) {
            LevelOne.buildLevel();
            LevelManager.mapBoundMaxX = LevelOne.mapBoundMaxX;
            LevelManager.mapBoundMinX = LevelOne.mapBoundMinX;
            LevelManager.mapBoundMaxY = LevelOne.mapBoundMaxY;
            LevelManager.mapBoundMinY = LevelOne.mapBoundMinY;
            LevelManager.charStartCol = LevelOne.charStartCol;
            LevelManager.charStartRow = LevelOne.charStartRow;
            LevelManager.charFinishRow = LevelOne.charFinishRow;
            LevelManager.levelStepSound = LevelOne.levelOneStepSound;
        }
    }
    
    public static int getMapBoundMaxX() {
        return LevelManager.mapBoundMaxX;
    }
    
    public static int getMapBoundMinX() {
        return LevelManager.mapBoundMinX;
    }
    
    public static int getMapBoundMaxY() {
        return LevelManager.mapBoundMaxY;
    }
    
    public static int getMapBoundMinY() {
        return LevelManager.mapBoundMinY;
    }
    
    public static int getCharStartCol() {
        return LevelManager.charStartCol;
    }
    
    public static int getCharStartRow() {
        return LevelManager.charStartRow;
    }
    
    public static int getCharFinishRow() {
        return LevelManager.charFinishRow;
    }
    
    public static SoundManager getLevelStepSound() {
        return LevelManager.levelStepSound;
    }
}