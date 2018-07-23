package controller.player;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import controller.GameStatus;
import controller.LevelManager;
import javafx.scene.image.ImageView;
import model.obstacle.Obstacle;
import model.player.Player;

public class PlayerPathImpl implements PlayerPath {

    private static final PlayerPathImpl SINGLETON = new PlayerPathImpl();
    private final List<Point> playerPositions;

    public PlayerPathImpl() {
        this.playerPositions = new ArrayList<Point>();
    }

    public void savePath() {
        this.playerPositions.add(Player.get().getPlayerPosition());
    }

    public void checkPath() {
        for (int i = 0; i < (this.playerPositions.size() - 1); i++) {
            if (this.playerPositions.get(i).equals(Player.get().getPlayerPosition())) {
                GameStatus.get().gameOver();
            }
        }

        if (Player.get().getPlayerPosition().equals(LevelManager.get().chooseLevel().getEndPosition())) {
            checkVictory();
        }
    }

    private void checkVictory() {
        if (this.playerPositions.containsAll(LevelManager.get().chooseLevel().getPlayableMap())) {
            GameStatus.get().success();
        } else {
            GameStatus.get().gameOver();
        }
    }

    public boolean checkObstacle(final int x, final int y) {
        final Point point = new Point(Player.get().getCharacterX() + x, Player.get().getCharacterY() + y);

        for (final Map.Entry<Point, ImageView> obstacle : Obstacle.get().getObstaclePositions().entrySet()) {
            if ((obstacle.getKey()).equals(point)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkBound(final int x, final int y) {
        return (Player.get().getCharacterX() + x < LevelManager.get().chooseLevel().getMapBoundMinX()
                || Player.get().getCharacterX() + x > LevelManager.get().chooseLevel().getMapBoundMaxX()
                || Player.get().getCharacterY() + y < LevelManager.get().chooseLevel().getMapBoundMinY()
                || Player.get().getCharacterY() + y > LevelManager.get().chooseLevel().getMapBoundMaxY())
                && !(Player.get().getCharacterX() + x == LevelManager.get().chooseLevel().getCharStartCol()
                        && Player.get().getCharacterY() + y <= LevelManager.get().chooseLevel().getCharStartRow()
                        && Player.get().getCharacterX() + x == LevelManager.get().chooseLevel().getCharFinishCol()
                        && Player.get().getCharacterY() + y >= LevelManager.get().chooseLevel().getCharFinishRow())
                                ? true
                                : false;
    }

    public void clearPath() {
        this.playerPositions.clear();
    }

    public void getPlayerPath() {
        this.playerPositions.toString();
    }

    public static PlayerPathImpl get() {
        return SINGLETON;
    }
}
