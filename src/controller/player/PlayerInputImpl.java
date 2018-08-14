package controller.player;

import controller.ControllerImpl;
import controller.GameStatusImpl;
import controller.LevelManagerImpl;
import controller.SoundManagerImpl;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.player.Player;
import model.player.PlayerImpl;
import utilities.Directions;
import view.PlayerGraphic;
import view.PlayerGraphicImpl;

/**
 * Class that manages player input while playing.
 *
 */
public final class PlayerInputImpl implements PlayerInput {

    private static final PlayerInputImpl SINGLETON = new PlayerInputImpl();
    private static final Player PLAYER = PlayerImpl.get();
    private static final PlayerGraphic PLAYER_GRAPHIC = PlayerGraphicImpl.get();
    private final boolean isUnix = new ControllerImpl().isUnix();
    private boolean repeat;

    @Override
    public void keyPressed(final KeyEvent event) {
        if (!this.isRepeat()) {
            switch (event.getCode()) {
            case W:
            case UP:
                this.stepSound();
                PLAYER_GRAPHIC.stopAnimation();
                PLAYER.move(Directions.UP);
                PLAYER_GRAPHIC.charUp();
                this.setRepeat(true);
                break;
            case S:
            case DOWN:
                this.stepSound();
                PLAYER_GRAPHIC.stopAnimation();
                PLAYER.move(Directions.DOWN);
                PLAYER_GRAPHIC.charDown();
                this.setRepeat(true);
                break;
            case A:
            case LEFT:
                this.stepSound();
                PLAYER_GRAPHIC.stopAnimation();
                PLAYER.move(Directions.LEFT);
                PLAYER_GRAPHIC.charLeft();
                this.setRepeat(true);
                break;
            case D:
            case RIGHT:
                this.stepSound();
                PLAYER_GRAPHIC.stopAnimation();
                PLAYER.move(Directions.RIGHT);
                PLAYER_GRAPHIC.charRight();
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

    @Override
    public void keyReleased(final KeyEvent event) {
        final KeyCode key = event.getCode();

        if (key == KeyCode.W || key == KeyCode.S || key == KeyCode.A || key == KeyCode.D || key == KeyCode.UP
                || key == KeyCode.DOWN || key == KeyCode.LEFT || key == KeyCode.RIGHT) {
            this.setRepeat(false);
        }
    }

    // Returns true if a button is been pressed, false otherwise.
    private boolean isRepeat() {
        return this.repeat;
    }

    @Override
    public void setRepeat(final boolean repeat) {
        this.repeat = repeat;
    }

    // Starts the current level's step sound.
    private void stepSound() {
        if (!isUnix) {
            SoundManagerImpl.get().startEffect(LevelManagerImpl.get().chooseLevel().getStepSoundPath());
        }
    }

    /**
     * Returns an instance of PlayerInputImpl.
     * 
     * @return an instance of PlayerInputImpl
     */
    public static PlayerInputImpl get() {
        return SINGLETON;
    }
}
