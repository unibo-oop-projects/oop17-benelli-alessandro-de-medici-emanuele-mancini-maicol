package view.animations;

import java.util.concurrent.ThreadLocalRandom;

import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import utilities.Utilities;

public class FishAnimation {

    private int directionFish = 0;
    private double fishX;
    private double fishY;
    private ImageView fishImage = new ImageView(new Image("file:res/fishAnimationFrame/fish_tiny.png"));
    private AnimationTimer fishTimer;
    private Animation fishAnimation;
    private Animation fishStaticAnimation;
    private FadeTransition fishStaticFadeIn;

    public FishAnimation(int WTile, int HTile, double SouthLimit, double NorthLimit, double EastLimit,
            double WestLimit) {
        setFishImageDimension(WTile, HTile);
        setFishAnimationFourDirection(SouthLimit, NorthLimit, EastLimit, WestLimit);
    }

    public FishAnimation(int WTile, int HTile, double translateX, double tranlasteY) {
        setFishImageDimension(WTile, HTile);
        setFishAnimationNoMove(translateX, tranlasteY);
    }

    private void setFishImageDimension(int WTile, int HTile) {
        fishImage.setFitWidth(Utilities.W / WTile);
        fishImage.setFitHeight(Utilities.H / HTile);
    }

    private void setFishAnimationFourDirection(double SouthLimit, double NorthLimit, double EastLimit,
            double WestLimit) {
        this.fishX = WestLimit;
        this.fishY = NorthLimit;

        fishAnimation = new SpriteAnimation(fishImage, Duration.millis(1), 0, 8, 8, 0, 0, 26, 28);
        fishAnimation.play();
        fishAnimation = new SpriteAnimation(fishImage, Duration.millis(1500), Animation.INDEFINITE, 8, 8, 0, 0, 26, 28);
        fishAnimation.play();

        fishTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {

                if (directionFish == 0) {
                    fishY += 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(0);
                    if (fishY >= (int) SouthLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }

                } else if (directionFish == 1) {
                    fishY -= 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(180);
                    if (fishY <= (int) NorthLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                } else if (directionFish == 2) {
                    fishX += 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(270);
                    if (fishX >= (int) EastLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                } else if (directionFish == 3) {
                    fishX -= 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(90);
                    if (fishX <= (int) WestLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                }
            }
        };
        fishTimer.start();
    }

    private void setFishAnimationNoMove(double translateX, double tranlasteY) {
        fishStaticAnimation = new SpriteAnimation(fishImage, Duration.millis(1), 0, 8, 8, 0, 0, 26, 26);
        fishStaticAnimation.play();
        fishStaticAnimation = new SpriteAnimation(fishImage, Duration.millis(1500), Animation.INDEFINITE, 8, 8, 0, 0,
                26, 26);
        fishStaticAnimation.play();
        fishImage.setTranslateX(translateX);
        fishImage.setTranslateY(tranlasteY);
        fishImage.setRotate(270);
        fishStaticFadeIn = new FadeTransition(Duration.millis(3000), fishImage);
        fishStaticFadeIn.setFromValue(0.0);
        fishStaticFadeIn.setToValue(1.0);
        fishStaticFadeIn.setCycleCount(Animation.INDEFINITE);
        fishStaticFadeIn.setAutoReverse(true);
        fishStaticFadeIn.play();
    }

    public void addFishImageToPane(Pane root) {
        root.getChildren().add(fishImage);
    }
}
