package view.animations;

import java.util.Random;

import controller.LevelManagerImpl;
import javafx.animation.Animation;
import javafx.animation.Animation.Status;
import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.util.Duration;
import utilities.Utilities;

public class MovingDownAnimation extends GeneralAnimationImpl {

    private final int levelNumberStart;
    private int levelNumberNext;
    private double startMovingDownX;
    private double startMovingDownY;
    private final Random r;
    private final FadeTransition movingDownFadeOut;
    private final AnimationTimer movingDownTimer;

    public MovingDownAnimation(final double wTile, final double hTile, final double startX, final double startY,
            final int duration, final double rotateAngle, final String path) {
        super(path);
        this.levelNumberStart = LevelManagerImpl.get().getLevelNumber();
        this.r = new Random();
        this.setImageDimension(wTile, hTile);

        this.movingDownFadeOut = new FadeTransition(Duration.millis(duration), this.image);
        this.movingDownFadeOut.setFromValue(1.0);
        this.movingDownFadeOut.setToValue(0.0);

        this.movingDownTimer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                levelNumberNext = LevelManagerImpl.get().getLevelNumber();

                if (levelNumberStart == levelNumberNext) {
                    if (directionImage == 0) {
                        y += 0.2;
                        x += 0.1;
                        image.setTranslateY(y);
                        image.setTranslateX(x);
                        if (x >= (int) (startX + 3)) {
                            directionImage = 1;
                        }

                    } else if (directionImage == 1) {
                        y += 0.2;
                        x -= 0.1;
                        image.setTranslateY(y);
                        image.setTranslateX(x);
                        if (x <= (int) (startX - 3)) {
                            directionImage = 0;
                        }
                    }

                    if (y > startY + 30 && movingDownFadeOut.getStatus() != Animation.Status.RUNNING) {
                        movingDownFadeOut.play();
                    }
                }
            }
        };

        this.setMovingDownAnimation(startX, startY, rotateAngle);
    }

    public MovingDownAnimation(final double wTile, final double hTile, final int duration, final double rotateAngle,
            final String path) {
        super(path);

        this.levelNumberStart = LevelManagerImpl.get().getLevelNumber();
        this.r = new Random();
        this.setImageDimension(wTile, hTile);
        this.image.setRotate(rotateAngle);

        this.movingDownFadeOut = new FadeTransition(Duration.millis(duration), this.image);
        this.movingDownFadeOut.setFromValue(1.0);
        this.movingDownFadeOut.setToValue(0.0);

        this.x = -0 + (Utilities.W - (-0)) * r.nextDouble();
        this.y = -0 + (Utilities.H - (-0)) * r.nextDouble();
        while (this.x > ((Utilities.W / 21) * 4) && this.x < ((Utilities.W / 21) * 16)
                && this.y > ((Utilities.H / 21) * 4) && this.y < ((Utilities.H / 21) * 14)) {
            this.x = -0 + (Utilities.W - (-0)) * r.nextDouble();
            this.y = -0 + (Utilities.H - (-0)) * r.nextDouble();
        }

        this.startMovingDownX = this.x;
        this.startMovingDownY = this.y;

        movingDownTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {
                levelNumberNext = LevelManagerImpl.get().getLevelNumber();

                if (levelNumberStart == levelNumberNext) {
                    if (directionImage == 0) {
                        y += 0.2;
                        x += 0.1;
                        image.setTranslateY(y);
                        image.setTranslateX(x);
                        if (x >= (int) (startMovingDownX + 3)) {
                            directionImage = 1;
                        }

                    } else if (directionImage == 1) {
                        y += 0.2;
                        x -= 0.1;
                        image.setTranslateY(y);
                        image.setTranslateX(x);
                        if (x <= (int) (startMovingDownX - 3)) {
                            directionImage = 0;
                        }
                    }

                    if (y > startMovingDownY + 50 && movingDownFadeOut.getStatus() != Animation.Status.RUNNING) {
                        movingDownFadeOut.play();
                    }
                }
            }
        };

        this.setMovingDownAnimationRandom(duration);
    }

    private void setMovingDownAnimation(final double startX, final double startY, final double rotateAngle) {
        this.x = startX;
        this.y = startY;
        this.image.setRotate(rotateAngle);

        this.movingDownFadeOut.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    y = startY;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    image.setOpacity(1.0);
                }
            }
        });
        this.movingDownTimer.start();
    }

    private void setMovingDownAnimationRandom(final double duration) {

        final FadeTransition movingDownFadeIn = new FadeTransition(Duration.millis(duration), this.image);
        movingDownFadeIn.setFromValue(0.0);
        movingDownFadeIn.setToValue(1.0);

        this.movingDownFadeOut.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    x = -0 + (Utilities.W - (-0)) * r.nextDouble();
                    y = -0 + (Utilities.H - (-0)) * r.nextDouble();
                    while (x > ((Utilities.W / 21) * 4) && x < ((Utilities.W / 21) * 16) && y > ((Utilities.H / 21) * 4)
                            && y < ((Utilities.H / 21) * 14)) {
                        x = -0 + (Utilities.W - (-0)) * r.nextDouble();
                        y = -0 + (Utilities.H - (-0)) * r.nextDouble();
                    }
                    startMovingDownX = x;
                    startMovingDownY = y;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    movingDownFadeIn.play();
                }
            }
        });

        this.movingDownTimer.start();
    }
}
