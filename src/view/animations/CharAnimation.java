package view.animations;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import utilities.Utilities;
import view.SpriteAnimation;

public class CharAnimation {
    
    ImageView charImage = new ImageView(new Image("file:res/char animation frame/char.png"));

    public void setCharImageDimension(int WTile, int HTile) {
        charImage.setFitWidth((double)Utilities.W/(WTile));
        charImage.setFitHeight((double)Utilities.H/(HTile));
    }
    
    public void setCharAnimationNoMove (double translateX, double translateY) {
        final Animation charAnimation = new SpriteAnimation(
                charImage,
                Duration.millis(10000),
                4, 1,
                0, 0,
                28, 48);
        charAnimation.setCycleCount(Animation.INDEFINITE);
        charAnimation.play();
        //Fix char animation
        FadeTransition charFix = new FadeTransition(Duration.millis(2500), charImage);
        charFix.setFromValue(0.0);
        charFix.setToValue(0.0);
        charFix.play();
        FadeTransition charFadeIn = new FadeTransition(Duration.millis(1000), charImage);
        charFadeIn.setFromValue(0.0);
        charFadeIn.setToValue(1.0);
        charFadeIn.setDelay(Duration.millis(2500));
        charFadeIn.play();               
        //Set char position
        charImage.setTranslateX(translateX);
        charImage.setTranslateY(translateY);

    }
    
    public void addCharImageToPane (StackPane root) {
        root.getChildren().add(charImage);
    }
}
