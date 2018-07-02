package controller;

import controller.player.PlayerPath;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.Score;
import view.generic.GameOver;
import view.generic.LevelComplete;

public class GameStatus {

    private static final GameStatus SINGLETON = new GameStatus();

    public void gameOver() {
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        Score.get().stopTimer();
        Score.get().resetTimer(); // Prima di resettare, passare il valore a GameOver
        SoundManager.get().stopMusic();
        LevelManager.get().setLevelNumber(1);
        GameOver.get().soundStart();
        SceneManager.get().sceneSetter(GameOver.get().getScene());
    }

    public void success() {
        if (LevelManager.get().getLevelNumber() == Utilities.TOTAL_LEVELS) {
            gameComplete();
        } else {
            levelComplete();
        }
    }

    private void levelComplete() {
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        LevelManager.get().chooseLevel().resetGrid();
        Score.get().stopTimer();
        SoundManager.get().stopMusic();
        LevelManager.get().setLevelNumber(LevelManager.get().getLevelNumber() + 1);
        LevelComplete.get().soundStart();
        SceneManager.get().sceneSetter(LevelComplete.get().getScene());
    }
    
    private void gameComplete() {
        System.out.println("Game completed!");
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        Score.get().stopTimer();
        SoundManager.get().stopMusic();
        LevelManager.get().chooseLevel().resetGrid();
        LevelManager.get().setLevelNumber(1);
    }

    public static GameStatus get() {
        return SINGLETON;
    }
}
