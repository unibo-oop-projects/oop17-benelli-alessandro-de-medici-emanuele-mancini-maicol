package model.player;

import java.awt.Point;

import utilities.Directions;

/**
 * PlayerImpl interface.
 *
 */
public interface Player {

    /**
     * Moves the player to the given direction.
     * 
     * @param direction
     *            which player has to move to
     */
    void move(Directions direction);

    /**
     * Getter of the current player's position.
     * 
     * @return a point which contains player's coordinates
     */
    Point getPlayerPosition();

    /**
     * Getter of the x coordinate of player's position.
     * 
     * @return characterX
     */
    int getCharacterX();

    /**
     * Getter of the y coordinate of player's position.
     * 
     * @return characterY
     */
    int getCharacterY();

    /**
     * Setter of characterX.
     * 
     * @param x
     *            coordinate of player's position
     */
    void setCharacterX(int x);

    /**
     * Setter of characterY.
     * 
     * @param y
     *            coordinate of player's position
     */
    void setCharacterY(int y);
}
