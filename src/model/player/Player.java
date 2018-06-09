package model.player;

import java.awt.Point;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import model.level.Level;
import view.PlayerGraphic;
import view.levels.LevelOne;
import controller.LevelManager;
import controller.player.PlayerInput;
import controller.player.PlayerPath;
import utilities.Utilities;

public class Player {

    private static Integer characterX;
    private static Integer characterY;

    public static void move() {
        switch (PlayerInput.getDirection()) {
        case "UP":
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(0, -Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.charUp(Utilities.PLAYER_ANIMATION_DURATION_Y);
            break;
        case "DOWN":
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(0, Utilities.PLAYER_MOVEMENT_DELTA);
            PlayerGraphic.charDown(Utilities.PLAYER_ANIMATION_DURATION_Y);
            break;
        case "LEFT":
            PlayerGraphic.stopAnimation();
            updatePlayerPosition(-Utilities.PLAYER_MOVEMENT_DELTA, 0);
            PlayerGraphic.charLeft(Utilities.PLAYER_ANIMATION_DURATION_X);
            break;
        case "RIGHT":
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
        if (PlayerPath.checkBound(x, y)) {
            // To-do: Out of Bound exception...
            System.out.println("Out of bound");
        } else {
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
        // To-do: Improve to be compatible with all obstacles in the map | All obstacles
        // have the same name?
        if ((getCharacterX().equals(GridPane.getColumnIndex(LevelOne.obstacle1))
                && getCharacterY().equals(GridPane.getRowIndex(LevelOne.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA))
                || (getCharacterX().equals(GridPane.getColumnIndex(LevelOne.obstacle1)) && getCharacterY()
                        .equals(GridPane.getRowIndex(LevelOne.obstacle1) - (Utilities.PLAYER_MOVEMENT_DELTA * 2)))
                || (getCharacterX()
                        .equals(GridPane.getColumnIndex(LevelOne.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA)
                        && getCharacterY()
                                .equals(GridPane.getRowIndex(LevelOne.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA))
                || (getCharacterX()
                        .equals(GridPane.getColumnIndex(LevelOne.obstacle1) + Utilities.PLAYER_MOVEMENT_DELTA)
                        && getCharacterY()
                                .equals(GridPane.getRowIndex(LevelOne.obstacle1) - Utilities.PLAYER_MOVEMENT_DELTA))) {
            Level.getGrid().getChildren().remove(LevelOne.obstacle1);
            Level.getGrid().add(LevelOne.obstacle1, GridPane.getColumnIndex(LevelOne.obstacle1),
                    GridPane.getRowIndex(LevelOne.obstacle1));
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