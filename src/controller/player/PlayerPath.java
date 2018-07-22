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

public class PlayerPath {

    private static final PlayerPath SINGLETON = new PlayerPath();
    private final List<Point> playerPositions = new ArrayList<Point>();

    public void savePath() {
        playerPositions.add(Player.get().getPlayerPosition());
    }

    public void checkPath() {
        System.out.println("clearpath");
        for (int i = 0; i < (playerPositions.size() - 1); i++) {
            if (playerPositions.get(i).equals(Player.get().getPlayerPosition())) {
                GameStatus.get().gameOver();
            }
        }

        if (Player.get().getPlayerPosition().equals(LevelManager.get().chooseLevel().getEndPosition())) {
            checkVictory();
        }
    }

    public void checkVictory() {
        if (playerPositions.containsAll(LevelManager.get().chooseLevel().getPlayableMap())) {
            System.out.println("checkvictory");
            GameStatus.get().success();
        } else {
            GameStatus.get().gameOver();
        }
    }

    public boolean checkObstacle(final int x, final int y) {
        final Point pnt = new Point(Player.get().getCharacterX() + x, Player.get().getCharacterY() + y);

        for (final Map.Entry<Point, ImageView> obstacle : Obstacle.get().getObstaclePositions().entrySet()) {
            if ((obstacle.getKey()).equals(pnt)) {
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
                && Player.get().getCharacterY() + y >= LevelManager.get().chooseLevel().getCharFinishRow())
                    ? true
                    : false;
    }

    public void clearPath() {
        playerPositions.clear();
    }

    public void getPlayerPath() {
        playerPositions.toString();
    }

    public static PlayerPath get() {
        return SINGLETON;
    }
}
