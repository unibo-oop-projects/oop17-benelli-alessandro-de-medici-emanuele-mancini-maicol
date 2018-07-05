package view.animations;

import javafx.animation.Animation;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import utilities.Utilities;

public class CharAnimation {
    private final ImageView charImage;

    public CharAnimation(final int wTile, final int hTile, final double translateX, final double translateY) {
        charImage = new ImageView(new Image("file:res/charAnimationFrame/char.png"));
        setCharImageDimension(wTile, hTile);
        setCharAnimationNoMove(translateX, translateY);
    }

    private void setCharImageDimension(final int wTile, final int hTile) {
        charImage.setFitWidth((double) Utilities.W / (wTile));
        charImage.setFitHeight((double) Utilities.H / (hTile));
    }

    private void setCharAnimationNoMove(final double translateX, final double translateY) {
        Animation charAnim = new SpriteAnimation(charImage, Duration.millis(1), 0, 4, 1, 0, 0, 28, 48);
        charAnim.play();
        charAnim = new SpriteAnimation(charImage, Duration.millis(10000), Animation.INDEFINITE, 4, 1, 0, 0, 28, 48);
        charAnim.play();
        charImage.setTranslateX(translateX);
        charImage.setTranslateY(translateY);
    }

    public void addCharImageToPane(final StackPane root) {
        root.getChildren().add(charImage);
    }
}
