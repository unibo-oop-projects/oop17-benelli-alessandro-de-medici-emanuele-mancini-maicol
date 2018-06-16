package view.animations;

import java.util.Random;

import javafx.animation.Animation;
import javafx.animation.Animation.Status;
import javafx.animation.AnimationTimer;
import javafx.animation.FillTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import utilities.Utilities;

public class FireworksAnimation {

    private double fireworksX;
    private double fireworksY;
    private Random r = new Random();
    private double color;
    private ImageView fireworksImage = new ImageView(new Image("file:res/fireworksAnimationFrame/FireworksFrame.png"));
    private AnimationTimer FireworksTimer;
    private Animation fireworksAnimation;
    private ColorAdjust colorAdjust = new ColorAdjust();

    public FireworksAnimation(int WTile, int HTile, double startX, double startY, int duration) {
        setfireworksImageDimension(WTile, HTile);
        setfireworksAnimation(startX, startY, duration);
    }

    private void setfireworksImageDimension(int WTile, int HTile) {
        fireworksImage.setFitWidth(Utilities.W / WTile);
        fireworksImage.setFitHeight(Utilities.H / HTile);
    }

    private void setfireworksAnimation(double startX, double startY, int duration) {
        fireworksX = startX;
        fireworksY = startY;
        fireworksAnimation = new SpriteAnimation(fireworksImage, Duration.millis(1), 0, 8, 8, 0, 0, 26, 28);
        fireworksAnimation.play();
        fireworksAnimation = new SpriteAnimation(fireworksImage, Duration.millis(duration), 1, 50, 5, 0, 0, 192, 192);
        fireworksAnimation.play();

        fireworksAnimation.statusProperty().addListener(new ChangeListener<Status>() {
            @Override
            public void changed(ObservableValue<? extends Status> observableValue, Status oldValue, Status newValue) {
                if (newValue == Status.STOPPED) {
                    color = -1 + (1 - (-1)) * r.nextDouble();
                    fireworksY = startY;
                    fireworksImage.setTranslateY(fireworksY);
                    fireworksImage.setTranslateX(fireworksX);
                    fireworksAnimation.play();
                    colorAdjust.setHue(color);
                    fireworksImage.setEffect(colorAdjust);
                }
            }
        });

        FireworksTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                fireworksY += 0.5;
                fireworksImage.setTranslateY(fireworksY);
                fireworksImage.setTranslateX(fireworksX);
                fireworksImage.setRotate(0);
            }
        };

        FireworksTimer.start();
    }

    public void addfireworksImageToPane(Pane root) {
        root.getChildren().add(fireworksImage);
    }
}
