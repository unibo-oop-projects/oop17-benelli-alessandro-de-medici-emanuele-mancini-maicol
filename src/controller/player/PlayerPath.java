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

    private static List<Point> playerPositions = new ArrayList<Point>();
    private static List<Point> playerObstaclePosition = new ArrayList<Point>();

    public static void savePath() {
        playerPositions.add(Player.getPlayerPosition());
    }

    public static void checkPath() {
        for (int i = 0; i < (playerPositions.size() - 1); i++) {
            if (playerPositions.get(i).equals(Player.getPlayerPosition())) {
                GameStatus.gameOver();
            }
        }

        if (Player.getPlayerPosition().equals(Level.endPosition)) {
            setPlayerObstaclePosition();
            checkVictory();
        }
    }
    
    public static void setPlayerObstaclePosition() {
        playerObstaclePosition.addAll(playerPositions);
        playerObstaclePosition.addAll(Obstacle.getObstaclePositions().keySet());
    }
    
    public static void checkVictory() {
        if (playerObstaclePosition.containsAll(Level.playableMap)) {
            System.out.println("Level completed!");
        } else {
            GameStatus.gameOver();
        }
    }
    
    public static boolean checkObstacle(final int x, final int y) {
        Point pnt = new Point(Player.getCharacterX() + x, Player.getCharacterY() + y);
        
        for (Map.Entry<Point, ImageView> obstacle : Obstacle.getObstaclePositions().entrySet()) {
            if ((obstacle.getKey()).equals(pnt)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkBound(final int x, final int y) {
        if ((Player.getCharacterX() + x < LevelManager.chooseLevel().getMapBoundMinX()
                || Player.getCharacterX() + x > LevelManager.chooseLevel().getMapBoundMaxX()
                || Player.getCharacterY() + y < LevelManager.chooseLevel().getMapBoundMinY()
                || Player.getCharacterY() + y > LevelManager.chooseLevel().getMapBoundMaxY())
                && !(Player.getCharacterX() + x == LevelManager.chooseLevel().getCharStartCol()
                && Player.getCharacterY() + y <= LevelManager.chooseLevel().getCharStartRow()
                && Player.getCharacterY() + y >= LevelManager.chooseLevel().getCharFinishRow())) {
            return true;
        }
        return false;
    }

    public static void clearPath() {
        playerPositions.clear();
    }
    
    public static void clearPlayerObstaclePosition() {
        playerObstaclePosition.clear();
    }


    public static void printPlayerPath() {
        System.out.println(playerPositions.toString());
    }
}
