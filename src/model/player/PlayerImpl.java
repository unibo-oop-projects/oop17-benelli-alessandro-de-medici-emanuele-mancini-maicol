package model.player;

import java.awt.Point;
import java.util.Map;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.obstacle.ObstacleImpl;
import view.PlayerGraphicImpl;
import controller.LevelManagerImpl;
import controller.player.PlayerPathImpl;
import utilities.Directions;
import utilities.Utilities;

/**
 * Class that manages player's movement.
 *
 */
// CHECKSTYLE: MagicNumber OFF
public final class PlayerImpl implements Player {

    private static final PlayerImpl SINGLETON = new PlayerImpl();
    private int characterX;
    private int characterY;

    @Override
    public void move(final Directions direction) {
        switch (direction) {
        case UP:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(0, -Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphicImpl.get().charUp();
            break;
        case DOWN:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(0, Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphicImpl.get().charDown();
            break;
        case LEFT:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(-Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphicImpl.get().charLeft();
            break;
        case RIGHT:
            PlayerGraphicImpl.get().stopAnimation();
            this.updatePlayerPosition(Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphicImpl.get().charRight();
            break;
        default:
            break;
        }
    }

    @Override
    public Point getPlayerPosition() {
        return new Point(this.getCharacterX(), this.getCharacterY());
    }

    // Moves the player by the given x and y parameters.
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

    // Fixes a layer issue with a step tile effect when the player is behind an
    // obstacle.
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

    @Override
    public int getCharacterX() {
        return this.characterX;
    }

    @Override
    public int getCharacterY() {
        return this.characterY;
    }

    @Override
    public void setCharacterX(final int x) {
        this.characterX = x;
    }

    @Override
    public void setCharacterY(final int y) {
        this.characterY = y;
    }

    /**
     * Returns an instance of PlayerImpl.
     * 
     * @return an instance of PlayerImpl
     */
    public static PlayerImpl get() {
        return SINGLETON;
    }
}
