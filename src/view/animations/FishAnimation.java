package view.animations;

import java.util.concurrent.ThreadLocalRandom;
import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.util.Duration;

public class FishAnimation extends GeneralAnimationImpl {

    public FishAnimation(final double wTile, final double hTile, final double southLimit, final double northLimit,
            final double eastLimit, final double westLimit) {
        super("/fishAnimationFrame/fishFrame.png");
        this.x = westLimit;
        this.y = northLimit;

        this.directionImage = 0;
        this.setImageDimension(wTile, hTile);

        final AnimationTimer fishTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {

                if (directionImage == 0) {
                    y += 0.7;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    image.setRotate(0);
                    if (y >= (int) southLimit) {
                        directionImage = ThreadLocalRandom.current().nextInt(0, 4);
                    }

                } else if (directionImage == 1) {
                    y -= 0.7;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    image.setRotate(180);
                    if (y <= (int) northLimit) {
                        directionImage = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                } else if (directionImage == 2) {
                    x += 0.7;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    image.setRotate(270);
                    if (x >= (int) eastLimit) {
                        directionImage = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                } else if (directionImage == 3) {
                    x -= 0.7;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    image.setRotate(90);
                    if (x <= (int) westLimit) {
                        directionImage = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                }
            }
        };

        Animation fishAnimation = new SpriteAnimation(image, Duration.millis(1), 0, 8, 8, 0, 0, 26, 28);
        fishAnimation.play();
        fishAnimation = new SpriteAnimation(image, Duration.millis(1500), Animation.INDEFINITE, 8, 8, 0, 0, 26, 28);
        fishAnimation.play();

        fishTimer.start();
    }

    public FishAnimation(final double wTile, final double hTile, final double translateX, final double tranlasteY) {
        super("/fishAnimationFrame/fishFrame.png");
        this.directionImage = 0;
        this.setImageDimension(wTile, hTile);
        this.setFishAnimationNoMove(translateX, tranlasteY);
    }

    private void setFishAnimationNoMove(final double translateX, final double tranlasteY) {
        Animation fishStaticAnimation = new SpriteAnimation(this.image, Duration.millis(1), 0, 8, 8, 0, 0, 26, 26);
        fishStaticAnimation.play();
        fishStaticAnimation = new SpriteAnimation(this.image, Duration.millis(1500), Animation.INDEFINITE, 8, 8, 0, 0,
                26, 26);
        fishStaticAnimation.play();

        this.image.setTranslateX(translateX);
        this.image.setTranslateY(tranlasteY);
        this.image.setRotate(270);

        final FadeTransition fishStaticFadeIn = new FadeTransition(Duration.millis(3000), this.image);
        fishStaticFadeIn.setFromValue(0.0);
        fishStaticFadeIn.setToValue(1.0);
        fishStaticFadeIn.setCycleCount(Animation.INDEFINITE);
        fishStaticFadeIn.setAutoReverse(true);
        fishStaticFadeIn.play();
    }
}
