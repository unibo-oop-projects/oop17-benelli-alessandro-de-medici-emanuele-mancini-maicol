package model.player;

import java.awt.Point;
import java.util.Map;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.obstacle.ObstacleImpl;
import view.PlayerGraphicImpl;
import controller.LevelManagerImpl;
import controller.player.PlayerPathImpl;
import utilities.Utilities;

/**
 * Class that manages player's movement.
 *
 */
public class PlayerImpl implements Player {

    private static final PlayerImpl SINGLETON = new PlayerImpl();
    private int characterX;
    private int characterY;

    public void move(final int direction) {
        switch (direction) {
        case 1:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(0, -Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphicImpl.get().charUp();
            break;
        case 2:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(0, Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphicImpl.get().charDown();
            break;
        case 3:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(-Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphicImpl.get().charLeft();
            break;
        case 4:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphicImpl.get().charRight();
            break;
        default:
            break;
        }
    }

    public Point getPlayerPosition() {
        return new Point(this.getCharacterX(), this.getCharacterY());
    }

    /**
     * Method called to move the player by the given x and y parameters.
     * 
     * @param x
     *            how much player has to move on x axis
     * @param y
     *            how much player has to move on y axis
     */
    private void updatePlayerPosition(final int x, final int y) {
        if (!PlayerPathImpl.get().checkBound(x, y) && !PlayerPathImpl.get().checkObstacle(x, y)) {
            PlayerPathImpl.get().savePath();
            LevelManagerImpl.get().chooseLevel().getGrid().getChildren()
                    .remove(PlayerGraphicImpl.get().getCharFrames());
            LevelManagerImpl
                    .get().chooseLevel().getGrid().add(
                            new ImageView(new Image(LevelManagerImpl.get().chooseLevel().getTilePath(),
                                    Utilities.W / 22, Utilities.H / 22, false, false)),
                            this.getCharacterX(), this.getCharacterY());
            this.setCharacterX(this.getCharacterX() + x);
            this.setCharacterY(this.getCharacterY() + y);
            LevelManagerImpl.get().chooseLevel().getGrid().add(PlayerGraphicImpl.get().getCharFrames(),
                    this.getCharacterX(), this.getCharacterY());
            this.updateObstacleLayer();
            PlayerPathImpl.get().checkPath();
        }
    }

    /**
     * Method called to fix a layer issue with a step tile effect when player is
     * behind an obstacle.
     */
    private void updateObstacleLayer() {
        for (final Map.Entry<Point, ImageView> obstacle : ObstacleImpl.get().getObstaclePositions().entrySet()) {
            if ((((Integer) this.getCharacterX()).equals((int) obstacle.getKey().getX())
                    && ((Integer) this.getCharacterY())
                            .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (((Integer) this.getCharacterX()).equals((int) obstacle.getKey().getX())
                            && ((Integer) this.getCharacterY())
                                    .equals((int) obstacle.getKey().getY() - (Utilities.PLAYER_MOVEMENT_DELTA * 2)))
                    || (((Integer) this.getCharacterX())
                            .equals((int) obstacle.getKey().getX() - Utilities.PLAYER_MOVEMENT_DELTA)
                            && ((Integer) this.getCharacterY())
                                    .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (((Integer) this.getCharacterX())
                            .equals((int) obstacle.getKey().getX() + Utilities.PLAYER_MOVEMENT_DELTA)
                            && ((Integer) this.getCharacterY())
                                    .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))) {
                LevelManagerImpl.get().chooseLevel().getGrid().getChildren().remove(obstacle.getValue());
                LevelManagerImpl.get().chooseLevel().getGrid().add(obstacle.getValue(), (int) obstacle.getKey().getX(),
                        (int) obstacle.getKey().getY());
            }
        }
    }

    public int getCharacterX() {
        return this.characterX;
    }

    public int getCharacterY() {
        return this.characterY;
    }

    public void setCharacterX(final int x) {
        this.characterX = x;
    }

    public void setCharacterY(final int y) {
        this.characterY = y;
    }

    /**
     * Method that returns an instance of PlayerImpl.
     * 
     * @return an instance of PlayerImpl
     */
    public static PlayerImpl get() {
        return SINGLETON;
    }
}
