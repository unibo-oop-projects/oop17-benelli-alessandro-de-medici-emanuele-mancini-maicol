package controller.player;

import controller.GameStatus;
import controller.LevelManager;
import controller.SoundManager;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.player.Player;

public class PlayerInput {

    private static final PlayerInput SINGLETON = new PlayerInput();
    private boolean repeat;

    public void keyPressed(final KeyEvent event) {
        if (!isRepeat()) {
            switch (event.getCode()) {
            case W:
                stepSound();
                Player.get().move(1);
                setRepeat(true);
                break;
            case S:
                stepSound();
                Player.get().move(2);
                setRepeat(true);
                break;
            case A:
                stepSound();
                Player.get().move(3);
                setRepeat(true);
                break;
            case D:
                stepSound();
                Player.get().move(4);
                setRepeat(true);
                break;
            case ESCAPE:
                GameStatus.get().gamePause();
                break;
            default:
                break;
            }
        }
    }

    public void keyReleased(final KeyEvent event) {
        final KeyCode key = event.getCode();

        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D) {
            setRepeat(false);
        }
    }

    private boolean isRepeat() {
        return this.repeat;
    }

    public void setRepeat(final boolean repeat) {
        this.repeat = repeat;
    }

    private void stepSound() {
        SoundManager.get().startEffect(LevelManager.get().chooseLevel().getStepSoundPath());
    }

    public static PlayerInput get() {
        return SINGLETON;
    }
}