package controller;

import model.level.Level;
import utilities.Utilities;
import view.levels.LevelFour;
import view.levels.LevelOne;
import view.levels.LevelThree;
import view.levels.LevelTwo;

public class LevelManager {

    private static final LevelManager SINGLETON = new LevelManager();
    private int levelNumber = Utilities.FIRST_LEVEL;

    public Level chooseLevel() {
        if (getLevelNumber() == 1) {
            return LevelOne.get();
        }
        if (getLevelNumber() == 2) {
            return LevelTwo.get();
        }
        if (getLevelNumber() == 3) {
            return LevelThree.get();
        }
        if (getLevelNumber() == 4) {
            return LevelFour.get();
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
        if (getLevelNumber() == 3) {
            LevelThree.get().resetGrid();
            LevelThree.get().resetLevelThree();
        }
        if (getLevelNumber() == 4) {
            LevelFour.get().resetGrid();
            LevelFour.get().resetLevelFour();
        }
        return LevelOne.get();
    }

    public int getLevelNumber() {
        return this.levelNumber;
    }

    public void nextLevel() {
        this.levelNumber++;
    }

    public void resetLevelNumber() {
        this.levelNumber = 1;
    }

    public static LevelManager get() {
        return SINGLETON;
    }
}
