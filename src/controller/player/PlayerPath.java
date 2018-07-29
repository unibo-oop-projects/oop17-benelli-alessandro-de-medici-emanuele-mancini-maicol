package controller.player;

import java.awt.Point;
import java.util.List;

/**
 * PlayerPathImpl interface.
 *
 */
public interface PlayerPath {

    /**
     * Saves player's path.
     */
    void savePath();

    /**
     * Checks if the player is on a tile that has already been touched. Besides, if
     * the player is on the final tile, it calls the checkVictory method.
     */
    void checkPath();

    /**
     * Checks if the player wants to move towards an obstacle.
     * 
     * @param x
     *            how much player moves on x axis
     * @param y
     *            how much player moves on y axis
     * @return true if there will be a collision, false otherwise
     */
    boolean checkObstacle(int x, int y);

    /**
     * Checks if the player wants to move towards a map bound.
     * 
     * @param x
     *            how much player moves on x axis
     * @param y
     *            how much player moves on y axis
     * @return true if there will be a collision, false otherwise
     */
    boolean checkBound(int x, int y);

    /**
     * Clears playerPositions List.
     */
    void clearPath();

    /**
     * Getter of player path.
     * 
     * @return playerPositions
     */
    List<Point> getPlayerPath();
}
