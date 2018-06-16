package controller.player;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import controller.GameStatus;
import controller.LevelManager;
import javafx.scene.image.ImageView;
import model.level.Level;
import model.obstacle.Obstacle;
import model.player.Player;

public class PlayerPath {

    private static final PlayerPath playerPath = new PlayerPath();
    private static List<Point> playerPositions = new ArrayList<Point>();

    public void savePath() {
        playerPositions.add(Player.get().getPlayerPosition());
    }

    public void checkPath() {
        for (int i = 0; i < (playerPositions.size() - 1); i++) {
            if (playerPositions.get(i).equals(Player.get().getPlayerPosition())) {
                GameStatus.get().gameOver();
            }
        }

        if (Player.get().getPlayerPosition().equals(Level.get().getEndPosition())) {
            checkVictory();
        }
    }
    
    public void checkVictory() {
        if (playerPositions.containsAll(Level.get().getPlayableMap())) {
            GameStatus.get().levelSuccess();
        } else {
            GameStatus.get().gameOver();
        }
    }
    
    public boolean checkObstacle(final int x, final int y) {
        Point pnt = new Point(Player.get().getCharacterX() + x, Player.get().getCharacterY() + y);
        
        for (Map.Entry<Point, ImageView> obstacle : Obstacle.get().getObstaclePositions().entrySet()) {
            if ((obstacle.getKey()).equals(pnt)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkBound(final int x, final int y) {
        if ((Player.get().getCharacterX() + x < LevelManager.get().chooseLevel().getMapBoundMinX()
                || Player.get().getCharacterX() + x > LevelManager.get().chooseLevel().getMapBoundMaxX()
                || Player.get().getCharacterY() + y < LevelManager.get().chooseLevel().getMapBoundMinY()
                || Player.get().getCharacterY() + y > LevelManager.get().chooseLevel().getMapBoundMaxY())
                && !(Player.get().getCharacterX() + x == LevelManager.get().chooseLevel().getCharStartCol()
                && Player.get().getCharacterY() + y <= LevelManager.get().chooseLevel().getCharStartRow()
                && Player.get().getCharacterY() + y >= LevelManager.get().chooseLevel().getCharFinishRow())) {
            return true;
        }
        return false;
    }

    public void clearPath() {
        playerPositions.clear();
    }

    public void printPlayerPath() {
        System.out.println(playerPositions.toString());
    }
    
    public static PlayerPath get() {
        return playerPath;
    }
}
