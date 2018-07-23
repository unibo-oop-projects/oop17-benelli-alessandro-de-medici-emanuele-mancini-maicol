package view.animations;

import javafx.animation.Animation;
import javafx.util.Duration;

public class CharAnimation extends GeneralAnimationImpl {

    public CharAnimation(final int wTile, final int hTile, final double translateX, final double translateY,
            final String path) {
        super(path);
        this.setImageDimension(wTile, hTile);
        this.setCharAnimationNoMove(translateX, translateY);
    }

    private void setCharAnimationNoMove(final double translateX, final double translateY) {
        Animation charAnim = new SpriteAnimation(this.image, Duration.millis(1), 0, 4, 1, 0, 0, 28, 48);
        charAnim.play();
        charAnim = new SpriteAnimation(this.image, Duration.millis(10000), Animation.INDEFINITE, 4, 1, 0, 0, 28, 48);
        charAnim.play();
        this.image.setTranslateX(translateX);
        this.image.setTranslateY(translateY);
    }
}