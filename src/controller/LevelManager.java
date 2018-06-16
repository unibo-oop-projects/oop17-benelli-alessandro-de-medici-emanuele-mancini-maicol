package controller;

import model.level.Level;
import view.levels.LevelOne;
import view.levels.LevelTwo;

public class LevelManager {

    private static final LevelManager levelManager = new LevelManager();
    private static int levelNumber = 1;

    private LevelOne levelOne;
    private LevelTwo levelTwo;

    public Level chooseLevel() {
        if (getLevelNumber() == 1) {
            return levelOne;
        }
        if (getLevelNumber() == 2) {
            return levelTwo;
        }
        return levelOne;
    }

    public Level restartLevel() {
        if (getLevelNumber() == 1) {
            return levelOne = new LevelOne();
        }
        if (getLevelNumber() == 2) {
            return levelTwo = new LevelTwo();
        }
        return levelOne;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public void setLevelNumber(int lvlNmb) {
        levelNumber = lvlNmb;
    }

    public static LevelManager get() {
        return levelManager;
    }
}