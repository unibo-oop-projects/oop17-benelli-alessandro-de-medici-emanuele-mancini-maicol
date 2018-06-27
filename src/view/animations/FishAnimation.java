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

    private int directionFish;
    private double fishX;
    private double fishY;
    private ImageView fishImage;
    private Animation fishAnimation;
    private Animation fishStaticAnimation;


    public FishAnimation(final int wTile, final int hTile, final double southLimit, final double northLimit,
            final double eastLimit, final double westLimit) {
        fishImage = new ImageView(new Image("file:res/fishAnimationFrame/fish_tiny.png"));
        directionFish = 0;
        setFishImageDimension(wTile, hTile);
        setFishAnimationFourDirection(southLimit, northLimit, eastLimit, westLimit);
    }

    public FishAnimation(final int wTile, final int hTile, final double translateX, final double tranlasteY) {
        fishImage = new ImageView(new Image("file:res/fishAnimationFrame/fish_tiny.png"));
        directionFish = 0;
        setFishImageDimension(wTile, hTile);
        setFishAnimationNoMove(translateX, tranlasteY);
    }

    private void setFishImageDimension(final int wTile,final  int hTile) {
        fishImage.setFitWidth(Utilities.W / wTile);
        fishImage.setFitHeight(Utilities.H / hTile);
    }

    private void setFishAnimationFourDirection(final double southLimit, final double northLimit, final double eastLimit,
            final double westLimit) {
        this.fishX = westLimit;
        this.fishY = northLimit;

        fishAnimation = new SpriteAnimation(fishImage, Duration.millis(1), 0, 8, 8, 0, 0, 26, 28);
        fishAnimation.play();
        fishAnimation = new SpriteAnimation(fishImage, Duration.millis(1500), Animation.INDEFINITE, 8, 8, 0, 0, 26, 28);
        fishAnimation.play();

        final AnimationTimer fishTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {

                if (directionFish == 0) {
                    fishY += 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(0);
                    if (fishY >= (int) southLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }

                } else if (directionFish == 1) {
                    fishY -= 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(180);
                    if (fishY <= (int) northLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                } else if (directionFish == 2) {
                    fishX += 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(270);
                    if (fishX >= (int) eastLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                } else if (directionFish == 3) {
                    fishX -= 0.7;
                    fishImage.setTranslateY(fishY);
                    fishImage.setTranslateX(fishX);
                    fishImage.setRotate(90);
                    if (fishX <= (int) westLimit) {
                        directionFish = ThreadLocalRandom.current().nextInt(0, 4);
                    }
                }
            }
        };
        fishTimer.start();
    }

    private void setFishAnimationNoMove(final double translateX, final double tranlasteY) {
        fishStaticAnimation = new SpriteAnimation(fishImage, Duration.millis(1), 0, 8, 8, 0, 0, 26, 26);
        fishStaticAnimation.play();
        fishStaticAnimation = new SpriteAnimation(fishImage, Duration.millis(1500), Animation.INDEFINITE, 8, 8, 0, 0,
                26, 26);
        fishStaticAnimation.play();
        fishImage.setTranslateX(translateX);
        fishImage.setTranslateY(tranlasteY);
        fishImage.setRotate(270);
        final FadeTransition fishStaticFadeIn = new FadeTransition(Duration.millis(3000), fishImage);
        fishStaticFadeIn.setFromValue(0.0);
        fishStaticFadeIn.setToValue(1.0);
        fishStaticFadeIn.setCycleCount(Animation.INDEFINITE);
        fishStaticFadeIn.setAutoReverse(true);
        fishStaticFadeIn.play();
    }

    public void addFishImageToPane(final Pane root) {
        root.getChildren().add(fishImage);
    }
}
