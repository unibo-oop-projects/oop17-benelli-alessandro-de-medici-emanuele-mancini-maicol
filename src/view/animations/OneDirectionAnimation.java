package view.animations;

import javafx.animation.AnimationTimer;

public class OneDirectionAnimation extends GeneralAnimationImpl {

    private long lastUpdate;

    public OneDirectionAnimation(final String path, final double wTile, final double hTile, final double translateX,
            final double translateY, final double rotateAngle, final double animationSpeed) {
        super(path);
        this.setImageDimension(wTile, hTile);
        this.directionImage = 0;
        this.lastUpdate = 0;
        this.x = translateX;
        this.y = translateY;
        this.image.setTranslateX(translateX);
        this.image.setTranslateY(translateY);
        this.image.setRotate(rotateAngle);
        final AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {
                if (now - lastUpdate >= animationSpeed) {

                    if (directionImage == 0) {
                        x += 0.1;
                        image.setTranslateX(x);
                        image.setTranslateY(y);
                        lastUpdate = now;
                        if (x >= (int) (translateX + 5)) {
                            directionImage = 1;
                        }

                    } else if (directionImage == 1) {
                        x -= 0.1;
                        image.setTranslateX(x);
                        image.setTranslateY(y);
                        lastUpdate = now;
                        if (x <= (int) (translateX - 5)) {
                            directionImage = 0;
                        }
                    }
                }
            }
        };
        animationTimer.start();
    }
}
