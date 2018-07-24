package controller;

import controller.player.PlayerPathImpl;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.generic.GameComplete;
import view.generic.GameOver;
import view.generic.LevelComplete;
import view.generic.PauseMenu;

/**
 * Class that manages the game status.
 *
 */
public class GameStatusImpl implements GameStatus {

    private static final GameStatusImpl SINGLETON = new GameStatusImpl();
    private boolean gamePauseStatus;

    public void gameOver() {
        PlayerPathImpl.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        Score.get().stopTimer();
        Score.get().resetTimer();
        LevelManager.get().resetLevelNumber();
        SoundManagerImpl.get().stopMusic();
        SoundManagerImpl.get().stopEffect();
        GameOver.get().soundStart();
        GameOver.get().fadeStart();
        SceneManager.get().sceneSetter(GameOver.get().getScene());
    }

    /**
     * Method called when player completes a level. Clear current level settings,
     * set level number to next level and show GameComplete scene.
     */
    private void levelComplete() {
        PlayerPathImpl.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        LevelComplete.get().setBackgroundImgPath(LevelManager.get().chooseLevel().getBackgroundPath());
        LevelManager.get().chooseLevel().resetGrid();
        Score.get().stopTimer();
        LevelManager.get().nextLevel();
        SoundManagerImpl.get().stopMusic();
        SoundManagerImpl.get().stopEffect();
        LevelComplete.get().soundStart();
        LevelComplete.get().fadeStart();
        LevelComplete.get().setBackground();
        SceneManager.get().sceneSetter(LevelComplete.get().getScene());
    }

    /**
     * Method called when player completes the game. Clear current level settings,
     * set level number to first level and show GameComplete scene.
     */
    private void gameComplete() {
        PlayerPathImpl.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        Score.get().stopTimer();
        Score.get().leaderboard();
        Score.get().resetTimer();
        LevelManager.get().resetLevelNumber();
        SoundManagerImpl.get().stopMusic();
        SoundManagerImpl.get().stopEffect();
        GameComplete.get().soundStart();
        GameComplete.get().fadeStart();
        SceneManager.get().sceneSetter(GameComplete.get().getScene());
    }

    public void gamePause() {
        Score.get().stopTimer();
        this.setGamePause(true);
        SoundManagerImpl.get().stopEffect();
        PauseMenu.get().updateVolumeSlider();
        SceneManager.get().sceneSetter(PauseMenu.get().getScene());
    }

    public void success() {
        if (LevelManager.get().getLevelNumber() == Utilities.TOTAL_LEVELS) {
            this.gameComplete();
        } else {
            this.levelComplete();
        }
    }

    public boolean isGamePause() {
        return this.gamePauseStatus;
    }

    public void setGamePause(final boolean gamePause) {
        this.gamePauseStatus = gamePause;
    }

    /**
     * Method that returns an instance of GameStatusImpl.
     * 
     * @return an instance of GameStatusImpl
     */
    public static GameStatusImpl get() {
        return SINGLETON;
    }
}
