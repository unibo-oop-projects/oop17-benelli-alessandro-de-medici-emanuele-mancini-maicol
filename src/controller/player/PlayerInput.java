package controller.player;

import javafx.scene.input.KeyEvent;

/**
 * PlayerInputImpl interface.
 *
 */
public interface PlayerInput {

    /**
     * Method called when player presses a button while playing.
     * 
     * @param event
     *            KeyEvent of pressed button
     */
    void keyPressed(KeyEvent event);

    /**
     * Method called when player releases a button while playing.
     * 
     * @param event
     *            KeyEvent of released button
     */
    void keyReleased(KeyEvent event);

    /**
     * Method called to set the value of repeat field.
     * 
     * @param repeat
     *            value to be set
     */
    void setRepeat(boolean repeat);
}
