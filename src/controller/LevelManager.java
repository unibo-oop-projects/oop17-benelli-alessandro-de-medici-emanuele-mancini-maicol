package controller;

import view.levels.LevelOne;

public class LevelManager {
    private static int levelNumber = 1;

    public static LevelOne levelOne = new LevelOne();

    public static LevelOne chooseLevel() {
        if (getLevelNumber() == 1) {
            return levelOne;
        }
        return levelOne;
    }

    public static int getLevelNumber() {
        return levelNumber;
    }

    public static void setLevelNumber(int levelNumber) {
        LevelManager.levelNumber = levelNumber;
    }
    
    public static void resetLevels() {
        levelOne = new LevelOne();
    }
}