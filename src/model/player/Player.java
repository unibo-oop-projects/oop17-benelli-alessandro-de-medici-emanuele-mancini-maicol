package model.player;

import java.awt.Point;

/**
 * PlayerImpl interface.
 *
 */
public interface Player {

    /**
     * Method called to move the player in the given direction.
     * 
     * @param direction
     *            which player has to move in
     */
    void move(int direction);

    /**
     * Method called to get the current player position.
     * 
     * @return a point which contains player's coordinates
     */
    Point getPlayerPosition();

    /**
     * Method called to get the x coordinate of player's position.
     * 
     * @return the x coordinate of player's position
     */
    Integer getCharacterX();

    /**
     * Method called to get the y coordinate of player's position.
     * 
     * @return the y coordinate of player's position
     */
    Integer getCharacterY();

    /**
     * Method called to set the x coordinate of player's position.
     * 
     * @param x
     *            coordinate of player's position
     */
    void setCharacterX(Integer x);

    /**
     * Method called to set the y coordinate of player's position.
     * 
     * @param y
     *            coordinate of player's position
     */
    void setCharacterY(Integer y);
}
