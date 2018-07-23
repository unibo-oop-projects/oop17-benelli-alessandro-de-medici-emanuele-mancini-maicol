package view.animations;

import java.util.Random;
import javafx.animation.Animation;
import javafx.animation.Animation.Status;
import javafx.animation.AnimationTimer;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.effect.ColorAdjust;
import javafx.util.Duration;

public class FireworksAnimation extends GeneralAnimationImpl {

    private double color;
    private final Random r;
    private final ColorAdjust colorAdjust;
    private final AnimationTimer fireworksTimer;
    private Animation fireworks;

    public FireworksAnimation(final double wTile, final double hTile, final double startX, final double startY,
            final int duration) {
        super("/fireworksAnimationFrame/fireworksFrame.png");
        this.r = new Random();
        this.colorAdjust = new ColorAdjust();
        this.setImageDimension(wTile, hTile);

        this.fireworksTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {
                y += 0.5;
                image.setTranslateY(y);
                image.setTranslateX(x);
                image.setRotate(0);
            }
        };
        this.setFireworksAnimation(startX, startY, duration);
    }

    private void setFireworksAnimation(final double startX, final double startY, final int duration) {
        this.x = startX;
        this.y = startY;

        this.fireworks = new SpriteAnimation(this.image, Duration.millis(1), 1, 50, 5, 0, 0, 192, 192);
        this.fireworks.play();
        this.fireworks = new SpriteAnimation(this.image, Duration.millis(duration), 1, 50, 5, 0, 0, 192, 192);
        this.fireworks.play();

        this.fireworks.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    color = -1 + (1 - (-1)) * r.nextDouble();
                    y = startY;
                    image.setTranslateY(y);
                    image.setTranslateX(x);
                    fireworks.play();
                    colorAdjust.setHue(color);
                    image.setEffect(colorAdjust);
                }
            }
        });

        this.fireworksTimer.start();
    }
}
