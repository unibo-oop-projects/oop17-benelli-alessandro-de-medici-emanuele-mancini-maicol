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
    
    public static void charUp (double duration) {
        final Animation charUp = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                5, 6,
                112, 288,
                56, 96);
        charUp.setCycleCount(1);
        charUp.play();
    }
    
    public static void charDown (double duration) {
        final Animation charUp = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                5, 6,
                112, 0,
                56, 96);
        charUp.setCycleCount(1);
        charUp.play();
    }
    
    public static void charLeft (double duration) {
        final Animation charUp = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                4, 6,
                112, 96,
                56, 96);
        charUp.setCycleCount(1);
        charUp.play();
    }
    
    public static void charRight (double duration) {
        final Animation charUp = new SpriteAnimation(
                charFrames,
                Duration.millis(duration),
                4, 6,
                112, 192,
                56, 96);
        charUp.setCycleCount(1);
        charUp.play();
    }
    
    
    public static void playerSetup() {
        charFrames.setFitWidth((double)Utilities.W/18.81);
        charFrames.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(charFrames, VPos.BOTTOM);
        
        Game.characterUp.setFitWidth((double)Utilities.W/18.81);
        Game.characterUp.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(Game.characterUp, VPos.BOTTOM);
        
        Game.characterDown.setFitWidth((double)Utilities.W/22);
        Game.characterDown.setFitHeight((double)Utilities.H/11);
        Game.myGrid.add(Game.characterDown, 10, 16);
        GridPane.setValignment(Game.characterDown, VPos.BOTTOM);
        
        Game.characterLeft.setFitWidth((double)Utilities.W/22);
        Game.characterLeft.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(Game.characterLeft, VPos.BOTTOM);
        
        Game.characterRight.setFitWidth((double)Utilities.W/22);
        Game.characterRight.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(Game.characterRight, VPos.BOTTOM);
        
        charUp(1);
        charDown(1);
        charLeft(1);
        charRight(1);
        
        
    }
    
    

}
