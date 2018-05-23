package controller;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.Player;

public class PlayerInput {
    
    public static String direction;
    private static int repeat = 0;
    
    public static void keyPressed(KeyEvent event) {
        KeyCode key = event.getCode();
        
        if (key == KeyCode.W) {
            if (getRepeat() == 0) {
                direction = "UP";
                setRepeat(1);
                Player.move();
            }
        } else if (key == KeyCode.S) {
            if (getRepeat() == 0) {
                direction = "DOWN";
                setRepeat(1);
                Player.move();
            }
        } else if (key == KeyCode.A) {
            if (getRepeat() == 0) {
                direction = "LEFT";
                setRepeat(1);
                Player.move();
            }
        } else if (key == KeyCode.D) {
            if (getRepeat() == 0) {
                direction = "RIGHT";
                setRepeat(1);
                Player.move();
            }
        }
    }
    
    public static void keyReleased(KeyEvent event) {
        KeyCode key = event.getCode();
        
        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D) {
            setRepeat(0);
        }
    }

    public static int getRepeat() {
        return repeat;
    }

    public static void setRepeat(int repeat) {
        PlayerInput.repeat = repeat;
    }
}