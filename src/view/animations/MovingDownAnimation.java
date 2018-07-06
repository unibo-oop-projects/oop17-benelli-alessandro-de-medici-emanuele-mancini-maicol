package view.animations;

import java.util.Random;

import javafx.animation.Animation;
import javafx.animation.Animation.Status;
import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import utilities.Utilities;

public class MovingDownAnimation {

    private double movingDownX;
    private double movingDownY;
    private final ImageView movingDownImage;
    private int directionimage;
    private final Random r;
    private double startMovingDownX;
    private double startMovingDownY;

    public MovingDownAnimation(final int wTile, final int hTile, final double startX, final double startY,
            final int duration, final double rotateAngle, final String string) {
        r = new Random();
        movingDownImage = new ImageView(new Image(string));
        setMovingDownImageDimension(wTile, hTile);
        setMovingDownAnimation(startX, startY, duration, rotateAngle);
    }

    public MovingDownAnimation(final int wTile, final int hTile, final int duration, final double rotateAngle,
            final String string) {
        r = new Random();
        movingDownImage = new ImageView(new Image(string));
        setMovingDownImageDimension(wTile, hTile);
        setMovingDownAnimationRandom(duration, rotateAngle);
    }

    private void setMovingDownImageDimension(final int wTile, final int hTile) {
        movingDownImage.setFitWidth(Utilities.W / wTile);
        movingDownImage.setFitHeight(Utilities.H / hTile);
    }

    private void setMovingDownAnimation(final double startX, final double startY, final int duration,
            final double rotateAngle) {
        movingDownX = startX;
        movingDownY = startY;
        movingDownImage.setRotate(rotateAngle);
        final FadeTransition movingDownFadeOut = new FadeTransition(Duration.millis(duration), movingDownImage);
        movingDownFadeOut.setFromValue(1.0);
        movingDownFadeOut.setToValue(0.0);
        movingDownFadeOut.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    movingDownY = startY;
                    movingDownImage.setTranslateY(movingDownY);
                    movingDownImage.setTranslateX(movingDownX);
                    movingDownImage.setOpacity(1.0);
                }
            }
        });

        final AnimationTimer movingDownTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {

                if (directionimage == 0) {
                    movingDownY += 0.2;
                    movingDownX += 0.1;
                    movingDownImage.setTranslateY(movingDownY);
                    movingDownImage.setTranslateX(movingDownX);
                    if (movingDownX >= (int) (startX + 3)) {
                        directionimage = 1;
                    }

                } else if (directionimage == 1) {
                    movingDownY += 0.2;
                    movingDownX -= 0.1;
                    movingDownImage.setTranslateY(movingDownY);
                    movingDownImage.setTranslateX(movingDownX);
                    if (movingDownX <= (int) (startX - 3)) {
                        directionimage = 0;
                    }
                }

                if (movingDownY > startY + 30 && movingDownFadeOut.getStatus() != Animation.Status.RUNNING) {
                    movingDownFadeOut.play();
                    movingDownFadeOut.getOnFinished();
                }
            }
        };

        movingDownTimer.start();
    }

    private void setMovingDownAnimationRandom(final int duration, final double rotateAngle) {
        movingDownX = -0 + (Utilities.W - (-0)) * r.nextDouble();
        movingDownY = -0 + (Utilities.H - (-0)) * r.nextDouble();
        startMovingDownX = movingDownX;
        startMovingDownY = movingDownY;
        movingDownImage.setRotate(rotateAngle);
        
        final FadeTransition movingDownFadeOut = new FadeTransition(Duration.millis(duration), movingDownImage);
        movingDownFadeOut.setFromValue(1.0);
        movingDownFadeOut.setToValue(0.0);
        
        final FadeTransition movingDownFadeIn = new FadeTransition(Duration.millis(duration), movingDownImage);
        movingDownFadeIn.setFromValue(0.0);
        movingDownFadeIn.setToValue(1.0);
        
        movingDownFadeOut.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    movingDownX = -0 + (Utilities.W - (-0)) * r.nextDouble();
                    movingDownY = -0 + (Utilities.H - (-0)) * r.nextDouble();
                    startMovingDownX = movingDownX;
                    startMovingDownY = movingDownY;
                    movingDownImage.setTranslateY(movingDownY);
                    movingDownImage.setTranslateX(movingDownX);
                    movingDownFadeIn.play();
                }
            }
        });

        final AnimationTimer movingDownTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {

                if (directionimage == 0) {
                    movingDownY += 0.2;
                    movingDownX += 0.1;
                    movingDownImage.setTranslateY(movingDownY);
                    movingDownImage.setTranslateX(movingDownX);
                    if (movingDownX >= (int) (startMovingDownX + 3)) {
                        directionimage = 1;
                    }

                } else if (directionimage == 1) {
                    movingDownY += 0.2;
                    movingDownX -= 0.1;
                    movingDownImage.setTranslateY(movingDownY);
                    movingDownImage.setTranslateX(movingDownX);
                    if (movingDownX <= (int) (startMovingDownX - 3)) {
                        directionimage = 0;
                    }
                }

                if (movingDownY > startMovingDownY + 50 && movingDownFadeOut.getStatus() != Animation.Status.RUNNING) {
                    movingDownFadeOut.play();
                    movingDownFadeOut.getOnFinished();
                }
            }
        };

        movingDownTimer.start();
    }

    public void addMovingDownImageToPane(final Pane root) {
        root.getChildren().add(movingDownImage);
    }
}
