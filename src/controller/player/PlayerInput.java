package controller.player;

import java.util.Optional;

import controller.LevelManager;
import controller.SceneManager;
import controller.SoundManager;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.obstacle.Obstacle;
import model.player.Player;
import view.Score;
import view.menu.StartMenu;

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
                final Alert alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Back to menu");
                alert.setHeaderText("Do you really want to go back to menu?");
                alert.setContentText("Press OK to confirm");

                final Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == ButtonType.OK) {
                    PlayerPath.get().clearPath();
                    Obstacle.get().clearObstaclePositions();
                    Score.get().stopTimer();
                    Score.get().resetTimer();
                    LevelManager.get().resetLevelNumber();
                    SoundManager.get().stopMusic();
                    SoundManager.get().stopEffect();
                    LevelManager.get().resetLevel();
                    PlayerInput.get().setRepeat(false);
                    StartMenu.get().soundRestart();
                    SceneManager.get().sceneSetter(StartMenu.get().getScene());
                }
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