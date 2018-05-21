package view;

import javafx.animation.Animation;
import javafx.geometry.VPos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;
import utilities.Utilities;
import view.animations.SpriteAnimation;

public class PlayerGraphic {
    
    public static ImageView charFrames = new ImageView(new Image("file:res/charAnimationFrame/charMovement.png"));
    private static Animation character;
    
    public static void charUp(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                5, 6,
                112, 288,
                56, 96);
        character.setCycleCount(1);
        character.play();
    }
    
    public static void charDown(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                5, 6,
                112, 0,
                56, 96);
        character.setCycleCount(1);
        character.play();
    }
    
    public static void charLeft(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                4, 6,
                112, 96,
                56, 96);
        character.setCycleCount(1);
        character.play();
    }
    
    public static void charRight(double duration) {
        character = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                4, 6,
                112, 192,
                56, 96);
        character.setCycleCount(1);
        character.play();
    }
    
    public static void playerSetup() {
        charFrames.setFitWidth((double)Utilities.W/18.81);
        charFrames.setFitHeight((double)Utilities.H/11);
        Game.myGrid.add(charFrames, 10, 16);
        GridPane.setValignment(charFrames, VPos.BOTTOM);
        
        charUp(1);
        charDown(1);
        charLeft(1);
        charRight(1);
    }
}
