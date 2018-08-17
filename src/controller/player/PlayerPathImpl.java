package controller.player;

import java.awt.Point;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import controller.GameStatusImpl;
import controller.LevelManagerImpl;
import javafx.scene.image.ImageView;
import model.obstacle.ObstacleImpl;
import model.player.PlayerImpl;
import utilities.Aggregate;
import utilities.ConcreteAggregate;
import utilities.MyIterator;

/**
 * Class that manages player's path and collisions with obstacles.
 *
 */
public final class PlayerPathImpl implements PlayerPath {

    private static final PlayerPathImpl SINGLETON = new PlayerPathImpl();
    private final Aggregate aggregate = new ConcreteAggregate();
    private final List<Point> playerPositions;

    /**
     * Constructor.
     */
    public PlayerPathImpl() {
        this.playerPositions = new ArrayList<Point>();
    }

    @Override
    public void savePath() {
        this.playerPositions.add(PlayerImpl.get().getPlayerPosition());
    }

    @Override
    public void checkPath() {
        final MyIterator iterator = this.aggregate.createIterator((AbstractList<?>) this.playerPositions);

        if (iterator.isEqual(PlayerImpl.get().getPlayerPosition())) {
            GameStatusImpl.get().gameOver();
        }

        if (PlayerImpl.get().getPlayerPosition().equals(LevelManagerImpl.get().chooseLevel().getEndPosition())) {
            this.checkVictory();
        }
    }

    // Checks if the player has touched all playable tiles of the current level.
    private void checkVictory() {
        if (this.playerPositions.containsAll(LevelManagerImpl.get().chooseLevel().getPlayableMap())) {
            GameStatusImpl.get().success();
        } else {
            GameStatusImpl.get().gameOver();
        }
    }

    @Override
    public boolean checkObstacle(final int x, final int y) {
        final Point point = new Point(PlayerImpl.get().getPlayerPosition().x + x,
                PlayerImpl.get().getPlayerPosition().y + y);

        for (final Map.Entry<Point, ImageView> obstacle : ObstacleImpl.get().getObstaclePositions().entrySet()) {
            if ((obstacle.getKey()).equals(point)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean checkBound(final int x, final int y) {
        return (PlayerImpl.get().getPlayerPosition().x + x < LevelManagerImpl.get().chooseLevel().getMapBoundMinX()
                || PlayerImpl.get().getPlayerPosition().x + x > LevelManagerImpl.get().chooseLevel().getMapBoundMaxX()
                || PlayerImpl.get().getPlayerPosition().y + y < LevelManagerImpl.get().chooseLevel().getMapBoundMinY()
                || PlayerImpl.get().getPlayerPosition().y + y > LevelManagerImpl.get().chooseLevel().getMapBoundMaxY())
                && !(PlayerImpl.get().getPlayerPosition().x + x == LevelManagerImpl.get().chooseLevel()
                        .getCharStartCol()
                        && PlayerImpl.get().getPlayerPosition().y + y <= LevelManagerImpl.get().chooseLevel()
                                .getCharStartRow()
                        && PlayerImpl.get().getPlayerPosition().x + x == LevelManagerImpl.get().chooseLevel()
                                .getCharFinishCol()
                        && PlayerImpl.get().getPlayerPosition().y + y >= LevelManagerImpl.get().chooseLevel()
                                .getCharFinishRow()) ? true : false;
    }

    @Override
    public void clearPath() {
        this.playerPositions.clear();
    }

    @Override
    public List<Point> getPlayerPath() {
        return this.playerPositions;
    }

    /**
     * Returns an instance of PlayerPathImpl.
     * 
     * @return an instance of PlayerPathImpl
     */
    public static PlayerPathImpl get() {
        return SINGLETON;
    }
}
