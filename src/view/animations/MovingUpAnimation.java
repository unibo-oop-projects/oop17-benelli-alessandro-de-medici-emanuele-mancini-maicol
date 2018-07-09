package view.animations;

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

public class MovingUpAnimation {

    private double movingUpX;
    private double movingUpY;
    private int directionimage;
    private final int levelNumberStart;
    private final ImageView movingUpImage;
    private final FadeTransition movingUpFadeOut;
    private final AnimationTimer movingUpTimer;

    public MovingUpAnimation(final int wTile, final int hTile, final double startX, final double startY,
            final int duration, final double rotateAngle, final String string) {

        levelNumberStart = LevelManager.get().getLevelNumber();
        movingUpImage = new ImageView(new Image(string));
        setMovingUpImageDimension(wTile, hTile);

        movingUpFadeOut = new FadeTransition(Duration.millis(duration), movingUpImage);
        movingUpFadeOut.setFromValue(1.0);
        movingUpFadeOut.setToValue(0.0);

        movingUpTimer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                final int levelNumberNext = LevelManager.get().getLevelNumber();

                if (levelNumberStart == levelNumberNext) {
                    if (directionimage == 0) {
                        movingUpY -= 0.1;
                        movingUpX += 0.025;
                        movingUpImage.setTranslateY(movingUpY);
                        movingUpImage.setTranslateX(movingUpX);
                        if (movingUpX >= (int) (startX + 1)) {
                            directionimage = 1;
                        }

                    } else if (directionimage == 1) {
                        movingUpY -= 0.1;
                        movingUpX -= 0.025;
                        movingUpImage.setTranslateY(movingUpY);
                        movingUpImage.setTranslateX(movingUpX);
                        if (movingUpX <= (int) (startX - 1)) {
                            directionimage = 0;
                        }
                    }

                    if (movingUpY < startY - 5 && movingUpFadeOut.getStatus() != Animation.Status.RUNNING) {
                        movingUpFadeOut.play();
                    }
                }
            }
        };

        setMovingUpAnimation(startX, startY, rotateAngle);
    }

    private void setMovingUpAnimation(final double startX, final double startY, final double rotateAngle) {
        movingUpX = startX;
        movingUpY = startY;
        movingUpImage.setRotate(rotateAngle);
        
        final FadeTransition movingUpFadeIn = new FadeTransition(Duration.millis(1000), movingUpImage);
        movingUpFadeIn.setFromValue(0.0);
        movingUpFadeIn.setToValue(1.0);

        movingUpFadeOut.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    movingUpY = startY;
                    movingUpImage.setTranslateY(movingUpY);
                    movingUpImage.setTranslateX(movingUpX);
                    movingUpFadeIn.play();
                }
            }
        });
        movingUpTimer.start();
    }

    private void setMovingUpImageDimension(final int wTile, final int hTile) {
        movingUpImage.setFitWidth(Utilities.W / wTile);
        movingUpImage.setFitHeight(Utilities.H / hTile);
    }

    public void addMovingUpImageToPane(final Pane root) {
        root.getChildren().add(movingUpImage);
    }
}
