package controller;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.Player;

public class PlayerInput {
    
    public static String direction;
    
    public static void keyPressed(KeyEvent event) {
        KeyCode key = event.getCode();
        
        if (key == KeyCode.W) {
            direction = "UP";
            Player.move();
        } else if (key == KeyCode.S) {
            direction = "DOWN";
            Player.move();
        } else if (key == KeyCode.A) {
            direction = "LEFT";
            Player.move();
        } else if (key == KeyCode.D) {
            direction = "RIGHT";
            Player.move();
        }
    }
    
    public static void keyReleased(KeyEvent event) {
        KeyCode key = event.getCode();
        
        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D) {
            direction = "STOP";
            Player.move();
        }
    }
}