package controller;

import controller.player.PlayerInput;
import controller.player.PlayerPath;
import view.Score;
import view.generic.GameOver;

public class GameStatus {
    
    private static SoundManager soundMan = new SoundManager();

    public static void gameOver() {
        System.out.println("Game Over!");
        PlayerPath.printPlayerPath();
        PlayerPath.clearPath();
        LevelManager.setLevelNumber(1);
        Score.stopTimer();
        Score.resetTimer(); // Prima di resettare, passare il valore a GameStatus
        soundMan.stopMusic();
        SceneManager.sceneSetter(new GameOver().gameOverScene);
    }

    public static void levelSuccess() {
        System.out.println("Level completed!");
        Score.stopTimer(); // Da far ripartire nei livelli successivi
        LevelManager.setLevelNumber(LevelManager.getLevelNumber() + 1);
    }
    
    public static void gameComplete() {
        System.out.println("Game completed!");
        LevelManager.setLevelNumber(1);
    }
}
