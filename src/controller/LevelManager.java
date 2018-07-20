package controller;

import model.level.Level;
import utilities.Utilities;
import view.levels.LevelFive;
import view.levels.LevelFour;
import view.levels.LevelOne;
import view.levels.LevelThree;
import view.levels.LevelTwo;

public class LevelManager {

    private static final LevelManager SINGLETON = new LevelManager();
    private int levelNumber = Utilities.FIRST_LEVEL;

    public Level chooseLevel() {
        if (getLevelNumber() == 1) {
            LevelOne.get().setStepSoundPath("res/songs/stepSound.wav");
            LevelOne.get().setMusicPath("res/songs/levelOneMusic.mp3");
            return LevelOne.get();
        }
        if (getLevelNumber() == 2) {
            LevelTwo.get().setStepSoundPath("res/songs/stepSound.wav");
            LevelTwo.get().setMusicPath("res/songs/levelTwoMusic.mp3");
            return LevelTwo.get();
        }
        if (getLevelNumber() == 3) {
            LevelThree.get().setStepSoundPath("res/songs/stepSnow.wav");
            LevelThree.get().setMusicPath("res/songs/levelThreeMusic.mp3");
            return LevelThree.get();
        }
        if (getLevelNumber() == 4) {
            LevelFour.get().setStepSoundPath("res/songs/stepSound.wav");
            LevelFour.get().setMusicPath("res/songs/levelFourMusic.mp3");
            return LevelFour.get();
        }
        if (getLevelNumber() == 5) {
            LevelFive.get().setStepSoundPath("res/songs/stepSound.wav");
            LevelFive.get().setMusicPath("res/songs/levelFiveMusic.mp3");
            return LevelFive.get();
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
        if (getLevelNumber() == 5) {
            LevelFive.get().resetGrid();
            LevelFive.get().resetLevelFive();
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
