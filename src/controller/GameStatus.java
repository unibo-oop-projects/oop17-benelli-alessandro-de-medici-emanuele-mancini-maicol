package controller;

import controller.player.PlayerInput;
import controller.player.PlayerPath;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.Score;
import view.generic.GameComplete;
import view.generic.GameOver;
import view.generic.LevelComplete;
import view.menu.StartMenu;

public class GameStatus {

    private static final GameStatus SINGLETON = new GameStatus();

    public void gameOver() {
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        Score.get().stopTimer();
        Score.get().resetTimer();
        LevelManager.get().resetLevelNumber();
        SoundManager.get().stopMusic();
        SoundManager.get().stopEffect();
        GameOver.get().soundStart();
        GameOver.get().fadeStart();
        SceneManager.get().sceneSetter(GameOver.get().getScene());
    }

    private void levelComplete() {
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        LevelComplete.get().setBackgroundImgPath(LevelManager.get().chooseLevel().getBackgroundPath());
        LevelManager.get().chooseLevel().resetGrid();
        Score.get().stopTimer();
        LevelManager.get().nextLevel();
        SoundManager.get().stopMusic();
        SoundManager.get().stopEffect();
        LevelComplete.get().soundStart();
        LevelComplete.get().fadeStart();
        LevelComplete.get().setBackground();
        SceneManager.get().sceneSetter(LevelComplete.get().getScene());
    }

    private void gameComplete() {
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        Score.get().stopTimer();
        Score.get().resetTimer();
        LevelManager.get().resetLevelNumber();
        SoundManager.get().stopMusic();
        SoundManager.get().stopEffect();
        GameComplete.get().soundStart();
        GameComplete.get().fadeStart();
        SceneManager.get().sceneSetter(GameComplete.get().getScene());
    }

    public void gamePause() {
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

    public void success() {
        if (LevelManager.get().getLevelNumber() == Utilities.TOTAL_LEVELS) {
            gameComplete();
        } else {
            levelComplete();
        }
    }

    public static GameStatus get() {
        return SINGLETON;
    }
}
