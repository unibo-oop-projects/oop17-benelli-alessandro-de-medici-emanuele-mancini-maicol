package controller;

/**
 * GameStatusImpl interface.
 *
 */
public interface GameStatus {

    /**
     * Method called when player loses the game. Reset game settings to restart the
     * game and show GameOver scene.
     */
    void gameOver();

    /**
     * Method called when player presses ESC button. Pause the game and show
     * PauseMenu scene.
     */
    void gamePause();

    /**
     * Method called when player completes successfully a level.
     */
    void success();

    /**
     * Method that returns gamePauseStatus value.
     * 
     * @return gamePauseStatus
     */
    boolean isGamePause();

    /**
     * Method that sets gamePauseStatus value.
     * 
     * @param gamePause
     *            specifies if the game is paused or not
     */
    void setGamePause(boolean gamePause);
}
