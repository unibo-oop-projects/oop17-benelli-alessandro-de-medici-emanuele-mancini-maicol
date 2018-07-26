package controller;

import controller.player.PlayerPathImpl;
import model.obstacle.ObstacleImpl;
import utilities.Utilities;
import view.generic.GameComplete;
import view.generic.GameOver;
import view.generic.LevelComplete;
import view.generic.PauseMenu;

/**
 * Class that manages the game status.
 *
 */
public final class GameStatusImpl implements GameStatus {

    private static final GameStatusImpl SINGLETON = new GameStatusImpl();
    private boolean gamePauseStatus;

    @Override
    public void gameOver() {
        PlayerPathImpl.get().clearPath();
        ObstacleImpl.get().clearObstaclePositions();
        ScoreImpl.get().stopTimer();
        ScoreImpl.get().resetTimer();
        LevelManagerImpl.get().resetLevelNumber();
        SoundManagerImpl.get().stopMusic();
        SoundManagerImpl.get().stopEffect();
        GameOver.get().soundStart();
        GameOver.get().fadeStart();
        SceneManager.get().sceneSetter(GameOver.get().getScene());
    }

    // Clears current level settings, sets level number to the next one and shows
    // GameComplete scene when player completes a level.
    private void levelComplete() {
        PlayerPathImpl.get().clearPath();
        ObstacleImpl.get().clearObstaclePositions();
        LevelComplete.get().setBackgroundImgPath(LevelManagerImpl.get().chooseLevel().getBackgroundPath());
        LevelManagerImpl.get().chooseLevel().resetGrid();
        ScoreImpl.get().stopTimer();
        LevelManagerImpl.get().nextLevel();
        SoundManagerImpl.get().stopMusic();
        SoundManagerImpl.get().stopEffect();
        LevelComplete.get().soundStart();
        LevelComplete.get().fadeStart();
        LevelComplete.get().setBackground();
        SceneManager.get().sceneSetter(LevelComplete.get().getScene());
    }

    // Clears current level settings, sets level number to the first one and shows
    // GameComplete scene when player completes the game.
    private void gameComplete() {
        PlayerPathImpl.get().clearPath();
        ObstacleImpl.get().clearObstaclePositions();
        ScoreImpl.get().stopTimer();
        ScoreImpl.get().leaderboard();
        ScoreImpl.get().resetTimer();
        LevelManagerImpl.get().resetLevelNumber();
        SoundManagerImpl.get().stopMusic();
        SoundManagerImpl.get().stopEffect();
        GameComplete.get().soundStart();
        GameComplete.get().fadeStart();
        SceneManager.get().sceneSetter(GameComplete.get().getScene());
    }

    @Override
    public void gamePause() {
        ScoreImpl.get().stopTimer();
        this.setGamePause(true);
        SoundManagerImpl.get().stopEffect();
        PauseMenu.get().updateVolumeSlider();
        SceneManager.get().sceneSetter(PauseMenu.get().getScene());
    }

    @Override
    public void success() {
        if (LevelManagerImpl.get().getLevelNumber() == Utilities.TOTAL_LEVELS) {
            this.gameComplete();
        } else {
            this.levelComplete();
        }
    }

    @Override
    public boolean isGamePause() {
        return this.gamePauseStatus;
    }

    @Override
    public void setGamePause(final boolean gamePause) {
        this.gamePauseStatus = gamePause;
    }

    /**
     * Returns an instance of GameStatusImpl.
     * 
     * @return an instance of GameStatusImpl
     */
    public static GameStatusImpl get() {
        return SINGLETON;
    }
}
