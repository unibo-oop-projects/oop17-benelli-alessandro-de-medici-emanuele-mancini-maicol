package model;

import java.awt.Point;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import view.Game;
import view.PlayerGraphic;
import controller.PlayerInput;
import controller.PlayerPath;
import utilities.Utilities;

public class Player {
    
    public static Integer characterX = GridPane.getColumnIndex(PlayerGraphic.charFrames);
    public static Integer characterY = GridPane.getRowIndex(PlayerGraphic.charFrames);
    
    public static void move() {
        switch (PlayerInput.direction) {
        case "UP":
            Game.levelOneSteps.stopEffect();
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(0, - Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.charUp(600);
            Game.levelOneSteps.startEffect("res/songs/step.wav");
            break;
        case "DOWN":
            Game.levelOneSteps.stopEffect();
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(0, Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.charDown(600);
            Game.levelOneSteps.startEffect("res/songs/step.wav");
            break;
        case "LEFT":
            Game.levelOneSteps.stopEffect();
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(- Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphic.charLeft(400);
            Game.levelOneSteps.startEffect("res/songs/step.wav");
            break;
        case "RIGHT":
            Game.levelOneSteps.stopEffect();
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphic.charRight(400);
            Game.levelOneSteps.startEffect("res/songs/step.wav");
            break;
        case "STOP":
            // To be implemented
        default:
            break;
        }
    }
    
    public static Point getPlayerPosition() {
        return new Point(characterX, characterY);
    }
    
    public static void updatePlayerPosition(int x, int y) {        
        if (PlayerPath.checkBound(x, y)) {
            // To-do: Out of Bound exception...
            System.out.println("Out of bound");
        } else {
            PlayerPath.savePath();
            Game.myGrid.getChildren().remove(PlayerGraphic.charFrames);
            Game.myGrid.add(new ImageView(new Image("file:res/images/touchTile.png", Utilities.W/22, Utilities.H/22, false, false )), characterX, characterY);
            Game.myGrid.add(PlayerGraphic.charFrames, (characterX += x), (characterY += y));
            fixLayer();
            PlayerPath.checkPath();
        }
    }
    
    public static void fixLayer() {
        // To-do: Improve to be compatible with all obstacles in the map | All obstacles have the same name?
        if ((characterX.equals(GridPane.getColumnIndex(Game.obstacle1))
                && characterY.equals(GridPane.getRowIndex(Game.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA))
           || (characterX.equals(GridPane.getColumnIndex(Game.obstacle1))
                   && characterY.equals(GridPane.getRowIndex(Game.obstacle1) - (Utilities.PLAYER_MOVEMENT_DELTA * 2)))
           || (characterX.equals(GridPane.getColumnIndex(Game.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA)
                && characterY.equals(GridPane.getRowIndex(Game.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA)) 
           || (characterX.equals(GridPane.getColumnIndex(Game.obstacle1) + Utilities.PLAYER_MOVEMENT_DELTA)
                && characterY.equals(GridPane.getRowIndex(Game.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA))) {
                     Game.myGrid.getChildren().remove(Game.obstacle1);
                     Game.myGrid.add(Game.obstacle1, GridPane.getColumnIndex(Game.obstacle1), GridPane.getRowIndex(Game.obstacle1));
        }
    }
}
