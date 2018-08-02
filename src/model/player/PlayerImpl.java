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
    private final Point position = new Point();

    @Override
    public void move(final Directions direction) {
        switch (direction) {
        case UP:
            this.updatePlayerPosition(0, -Utilities.PLAYER_MOVEMENT_DELTA);
            break;
        case DOWN:
            this.updatePlayerPosition(0, Utilities.PLAYER_MOVEMENT_DELTA);
            break;
        case LEFT:
            this.updatePlayerPosition(-Utilities.PLAYER_MOVEMENT_DELTA, 0);
            break;
        case RIGHT:
            this.updatePlayerPosition(Utilities.PLAYER_MOVEMENT_DELTA, 0);
            break;
        default:
            break;
        }
    }

    @Override
    public Point getPlayerPosition() {
        return this.position.getLocation();
    }

    @Override
    public void setPlayerPosition(final int x, final int y) {
        this.position.setLocation(x, y);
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
                            this.getPlayerPosition().x, this.getPlayerPosition().y);
            this.position.translate(x, y);
            LevelManagerImpl.get().chooseLevel().getGrid().add(PlayerGraphicImpl.get().getCharFrames(),
                    this.getPlayerPosition().x, this.getPlayerPosition().y);
            this.updateObstacleLayer();
            PlayerPathImpl.get().checkPath();
        }
    }

    // Fixes a layer issue with a step tile effect when the player is behind an
    // obstacle.
    private void updateObstacleLayer() {
        for (final Map.Entry<Point, ImageView> obstacle : ObstacleImpl.get().getObstaclePositions().entrySet()) {
            if ((((Integer) this.getPlayerPosition().x).equals((int) obstacle.getKey().getX())
                    && ((Integer) this.getPlayerPosition().y)
                            .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (((Integer) this.getPlayerPosition().x).equals((int) obstacle.getKey().getX())
                            && ((Integer) this.getPlayerPosition().y)
                                    .equals((int) obstacle.getKey().getY() - (Utilities.PLAYER_MOVEMENT_DELTA * 2)))
                    || (((Integer) this.getPlayerPosition().x)
                            .equals((int) obstacle.getKey().getX() - Utilities.PLAYER_MOVEMENT_DELTA)
                            && ((Integer) this.getPlayerPosition().y)
                                    .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (((Integer) this.getPlayerPosition().x)
                            .equals((int) obstacle.getKey().getX() + Utilities.PLAYER_MOVEMENT_DELTA)
                            && ((Integer) this.getPlayerPosition().y)
                                    .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))) {
                LevelManagerImpl.get().chooseLevel().getGrid().getChildren().remove(obstacle.getValue());
                LevelManagerImpl.get().chooseLevel().getGrid().add(obstacle.getValue(), (int) obstacle.getKey().getX(),
                        (int) obstacle.getKey().getY());
            }
        }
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
