package controller.player;

import controller.GameStatusImpl;
import controller.LevelManagerImpl;
import controller.SoundManagerImpl;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.player.Player;
import model.player.PlayerImpl;

/**
 * Class that manages player input while playing.
 *
 */
public class PlayerInputImpl implements PlayerInput {

    private static final PlayerInputImpl SINGLETON = new PlayerInputImpl();
    private static final Player PLAYER = PlayerImpl.get();
    private boolean repeat;

    public void keyPressed(final KeyEvent event) {
        if (!this.isRepeat()) {
            switch (event.getCode()) {
            case W:
            case UP:
                this.stepSound();
                PLAYER.move(1);
                this.setRepeat(true);
                break;
            case S:
            case DOWN:
                this.stepSound();
                PLAYER.move(2);
                this.setRepeat(true);
                break;
            case A:
            case LEFT:
                this.stepSound();
                PLAYER.move(3);
                this.setRepeat(true);
                break;
            case D:
            case RIGHT:
                this.stepSound();
                PLAYER.move(4);
                this.setRepeat(true);
                break;
            case ESCAPE:
                GameStatusImpl.get().gamePause();
                break;
            default:
                break;
            }
        }
    }

    public void keyReleased(final KeyEvent event) {
        final KeyCode key = event.getCode();

        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D || key == KeyCode.UP
                || key == KeyCode.DOWN || key == KeyCode.LEFT || key == KeyCode.RIGHT) {
            this.setRepeat(false);
        }
    }

    /**
     * Method that returns the value of repeat field.
     * 
     * @return repeat value
     */
    private boolean isRepeat() {
        return this.repeat;
    }

    public void setRepeat(final boolean repeat) {
        this.repeat = repeat;
    }

    /**
     * Method that starts the current level's step sound.
     */
    private void stepSound() {
        SoundManagerImpl.get().startEffect(LevelManagerImpl.get().chooseLevel().getStepSoundPath());
    }

    /**
     * Method that returns an instance of PlayerInputImpl.
     * 
     * @return an instance of PlayerInputImpl
     */
    public static PlayerInputImpl get() {
        return SINGLETON;
    }
}
