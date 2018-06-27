package controller;

import controller.player.PlayerPath;
import model.obstacle.Obstacle;
import view.Score;
import view.generic.GameOver;
import view.generic.LevelComplete;

public class GameStatus {

    private static final GameStatus SINGLETON = new GameStatus();

    public void gameOver() {
        System.out.println("Game Over!");
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        LevelManager.get().setLevelNumber(1);
        Score.get().stopTimer();
        Score.get().resetTimer(); // Prima di resettare, passare il valore a GameStatus
        SoundManager.get().stopMusic();
        GameOver.get().soundStart();
        SceneManager.get().sceneSetter(new GameOver().gameOverScene);
    }

    public void levelSuccess() {
        System.out.println("Level completed!");
        PlayerPath.get().clearPath();
        Obstacle.get().clearObstaclePositions();
        LevelManager.get().chooseLevel().resetGrid();
        Score.get().stopTimer();
        LevelManager.get().setLevelNumber(LevelManager.get().getLevelNumber() + 1);
        SoundManager.get().stopMusic();
        LevelComplete.get().soundStart();
        SceneManager.get().sceneSetter(new LevelComplete().levelCompleteScene);
    }

    public void gameComplete() {
        System.out.println("Game completed!");
        LevelManager.get().setLevelNumber(1);
    }

    public static GameStatus get() {
        return SINGLETON;
    }
}
