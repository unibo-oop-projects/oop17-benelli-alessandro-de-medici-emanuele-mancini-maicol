package model;

import java.awt.Point;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import view.Game;
import controller.PlayerInput;
import utilities.Utilities;

public class Player {
    
    static int characterX = GridPane.getColumnIndex(Game.characterDown);
    static int characterY = GridPane.getRowIndex(Game.characterDown);
    
    public static void move() {
        switch (PlayerInput.direction) {
        case "UP":
            updatePlayerPosition(Game.characterUp, 0, - Utilities.PLAYER_MOVEMENT_DELTA);
            fixLayer(Game.characterUp);
            break;
        case "DOWN":
            updatePlayerPosition(Game.characterDown, 0, Utilities.PLAYER_MOVEMENT_DELTA);
            fixLayer(Game.characterDown);
            break;
        case "LEFT":
            updatePlayerPosition(Game.characterLeft, - Utilities.PLAYER_MOVEMENT_DELTA, 0);
            fixLayer(Game.characterLeft);
            break;
        case "RIGHT":
            updatePlayerPosition(Game.characterRight, Utilities.PLAYER_MOVEMENT_DELTA, 0);
            fixLayer(Game.characterRight);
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
        if (checkBound(x, y)) {
            // To-do: Out of Bound exception...
            System.out.println("Out of bound");
        } else {
            Game.myGrid.getChildren().removeAll(Game.characterUp, Game.characterDown, Game.characterLeft, Game.characterRight);
            Game.myGrid.add(character, (characterX += x), (characterY += y));
        }
    }
    
    public static boolean checkBound(int x, int y) {
        if (characterX + x < 0 || characterX + x > 20 || characterY + y < 1 || characterY + y > 20) {
            return true;
        }
        return false;
    }
    
    public static void fixLayer(ImageView character) {
        //  Improve to be compatible with all obstacles in the map | All obstacles have the same name?
        if (GridPane.getColumnIndex(character).equals(GridPane.getColumnIndex(Game.obstacle1)) 
                && GridPane.getRowIndex(character).equals(GridPane.getRowIndex(Game.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA)) {
                     Game.myGrid.getChildren().remove(Game.obstacle1);
                     Game.myGrid.add(Game.obstacle1, GridPane.getColumnIndex(Game.obstacle1), GridPane.getRowIndex(Game.obstacle1));
        }
    }
}
