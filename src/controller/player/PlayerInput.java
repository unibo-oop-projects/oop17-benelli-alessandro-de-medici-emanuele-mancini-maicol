package controller.player;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.player.Player;

public class PlayerInput {
    private static int repeat;

    public static void keyPressed(final KeyEvent event) {
        final KeyCode key = event.getCode();
        
        if (key == KeyCode.W && getRepeat() == 0) {
            Player.move(1);
            setRepeat(1);
        } else if (key == KeyCode.S && getRepeat() == 0) {
            Player.move(2);
            setRepeat(1);
        } else if (key == KeyCode.A && getRepeat() == 0) {
            Player.move(3);
            setRepeat(1);
        } else if (key == KeyCode.D && getRepeat() == 0) {
            Player.move(4);
            setRepeat(1);
        }
    }

    public static void keyReleased(final KeyEvent event) {
        final KeyCode key = event.getCode();

        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D) {
            setRepeat(0);
        }
    }

    public static int getRepeat() {
        return repeat;
    }

    public static void setRepeat(final int rpt) {
        repeat = rpt;
    }
}