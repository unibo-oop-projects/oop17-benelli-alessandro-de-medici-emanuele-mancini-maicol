package view;

import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

/**
 * PlayerGraphic interface.
 *
 */
public interface PlayerGraphic {

    /**
     * Method called to start UP player's animation.
     * 
     * @param duration
     *            of the animation
     */
    void charUp(double duration);

    /**
     * Method called to start DOWN player's animation.
     * 
     * @param duration
     *            of the animation
     */
    void charDown(double duration);

    /**
     * Method called to start LEFT player's animation.
     * 
     * @param duration
     *            of the animation
     */
    void charLeft(double duration);

    /**
     * Method called to start RIGHT player's animation.
     * 
     * @param duration
     *            of the animation
     */
    void charRight(double duration);

    /**
     * Method called to set start player's position in the grid.
     * 
     * @param column
     *            in which the player has to be placed in the grid
     * @param row
     *            in which the player has to be placed in the grid
     * @param grid
     *            of the current level
     */
    void playerSetup(int column, int row, GridPane grid);

    /**
     * Method called to stop the current player's animation.
     */
    void stopAnimation();

    /**
     * Method called to get the current player's image based on his last direction.
     * 
     * @return current player's image
     */
    ImageView getCharFrames();
}
