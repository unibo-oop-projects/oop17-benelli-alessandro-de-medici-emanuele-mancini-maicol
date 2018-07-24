package view.animations;

import controller.LevelManagerImpl;
import javafx.animation.Animation;
import javafx.animation.Animation.Status;
import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.util.Duration;

public class MovingUpAnimation extends GeneralAnimationImpl {

    private final int levelNumberStart;
    private final FadeTransition movingUpFadeOut;
    private final AnimationTimer movingUpTimer;

    public MovingUpAnimation(final double wTile, final double hTile, final double startX, final double startY,
            final int duration, final double rotateAngle, final String path) {
        super(path);

        this.levelNumberStart = LevelManagerImpl.get().getLevelNumber();
        this.setImageDimension(wTile, hTile);
        this.movingUpFadeOut = new FadeTransition(Duration.millis(duration), this.image);
        this.movingUpFadeOut.setFromValue(1.0);
        this.movingUpFadeOut.setToValue(0.0);

        this.movingUpTimer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                final int levelNumberNext = LevelManagerImpl.get().getLevelNumber();

                if (levelNumberStart == levelNumberNext) {
                    if (directionImage == 0) {
                        y -= 0.1;
                        x += 0.025;
                        image.setTranslateY(y);
                        image.setTranslateX(x);
                        if (x >= (int) (startX + 1)) {
                            directionImage = 1;
                        }

                    } else if (directionImage == 1) {
                        y -= 0.1;
                        x -= 0.025;
                        image.setTranslateY(y);
                        image.setTranslateX(x);
                        if (x <= (int) (startX - 1)) {
                            directionImage = 0;
                        }
                    }

                    if (y < startY - 5 && movingUpFadeOut.getStatus() != Animation.Status.RUNNING) {
                        movingUpFadeOut.play();
                    }
                }
            }
        };

        this.setMovingUpAnimation(startX, startY, rotateAngle);
    }

    private void setMovingUpAnimation(final double startX, final double startY, final double rotateAngle) {
        this.x = startX;
        this.y = startY;
        this.image.setRotate(rotateAngle);

        final FadeTransition movingUpFadeIn = new FadeTransition(Duration.millis(1000), this.image);
        movingUpFadeIn.setFromValue(0.0);
        movingUpFadeIn.setToValue(1.0);

        this.movingUpFadeOut.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    y = startY;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    movingUpFadeIn.play();
                }
            }
        });
        this.movingUpTimer.start();
    }
}
