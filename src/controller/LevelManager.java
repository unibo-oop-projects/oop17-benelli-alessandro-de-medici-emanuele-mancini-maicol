package controller;

import model.level.Level;
import view.levels.LevelOne;
import view.levels.LevelTwo;

public class LevelManager {
    private static int levelNumber = 1;

    public static LevelOne levelOne = new LevelOne();
    //public static LevelTwo levelTwo = new LevelTwo();

    public static Level chooseLevel() {
        if (getLevelNumber() == 1) {
            return levelOne;
        }
        if (getLevelNumber() == 2) {
            //return levelTwo;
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
        //levelTwo = new LevelTwo();
    }
}