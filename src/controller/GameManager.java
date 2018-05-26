package controller;

import view.GameStatus;
import view.SceneManager;

public class GameManager {

    public static void gameOver() {
        System.out.println("Game Over!");
        PlayerPath.printPlayerPath();
        PlayerPath.clearPath();
        LevelManager.setLevelNumber(1);
        SceneManager.sceneSetter(new GameStatus().gameStatusScene);
    }
    
    public static void levelSuccess() {
        System.out.println("Level completed!");
        LevelManager.setLevelNumber(LevelManager.getLevelNumber() + 1);
    }
}
