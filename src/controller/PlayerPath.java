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
                gameOver();
            }
        }
    }
    
    public static boolean checkBound(int x, int y) {
        if ((Player.characterX + x < LevelManager.getMapBoundMinX() 
                || Player.characterX + x > LevelManager.getMapBoundMaxX() 
                || Player.characterY + y < LevelManager.getMapBoundMinY() 
                || Player.characterY + y > LevelManager.getMapBoundMaxY())
                && !(Player.characterX + x == LevelManager.getCharStartCol() 
                && Player.characterY + y <= LevelManager.getCharStartRow() 
                && Player.characterY + y > LevelManager.charFinishRow)) {            
                    return true;
        }
        return false;
    }
    
    public static void gameOver() {
        System.out.println("Game Over!");
    }
}
