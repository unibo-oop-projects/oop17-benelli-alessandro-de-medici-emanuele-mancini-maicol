package model;

import java.awt.Point;

import javafx.scene.image.Image;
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
            Game.myGrid.add(new ImageView(new Image("file:res/image/touchTile.png")), GridPane.getColumnIndex(Game.characterDown), GridPane.getRowIndex(Game.characterDown));
            checkObstacles(Game.characterUp);
            break;
        case "DOWN":
            updatePlayerPosition(Game.characterDown, 0, Utilities.PLAYER_MOVEMENT_DELTA);
            checkObstacles(Game.characterDown);
            break;
        case "LEFT":
            updatePlayerPosition(Game.characterLeft, - Utilities.PLAYER_MOVEMENT_DELTA, 0);
            checkObstacles(Game.characterLeft);
            break;
        case "RIGHT":
            updatePlayerPosition(Game.characterRight, Utilities.PLAYER_MOVEMENT_DELTA, 0);
            checkObstacles(Game.characterRight);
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
        Game.myGrid.getChildren().removeAll(Game.characterUp, Game.characterDown, Game.characterLeft, Game.characterRight);
        Game.myGrid.add(character, (characterX += x), (characterY += y));
    }
    
    public static void checkObstacles(ImageView character) {
        if (GridPane.getColumnIndex(character) == GridPane.getColumnIndex(Game.obstacle1)
                && GridPane.getRowIndex(character) == GridPane.getRowIndex(Game.obstacle1)-Utilities.PLAYER_MOVEMENT_DELTA) {
                     Game.myGrid.getChildren().remove(Game.obstacle1);
                     Game.myGrid.add(Game.obstacle1, GridPane.getColumnIndex(Game.obstacle1) , GridPane.getRowIndex(Game.obstacle1));
             }
    }
}
