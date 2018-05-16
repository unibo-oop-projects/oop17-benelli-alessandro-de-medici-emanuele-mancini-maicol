package controller;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.Player;

public class PlayerInput {
    
    public static String direction;
    
    public static void keyPressed(KeyEvent event) {
        switch (event.getCode()) {
        case UP:
            direction = "UP";
            Player.move();
            break;
        case DOWN:
            direction = "DOWN";
            Player.move();
            break;
        case LEFT:
            direction = "LEFT";
            Player.move();
            break;
        case RIGHT:
            direction = "RIGHT";
            Player.move();
            break;
        default:
            break;
        }
    }
    
    public static void keyReleased(KeyEvent event) {
        KeyCode key = event.getCode();
        if (key == KeyCode.UP || key == KeyCode.DOWN || key == KeyCode.LEFT || key == KeyCode.RIGHT) {
            direction = "STOP";
            Player.move();
        }
    }
}