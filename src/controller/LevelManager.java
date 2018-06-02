package controller;

import view.LevelOne;

public class LevelManager {
    private static int levelNumber = 1;
    private static SoundManager levelStepSound = new SoundManager();
    private static SoundManager levelMusic = new SoundManager();
    private static String stepSoundPath;
    private static String musicPath;
    
    private static int mapBoundMinX;
    private static int mapBoundMaxX;
    private static int mapBoundMinY;
    private static int mapBoundMaxY;
    private static int charStartCol;
    private static int charStartRow;
    private static int charFinishRow;

    public static void buildLevel() {
        if (getLevelNumber() == 1) {
            LevelOne.buildLevel();
            mapBoundMaxX = LevelOne.mapBoundMaxX;
            mapBoundMinX = LevelOne.mapBoundMinX;
            mapBoundMaxY = LevelOne.mapBoundMaxY;
            mapBoundMinY = LevelOne.mapBoundMinY;
            charStartCol = LevelOne.charStartCol;
            charStartRow = LevelOne.charStartRow;
            charFinishRow = LevelOne.charFinishRow;
            musicPath = LevelOne.musicPath;
            LevelManager.setStepSoundPath(LevelOne.stepSoundPath);
        }
    }
    
    public static void setMusic() {
        // Background music
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                levelMusic.startMusic(musicPath);
            }
        });
        thread.start();
    }

    public static int getLevelNumber() {
        return levelNumber;
    }

    public static void setLevelNumber(int levelNumber) {
        LevelManager.levelNumber = levelNumber;
    }

    public static int getMapBoundMaxX() {
        return LevelManager.mapBoundMaxX;
    }

    public static int getMapBoundMinX() {
        return LevelManager.mapBoundMinX;
    }

    public static int getMapBoundMaxY() {
        return LevelManager.mapBoundMaxY;
    }

    public static int getMapBoundMinY() {
        return LevelManager.mapBoundMinY;
    }

    public static int getCharStartCol() {
        return LevelManager.charStartCol;
    }

    public static int getCharStartRow() {
        return LevelManager.charStartRow;
    }

    public static int getCharFinishRow() {
        return LevelManager.charFinishRow;
    }

    public static SoundManager getLevelStepSound() {
        return LevelManager.levelStepSound;
    }

    public static String getStepSoundPath() {
        return stepSoundPath;
    }

    public static void setStepSoundPath(String stepSoundPath) {
        LevelManager.stepSoundPath = stepSoundPath;
    }
}