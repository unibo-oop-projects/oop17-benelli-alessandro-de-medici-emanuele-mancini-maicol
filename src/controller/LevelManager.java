package controller;

import model.level.Level;
import view.levels.LevelOne;
import view.levels.LevelTwo;

public class LevelManager {

    private static final LevelManager SINGLETON = new LevelManager();
    private int levelNumber = 1;

    public Level chooseLevel() {
        if (getLevelNumber() == 1) {
            return LevelOne.get();
        }
        if (getLevelNumber() == 2) {
            return LevelTwo.get();
        }
        return LevelOne.get();
    }

    public Level resetLevel() {
        if (getLevelNumber() == 1) {
            LevelOne.get().resetGrid();
            LevelOne.get().resetLevelOne();
        }
        if (getLevelNumber() == 2) {
            LevelTwo.get().resetGrid();
            LevelTwo.get().resetLevelTwo();
        }
        return LevelOne.get();
    }

    public int getLevelNumber() {
        return this.levelNumber;
    }

    public void setLevelNumber(final int lvlNmb) {
        this.levelNumber = lvlNmb;
    }

    public static LevelManager get() {
        return SINGLETON;
    }
}