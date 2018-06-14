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

    private static Integer characterX;
    private static Integer characterY;

    public static void move(final int direction) {
        switch (direction) {
        case 1:
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(0, -Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.charUp(Utilities.PLAYER_ANIMATION_DURATION_Y);
            break;
        case 2:
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(0, Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.charDown(Utilities.PLAYER_ANIMATION_DURATION_Y);
            break;
        case 3:
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(-Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphic.charLeft(Utilities.PLAYER_ANIMATION_DURATION_X);
            break;
        case 4:
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphic.charRight(Utilities.PLAYER_ANIMATION_DURATION_X);
            break;
        default:
            break;
        }
    }

    public static Point getPlayerPosition() {
        return new Point(getCharacterX(), getCharacterY());
    }

    public static void updatePlayerPosition(final int x, final int y) {
        if (!PlayerPath.checkBound(x, y) && !PlayerPath.checkObstacle(x, y)) {
            PlayerPath.savePath();
            Level.getGrid().getChildren().remove(PlayerGraphic.charFrames);
            Level.getGrid().add(new ImageView(
                    new Image("file:res/images/touchTile.png", Utilities.W / 22, Utilities.H / 22, false, false)),
                    getCharacterX(), getCharacterY());
            setCharacterX(getCharacterX() + x);
            setCharacterY(getCharacterY() + y);
            Level.getGrid().add(PlayerGraphic.charFrames, getCharacterX(), getCharacterY());
            fixLayer();
            PlayerPath.checkPath();
        }
    }

    public static void fixLayer() {
        for (Map.Entry<Point, ImageView> obstacle : Obstacle.getObstaclePositions().entrySet()) {
            if ((getCharacterX().equals((int) obstacle.getKey().getX())
                    && getCharacterY().equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (getCharacterX().equals((int) obstacle.getKey().getX()) && getCharacterY()
                            .equals((int) obstacle.getKey().getY() - (Utilities.PLAYER_MOVEMENT_DELTA * 2)))
                    || (getCharacterX().equals((int) obstacle.getKey().getX() - Utilities.PLAYER_MOVEMENT_DELTA)
                            && getCharacterY().equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))
                    || (getCharacterX().equals((int) obstacle.getKey().getX() + Utilities.PLAYER_MOVEMENT_DELTA)
                            && getCharacterY()
                                    .equals((int) obstacle.getKey().getY() - Utilities.PLAYER_MOVEMENT_DELTA))) {
                Level.getGrid().getChildren().remove(obstacle.getValue());
                Level.getGrid().add(obstacle.getValue(), (int) obstacle.getKey().getX(),
                        (int) obstacle.getKey().getY());
            }
        }
    }

    public static Integer getCharacterX() {
        return characterX;
    }

    public static Integer getCharacterY() {
        return characterY;
    }

    public static void setCharacterX(final Integer x) {
        characterX = x;
    }

    public static void setCharacterY(final Integer y) {
        characterY = y;
    }
}