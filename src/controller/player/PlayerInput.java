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

    public synchronized void keyPressed(final KeyEvent event) {
        if (!this.isRepeat()) {
            switch (event.getCode()) {
            case W:
            case UP:
                this.stepSound();
                Player.get().move(1);
                this.setRepeat(true);
                break;
            case S:
            case DOWN:
                this.stepSound();
                Player.get().move(2);
                this.setRepeat(true);
                break;
            case A:
            case LEFT:
                this.stepSound();
                Player.get().move(3);
                this.setRepeat(true);
                break;
            case D:
            case RIGHT:
                this.stepSound();
                Player.get().move(4);
                this.setRepeat(true);
                break;
            case ESCAPE:
                GameStatus.get().gamePause();
                break;
            default:
                break;
            }
        }
    }

    public synchronized void keyReleased(final KeyEvent event) {
        final KeyCode key = event.getCode();

        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D || key == KeyCode.UP
                || key == KeyCode.DOWN || key == KeyCode.LEFT || key == KeyCode.RIGHT) {
            this.setRepeat(false);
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
