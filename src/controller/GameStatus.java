package controller;

public interface GameStatus {

    void gameOver();
    
    void gamePause();
    
    void success();
    
    boolean isGamePause();
    
    void setGamePause(final boolean gamePause);
}
