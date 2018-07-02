package controller.player;

import controller.LevelManager;
import controller.SoundManager;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.player.Player;

public class PlayerInput {

    private static final PlayerInput SINGLETON = new PlayerInput();
    private int repeat;

    public void keyPressed(final KeyEvent event) {
        final KeyCode key = event.getCode();

        if (key == KeyCode.W && getRepeat() == 0) {
            stepSound();
            Player.get().move(1);
            setRepeat(1);
        } else if (key == KeyCode.S && getRepeat() == 0) {
            stepSound();
            Player.get().move(2);
            setRepeat(1);
        } else if (key == KeyCode.A && getRepeat() == 0) {
            stepSound();
            Player.get().move(3);
            setRepeat(1);
        } else if (key == KeyCode.D && getRepeat() == 0) {
            stepSound();
            Player.get().move(4);
            setRepeat(1);
        }
    }

    public void keyReleased(final KeyEvent event) {
        final KeyCode key = event.getCode();

        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D) {
            setRepeat(0);
        }
    }

    public int getRepeat() {
        return repeat;
    }

    public void setRepeat(final int rpt) {
        repeat = rpt;
    }

    public void stepSound() {
        //SoundManager.get().stopEffect(); // ToDo: modificare durata effetto passo
        SoundManager.get().startEffect(LevelManager.get().chooseLevel().getStepSoundPath());
    }

    public static PlayerInput get() {
        return SINGLETON;
    }
}