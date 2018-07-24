package controller.player;

/**
 * PlayerPathImpl interface.
 *
 */
public interface PlayerPath {

    /**
     * Method called to save player's path.
     */
    void savePath();

    /**
     * Method called to check if the player is on a tile that has already been
     * touched. Besides, if the player is on the final tile, it calls the
     * checkVictory method.
     */
    void checkPath();

    /**
     * Method called to check if player wants to move towards an obstacle.
     * 
     * @param x
     *            how much player moves on x axis
     * @param y
     *            how much player moves on y axis
     * @return true if there will be a collision, false otherwise
     */
    boolean checkObstacle(int x, int y);

    /**
     * Method called to check if player wants to move towards a map bound.
     * 
     * @param x
     *            how much player moves on x axis
     * @param y
     *            how much player moves on y axis
     * @return true if there will be a collision, false otherwise
     */
    boolean checkBound(int x, int y);

    /**
     * Method called to clear playerPositions List.
     */
    void clearPath();

    /**
     * Method called to get playerPositions List.
     */
    void getPlayerPath();
}
