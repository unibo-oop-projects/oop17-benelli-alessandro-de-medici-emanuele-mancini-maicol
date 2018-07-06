package view.animations;

import java.util.Random;

import controller.LevelManager;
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
    private double startMovingDownX;
    private double startMovingDownY;
    private int directionimage;
    private final int levelNumberStart;
    private int levelNumberNext;
    private final Random r;
    private final ImageView movingDownImage;
    private final FadeTransition movingDownFadeOut;
    private final AnimationTimer movingDownTimer;

    public MovingDownAnimation(final int wTile, final int hTile, final double startX, final double startY,
            final int duration, final double rotateAngle, final String string) {

        levelNumberStart = LevelManager.get().getLevelNumber();
        r = new Random();
        movingDownImage = new ImageView(new Image(string));
        setMovingDownImageDimension(wTile, hTile);

        movingDownFadeOut = new FadeTransition(Duration.millis(duration), movingDownImage);
        movingDownFadeOut.setFromValue(1.0);
        movingDownFadeOut.setToValue(0.0);

        movingDownTimer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                levelNumberNext = LevelManager.get().getLevelNumber();

                if (levelNumberStart == levelNumberNext) {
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
            }
        };

        setMovingDownAnimation(startX, startY, rotateAngle);
    }

    public MovingDownAnimation(final int wTile, final int hTile, final int duration, final double rotateAngle,
            final String string) {

        levelNumberStart = LevelManager.get().getLevelNumber();
        r = new Random();
        movingDownImage = new ImageView(new Image(string));
        setMovingDownImageDimension(wTile, hTile);
        movingDownImage.setRotate(rotateAngle);

        movingDownFadeOut = new FadeTransition(Duration.millis(duration), movingDownImage);
        movingDownFadeOut.setFromValue(1.0);
        movingDownFadeOut.setToValue(0.0);

        movingDownX = -0 + (Utilities.W - (-0)) * r.nextDouble();
        movingDownY = -0 + (Utilities.H - (-0)) * r.nextDouble();
        while (movingDownX > ((Utilities.W / 21) * 4) && movingDownX < ((Utilities.W / 21) * 16)
                && movingDownY > ((Utilities.H / 21) * 4) && movingDownY < ((Utilities.H / 21) * 14)) {
            movingDownX = -0 + (Utilities.W - (-0)) * r.nextDouble();
            movingDownY = -0 + (Utilities.H - (-0)) * r.nextDouble();
        }
        startMovingDownX = movingDownX;
        startMovingDownY = movingDownY;

        movingDownTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {
                levelNumberNext = LevelManager.get().getLevelNumber();

                if (levelNumberStart == levelNumberNext) {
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

                    if (movingDownY > startMovingDownY + 50
                            && movingDownFadeOut.getStatus() != Animation.Status.RUNNING) {
                        movingDownFadeOut.play();
                        movingDownFadeOut.getOnFinished();
                    }
                }
            }
        };

        setMovingDownAnimationRandom(duration);
    }

    private void setMovingDownAnimation(final double startX, final double startY, final double rotateAngle) {
        movingDownX = startX;
        movingDownY = startY;
        movingDownImage.setRotate(rotateAngle);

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
        movingDownTimer.start();
    }

    private void setMovingDownAnimationRandom(final double duration) {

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
                    while (movingDownX > ((Utilities.W / 21) * 4) && movingDownX < ((Utilities.W / 21) * 16)
                            && movingDownY > ((Utilities.H / 21) * 4) && movingDownY < ((Utilities.H / 21) * 14)) {
                        movingDownX = -0 + (Utilities.W - (-0)) * r.nextDouble();
                        movingDownY = -0 + (Utilities.H - (-0)) * r.nextDouble();
                    }
                    startMovingDownX = movingDownX;
                    startMovingDownY = movingDownY;
                    movingDownImage.setTranslateY(movingDownY);
                    movingDownImage.setTranslateX(movingDownX);
                    movingDownFadeIn.play();
                }
            }
        });

        movingDownTimer.start();
    }

    private void setMovingDownImageDimension(final int wTile, final int hTile) {
        movingDownImage.setFitWidth(Utilities.W / wTile);
        movingDownImage.setFitHeight(Utilities.H / hTile);
    }

    public void addMovingDownImageToPane(final Pane root) {
        root.getChildren().add(movingDownImage);
    }
}
