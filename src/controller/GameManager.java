package controller;

import view.GameStatus;
import view.MainWindow;
import view.SceneManager;

public class GameManager {

    public static void gameOver() {
        System.out.println("Game Over!");
        PlayerPath.printPlayerPath();
        PlayerPath.clearPath();
        PlayerPath.printPlayerPath();
        LevelManager.setLevelNumber(1);
        SceneManager.sceneSetter(MainWindow.defaultStage, new GameStatus(MainWindow.defaultStage).gameStatusScene);
    }
    
    public static void levelSuccess() {
        System.out.println("Level completed!");
        LevelManager.setLevelNumber(LevelManager.getLevelNumber() + 1);
    }
}
