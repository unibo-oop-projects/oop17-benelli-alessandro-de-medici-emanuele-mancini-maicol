package controller.player;

public interface PlayerPath {

    void savePath();

    void checkPath();

    boolean checkObstacle(final int x, final int y);

    boolean checkBound(final int x, final int y);

    void clearPath();

    void getPlayerPath();
}
