package controller;

import controller.player.PlayerPath;
import model.level.Level;
import model.obstacle.Obstacle;
import view.Score;
import view.generic.GameOver;
import view.generic.LevelComplete;

public class GameStatus {

    private static final GameStatus gameStatus = new GameStatus();
    
    public void gameOver() {
        System.out.println("Game Over!");
        PlayerPath.get().clearPath();
        Level.get().clearPlayableMap();
        Obstacle.get().clearObstaclePositions();
        LevelManager.get().setLevelNumber(1);
        Score.get().stopTimer();
        Score.get().resetTimer(); // Prima di resettare, passare il valore a GameStatus
        SoundManager.get().stopMusic();
        SceneManager.get().sceneSetter(new GameOver().gameOverScene);
    }

    public void levelSuccess() {
        System.out.println("Level completed!");
        PlayerPath.get().clearPath();
        Level.get().clearPlayableMap();
        Obstacle.get().clearObstaclePositions();
        Score.get().stopTimer(); // Da far ripartire nei livelli successivi
        LevelManager.get().setLevelNumber(LevelManager.get().getLevelNumber() + 1);
        SoundManager.get().stopMusic();
        SceneManager.get().sceneSetter(new LevelComplete().levelCompleteScene);
    }
    
    public void gameComplete() {
        System.out.println("Game completed!");
        LevelManager.get().setLevelNumber(1);
    }
    
    public static GameStatus get() {
        return gameStatus;
    }
}
