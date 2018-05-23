package view.animations;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import utilities.Utilities;

public class CharAnimation {
    
    ImageView charImage = new ImageView(new Image("file:res/charAnimationFrame/char.png"));

    public void setCharImageDimension(int WTile, int HTile) {
        charImage.setFitWidth((double)Utilities.W/(WTile));
        charImage.setFitHeight((double)Utilities.H/(HTile));
    }
    
    public void setCharAnimationNoMove (double translateX, double translateY) {
        Animation charAnimation = new SpriteAnimation(
                charImage,
                Duration.millis(1), 0,
                4, 1,
                0, 0,
                28, 48);
        charAnimation.play();
        charAnimation = new SpriteAnimation(
                charImage,
                Duration.millis(10000), Animation.INDEFINITE,
                4, 1,
                0, 0,
                28, 48);
        charAnimation.play();             
        //Set char position
        charImage.setTranslateX(translateX);
        charImage.setTranslateY(translateY);
    }
    
    public void addCharImageToPane (StackPane root) {
        root.getChildren().add(charImage);
    }
}
