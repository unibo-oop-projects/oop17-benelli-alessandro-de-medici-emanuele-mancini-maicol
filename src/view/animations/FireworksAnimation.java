package view.animations;

import java.util.Random;

import javafx.animation.Animation;
import javafx.animation.Animation.Status;
import javafx.animation.AnimationTimer;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import utilities.Utilities;

public class FireworksAnimation {

    private double fireworksX;
    private double fireworksY;
    private double color;
    private final Random r;
    private final ImageView fireworksImage;
    private final ColorAdjust colorAdjust;
    private final AnimationTimer fireworksTimer;
    private Animation fireworks;

    public FireworksAnimation(final int wTile, final int hTile, final double startX, final double startY,
            final int duration) {
        fireworksImage = new ImageView(new Image("file:res/fireworksAnimationFrame/FireworksFrame.png"));
        r = new Random();
        colorAdjust = new ColorAdjust();
        setFireworksImageDimension(wTile, hTile);

        fireworksTimer = new AnimationTimer() {
            @Override
            public void handle(final long now) {
                fireworksY += 0.5;
                fireworksImage.setTranslateY(fireworksY);
                fireworksImage.setTranslateX(fireworksX);
                fireworksImage.setRotate(0);
            }
        };
        setFireworksAnimation(startX, startY, duration);
    }

    private void setFireworksImageDimension(final int wTile, final int hTile) {
        fireworksImage.setFitWidth(Utilities.W / wTile);
        fireworksImage.setFitHeight(Utilities.H / hTile);
    }

    private void setFireworksAnimation(final double startX, final double startY, final int duration) {
        fireworksX = startX;
        fireworksY = startY;
        
        fireworks = new SpriteAnimation(fireworksImage, Duration.millis(1), 0, 8, 8, 0, 0, 26, 28);
        fireworks.play();
        fireworks = new SpriteAnimation(fireworksImage, Duration.millis(duration), 1, 50, 5, 0, 0, 192, 192);
        fireworks.play();

        fireworks.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(final ObservableValue<? extends Status> observableValue, final Status oldValue,
                    final Status newValue) {
                if (newValue == Status.STOPPED) {
                    color = -1 + (1 - (-1)) * r.nextDouble();
                    fireworksY = startY;
                    fireworksImage.setTranslateY(fireworksY);
                    fireworksImage.setTranslateX(fireworksX);
                    fireworks.play();
                    colorAdjust.setHue(color);
                    fireworksImage.setEffect(colorAdjust);
                }
            }
        });
        fireworksTimer.start();
    }

    public void addFireworksImageToPane(final Pane root) {
        root.getChildren().add(fireworksImage);
    }
}
