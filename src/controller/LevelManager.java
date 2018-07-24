package controller;

import model.level.LevelImpl;

/**
 * LevelManagerImpl interface.
 *
 */
public interface LevelManager {
    /**
     * Chooses which level should be displayed according to levelNumber field.
     * 
     * @return the level that should be displayed
     */
    LevelImpl chooseLevel();

    /**
     * Reset levels clearing the grid and adding again the default level's elements
     * to the cleared grid and root.
     */
    void resetLevel();

    /**
     * Returns the value of the current level number.
     * 
     * @return the current level number
     */
    int getLevelNumber();

    /**
     * Sets the value of the current level number.
     * 
     * @param levelNumber of the level that has to be set
     */
    void setLevelNumber(int levelNumber);

    /**
     * Increase the value of current level number in order to become the next level
     * number.
     */
    void nextLevel();

    /**
     * Resets the value of current level number to the first level number.
     */
    void resetLevelNumber();
}
