package model.player;

import java.awt.Point;
import java.util.Map;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.level.Level;
import model.obstacle.Obstacle;
import view.PlayerGraphic;
import controller.player.PlayerPath;
import utilities.Utilities;

public class Player {

    private static final Player player = new Player();
    private static Integer characterX;
    private static Integer characterY;

    public void move(final int direction) {
        switch (direction) {
        case 1:
            PlayerGraphic.get().stopAnimation();
            updatePlayerPosition(0, -Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.get().charUp(Utilities.PLAYER_ANIMATION_DURATION_Y);
            break;
        case 2:
            PlayerGraphic.get().stopAnimation();
            updatePlayerPosition(0, Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.get().charDown(Utilities.PLAYER_ANIMATION_DURATION_Y);
            break;
        case 3:
            PlayerGraphic.get().stopAnimation();
            updatePlayerPosition(-Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphic.get().charLeft(Utilities.PLAYER_ANIMATION_DURATION_X);
            break;
        case 4:
            PlayerGraphic.get().stopAnimation();
            updatePlayerPosition(Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphic.get().charRight(Utilities.PLAYER_ANIMATION_DURATION_X);
            break;
        default:
            break;
        }
    }

    public Point getPlayerPosition() {
        return new Point(getCharacterX(), getCharacterY());
    }

    public void updatePlayerPosition(final int x, final int y) {
        if (!PlayerPath.get().checkBound(x, y) && !PlayerPath.get().checkObstacle(x, y)) {
            PlayerPath.get().savePath();
            Level.get().getGrid().getChildren().remove(PlayerGraphic.charFrames);
            Level.get().getGrid().add(new ImageView(
                    new Image("file:res/images/touchTile.png", Utilities.W / 22, Utilities.H / 22, false, false)),
                    getCharacterX(), getCharacterY());
            setCharacterX(getCharacterX() + x);
            setCharacterY(getCharacterY() + y);
            Level.get().getGrid().add(PlayerGraphic.charFrames, getCharacterX(), getCharacterY());
            fixLayer();
            PlayerPath.get().checkPath();
        }
    }

    public void fixLayer() {
        for (Map.Entry<Point, ImageView> obstacle : Obstacle.get().getObstaclePositions().entrySet()) {
            if ((getCharacterX().equals((int) obstacle.getKey().getX())
                    && getCharacterY().equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (getCharacterX().equals((int) obstacle.getKey().getX()) && getCharacterY()
                            .equals((int) obstacle.getKey().getY() - (Utilities.PLAYER_MOVEMENT_DELTA * 2)))
                    || (getCharacterX().equals((int) obstacle.getKey().getX() - Utilities.PLAYER_MOVEMENT_DELTA)
                            && getCharacterY().equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (getCharacterX().equals((int) obstacle.getKey().getX() + Utilities.PLAYER_MOVEMENT_DELTA)
                            && getCharacterY()
                                    .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))) {
                Level.get().getGrid().getChildren().remove(obstacle.getValue());
                Level.get().getGrid().add(obstacle.getValue(), (int) obstacle.getKey().getX(),
                        (int) obstacle.getKey().getY());
            }
        }
    }

    public Integer getCharacterX() {
        return characterX;
    }

    public Integer getCharacterY() {
        return characterY;
    }

    public void setCharacterX(final Integer x) {
        characterX = x;
    }

    public void setCharacterY(final Integer y) {
        characterY = y;
    }
    
    public static Player get() {
        return player;
    }
}