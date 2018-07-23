package view.animations;

import javafx.animation.Animation;
import javafx.util.Duration;

public class CatAnimation extends GeneralAnimationImpl {

    public CatAnimation(final double wTile, final double hTile, final double translateX, final double translateY,
            final String path) {
        super(path);

        this.setImageDimension(wTile, hTile);
        this.setCatAnimationNoMove(translateX, translateY);
    }

    private void setCatAnimationNoMove(final double translateX, final double translateY) {
        Animation catAnim = new SpriteAnimation(this.image, Duration.millis(1), 0, 3, 3, 0, 0, 32, 32);
        catAnim.play();
        catAnim = new SpriteAnimation(this.image, Duration.millis(2500), Animation.INDEFINITE, 3, 3, 0, 0, 32, 32);
        catAnim.play();
        catAnim.setAutoReverse(true);
        this.image.setTranslateX(translateX);
        this.image.setTranslateY(translateY);
    }
}