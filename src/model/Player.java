package model;

import controller.PlayerInput;
import javafx.scene.layout.GridPane;
import utilities.Utilities;
import view.Game;

public class Player {
    
    public static void move() {
        switch (PlayerInput.direction) {
        case "UP":
            Game.myGrid.getChildren().remove(Game.character);
            Game.myGrid.add(Game.character, (GridPane.getColumnIndex(Game.character)), (GridPane.getRowIndex(Game.character) - Utilities.PLAYER_MOVEMENT_DELTA));
            System.out.println(getPlayerPosition());
            break;
        case "DOWN":
            Game.myGrid.getChildren().remove(Game.character);
            Game.myGrid.add(Game.character, (GridPane.getColumnIndex(Game.character)), (GridPane.getRowIndex(Game.character) + Utilities.PLAYER_MOVEMENT_DELTA));
            break;
        case "LEFT":
            Game.myGrid.getChildren().remove(Game.character);
            Game.myGrid.add(Game.character, (GridPane.getColumnIndex(Game.character) - Utilities.PLAYER_MOVEMENT_DELTA), (GridPane.getRowIndex(Game.character)));
            break;
        case "RIGHT":
            Game.myGrid.getChildren().remove(Game.character);
            Game.myGrid.add(Game.character, (GridPane.getColumnIndex(Game.character) + Utilities.PLAYER_MOVEMENT_DELTA), (GridPane.getRowIndex(Game.character)));
            break;
        case "STOP":
        default:
            break;
        }
    }
    
    public static String getPlayerPosition() {
        return "X: " + GridPane.getColumnIndex(Game.character) + "; Y: " + GridPane.getRowIndex(Game.character);
    }
    
    public void setPlayerPosition(int x, int y) {
        Game.myGrid.getChildren().remove(Game.character);
        Game.myGrid.add(Game.character, (GridPane.getColumnIndex(Game.character) + x), (GridPane.getRowIndex(Game.character) + y));
    }
}
