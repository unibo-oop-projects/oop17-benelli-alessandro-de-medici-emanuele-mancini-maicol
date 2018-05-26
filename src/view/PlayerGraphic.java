package view;

import controller.LevelManager;
import javafx.animation.Animation;
import javafx.geometry.VPos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;
import model.Player;
import utilities.Utilities;
import view.animations.SpriteAnimation;

public class PlayerGraphic {
    
    public static final ImageView charFrames = new ImageView(new Image("file:res/charAnimationFrame/charMovement.png"));
    private static Animation character;
    
    public static void charUp(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(1), 0,
                5, 6,
                112, 288,
                56, 96);
        character.play();
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration), 1,
                5, 6,
                112, 288,
                56, 96);
        character.play();
    }
    
    public static void charDown(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(1), 0,
                5, 6,
                112, 0,
                56, 96);
        character.play();
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration), 1,
                5, 6,
                112, 0,
                56, 96);
        character.play();
    }
    
    public static void charLeft(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(1), 0,
                4, 6,
                112, 96,
                56, 96);
        character.play();
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration), 1,
                4, 6,
                112, 96,
                56, 96);
        character.play();
    }
    
    public static void charRight(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(1), 0,
                4, 6,
                112, 192,
                56, 96);
        character.play();
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration), 1,
                4, 6,
                112, 192,
                56, 96);
        character.play();
    }
    
    public static void playerSetup(int column, int row) {
        charFrames.setFitWidth((double)Utilities.W/21.5);
        charFrames.setFitHeight((double)Utilities.H/12);
        LevelManager.myGrid.add(charFrames, column, row);
        GridPane.setValignment(charFrames, VPos.BOTTOM);

        Player.setCharacterX(GridPane.getColumnIndex(PlayerGraphic.charFrames));
        Player.setCharacterY(GridPane.getRowIndex(PlayerGraphic.charFrames));
        charDown(1);
    }
    
    public static void stopAnimation() {
        character.stop();
    }
}
