package controller;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import model.player.Player;
import model.level.Level;
import view.MainWindow;

public class PlayerPath {

    private final static List<Point> playerPositions = new ArrayList<Point>();

    public static void savePath() {
        playerPositions.add(Player.getPlayerPosition());
    }

    public static void checkPath() {
        for (int i = 0; i < (playerPositions.size() - 1); i++) {
            if (playerPositions.get(i).equals(Player.getPlayerPosition())) {
                GameStatus.gameOver();
            }
        }
    }

    public static boolean checkBound(int x, int y) {
        if ((Player.getCharacterX() + x < LevelManager.chooseLevel().getMapBoundMinX()
                || Player.getCharacterX() + x > LevelManager.chooseLevel().getMapBoundMaxX()
                || Player.getCharacterY() + y < LevelManager.chooseLevel().getMapBoundMinY()
                || Player.getCharacterY() + y > LevelManager.chooseLevel().getMapBoundMaxY())
                && !(Player.getCharacterX() + x == LevelManager.chooseLevel().getCharStartCol()
                && Player.getCharacterY() + y <= LevelManager.chooseLevel().getCharStartRow()
                && Player.getCharacterY() + y > LevelManager.chooseLevel().getCharFinishRow())) {
            return true;
        }
        return false;
    }

    public static void clearPath() {
        playerPositions.clear();
    }

    public static void printPlayerPath() {
        System.out.println(playerPositions.toString());
    }
}
