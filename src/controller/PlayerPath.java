package controller;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import model.Player;

public class PlayerPath {
    
    private final static List<Point> playerPositions = new ArrayList<Point>();
    
    public static void savePath() {
        playerPositions.add(Player.getPlayerPosition());
    }
    
    public static void checkPath() {
        for (int i = 0; i < (playerPositions.size() - 1); i++) {
            if (playerPositions.get(i).equals(Player.getPlayerPosition())) {
                GameManager.gameOver();
            }
        }
    }
    
    public static boolean checkBound(int x, int y) {
        if ((Player.getCharacterX() + x < LevelManager.getMapBoundMinX() 
            || Player.getCharacterX() + x > LevelManager.getMapBoundMaxX() 
            || Player.getCharacterY() + y < LevelManager.getMapBoundMinY() 
            || Player.getCharacterY() + y > LevelManager.getMapBoundMaxY())
            && !(Player.getCharacterX() + x == LevelManager.getCharStartCol() 
            && Player.getCharacterY() + y <= LevelManager.getCharStartRow() 
            && Player.getCharacterY() + y > LevelManager.getCharFinishRow())) {         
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
