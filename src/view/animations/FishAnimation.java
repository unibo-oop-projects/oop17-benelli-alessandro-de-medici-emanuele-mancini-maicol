package view.animations;

import java.util.concurrent.ThreadLocalRandom;

import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import utilities.Utilities;
import view.SpriteAnimation;

public class FishAnimation {
    
    private int directionFish = 0;
    private double fishX;
    private double fishY;
    
    ImageView fishImage = new ImageView(new Image("file:res/fish animation frame/fish_tiny.png"));
    
    public void setFishImageDimension(int WTile, int HTile) {
        fishImage.setFitWidth(Utilities.W/WTile);
        fishImage.setFitHeight(Utilities.H/HTile);
    }

    public void setFishAnimationFourDirection(double SouthLimit, double NorthLimit, double EastLimit, double WestLimit) {
        this.fishX = WestLimit;
        this.fishY = NorthLimit;
        
        final Animation fishAnimation = new SpriteAnimation(
                fishImage,
                Duration.millis(1500),
                8, 8,
                0, 0,
                26, 28);
        fishAnimation.setCycleCount(Animation.INDEFINITE);
        fishAnimation.play();  

        AnimationTimer fishTimer = new AnimationTimer() {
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
        //Fix fish animation
        FadeTransition fishFix = new FadeTransition(Duration.millis(150), fishImage);
        fishFix.setFromValue(0.0);
        fishFix.setToValue(0.0);
        fishFix.play();
        FadeTransition fishFadeIn = new FadeTransition(Duration.millis(1000), fishImage);
        fishFadeIn.setFromValue(0.0);
        fishFadeIn.setToValue(1.0);
        fishFadeIn.setDelay(Duration.millis(150));
        fishFadeIn.play();
    }
    
    public void setFishAnimationNoMove(double translateX, double tranlasteY ) {
        final Animation fishStaticAnimation = new SpriteAnimation(
                fishImage,
                Duration.millis(1500),
                8, 8,
                0, 0,
                26, 26);
        fishStaticAnimation.setCycleCount(Animation.INDEFINITE);
        fishStaticAnimation.play(); 
        fishImage.setTranslateX(translateX);
        fishImage.setTranslateY(tranlasteY);
        fishImage.setRotate(270);
        FadeTransition fishStaticFadeIn = new FadeTransition(Duration.millis(3000), fishImage);
        fishStaticFadeIn.setFromValue(0.0);
        fishStaticFadeIn.setToValue(1.0);
        fishStaticFadeIn.setCycleCount(Animation.INDEFINITE);
        fishStaticFadeIn.setAutoReverse(true);
        fishStaticFadeIn.play();
    }
    
    public void addFishImageToPane (StackPane root) {
        root.getChildren().add(fishImage);
    }

}
