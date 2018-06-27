package view.animations;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import utilities.Utilities;

public class OneDirectionAnimation {

    private int directionimage;
    private long lastUpdate;
    private double imageX;
    private double imageY;
    private final ImageView setImage;

    // Set image
    public OneDirectionAnimation(final String filePath, final double wTile, final double hTile, final double translateX,
            final double translateY, final double rotateAngle, final double animationSpeed) {
        this.setImage = new ImageView(new Image(filePath));
        directionimage = 0;
        lastUpdate = 0;
        setOneDirectionImageDimension(wTile, hTile);
        setOneDirectionAnimation(translateX, translateY, rotateAngle, animationSpeed);
    }

    // Set dimensions
    private void setOneDirectionImageDimension(final double wTile, final double hTile) {
        setImage.setFitWidth(Utilities.W / wTile);
        setImage.setFitHeight(Utilities.H / hTile);
    }

    // Animation
    private void setOneDirectionAnimation(final double translateX, final double translateY, final double rotateAngle,
            final double animationSpeed) {
        this.imageX = translateX;
        this.imageY = translateY;
        setImage.setTranslateX(translateX);
        setImage.setTranslateY(translateY);
        setImage.setRotate(rotateAngle);
        final AnimationTimer image = new AnimationTimer() {
            @Override
            public void handle(final long now) {
                if (now - lastUpdate >= animationSpeed) {

                    if (directionimage == 0) {
                        imageX += 0.1;
                        setImage.setTranslateX(imageX);
                        setImage.setTranslateY(imageY);
                        lastUpdate = now;
                        if (imageX >= (int) (translateX + 5)) {
                            directionimage = 1;
                        }

                    } else if (directionimage == 1) {
                        imageX -= 0.1;
                        setImage.setTranslateX(imageX);
                        setImage.setTranslateY(imageY);
                        lastUpdate = now;
                        if (imageX <= (int) (translateX - 5)) {
                            directionimage = 0;
                        }
                    }
                }
            }
        };
        image.start();
    }

    public void addOneDirectionImageToPane(final Pane root) {
        root.getChildren().add(setImage);
    }
}
