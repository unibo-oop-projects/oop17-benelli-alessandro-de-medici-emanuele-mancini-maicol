package controller;

import view.GameStatus;
import view.SceneManager;
import view.Score;

public class GameManager {

    public static void gameOver() {
        System.out.println("Game Over!");
        PlayerPath.printPlayerPath();
        PlayerPath.clearPath();
        LevelManager.setLevelNumber(1);
        Score.stopTimer();
        Score.resetTimer(); // Prima di resettare, passare il valore a GameStatus
        SceneManager.sceneSetter(new GameStatus().gameStatusScene);
    }

    public static void levelSuccess() {
        System.out.println("Level completed!");
        Score.stopTimer(); // Da far ripartire nei prossimi livelli
        LevelManager.setLevelNumber(LevelManager.getLevelNumber() + 1);
    }
    
    public static void gameComplete() {
        System.out.println("Game completed!");
        LevelManager.setLevelNumber(1);
    }
}
