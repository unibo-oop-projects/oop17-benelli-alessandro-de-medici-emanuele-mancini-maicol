package model;

import java.awt.Point;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import view.Game;
import controller.PlayerInput;
import controller.PlayerPath;
import utilities.Utilities;

public class Player {
    
    public static Integer characterX = GridPane.getColumnIndex(Game.characterDown);
    public static Integer characterY = GridPane.getRowIndex(Game.characterDown);
    
    public static void move() {
        switch (PlayerInput.direction) {
        case "UP":
            updatePlayerPosition(Game.characterUp, 0, - Utilities.PLAYER_MOVEMENT_DELTA);
            break;
        case "DOWN":
            updatePlayerPosition(Game.characterDown, 0, Utilities.PLAYER_MOVEMENT_DELTA);
            break;
        case "LEFT":
            updatePlayerPosition(Game.characterLeft, - Utilities.PLAYER_MOVEMENT_DELTA, 0);
            break;
        case "RIGHT":
            updatePlayerPosition(Game.characterRight, Utilities.PLAYER_MOVEMENT_DELTA, 0);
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
    
    public static void updatePlayerPosition(ImageView character, int x, int y) {        
        if (PlayerPath.checkBound(x, y)) {
            // To-do: Out of Bound exception...
            System.out.println("Out of bound");
        } else {
            PlayerPath.savePath();
            Game.myGrid.getChildren().removeAll(Game.characterUp, Game.characterDown, Game.characterLeft, Game.characterRight);
            Game.myGrid.add(new ImageView(new Image("file:res/images/touchTile.png", Utilities.W/22, Utilities.H/22, false, false )), characterX, characterY);
            Game.myGrid.add(character, (characterX += x), (characterY += y));
            fixLayer();
            PlayerPath.checkPath();
        }
    }
    
    public static void fixLayer() {
        //  Improve to be compatible with all obstacles in the map | All obstacles have the same name?
        if (characterX.equals(GridPane.getColumnIndex(Game.obstacle1))
                && characterY.equals(GridPane.getRowIndex(Game.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA)) {
                     Game.myGrid.getChildren().remove(Game.obstacle1);
                     Game.myGrid.add(Game.obstacle1, GridPane.getColumnIndex(Game.obstacle1), GridPane.getRowIndex(Game.obstacle1));
        }
    }
}
