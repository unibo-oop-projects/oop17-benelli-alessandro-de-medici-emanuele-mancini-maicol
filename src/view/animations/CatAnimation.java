package view.animations;

import javafx.animation.Animation;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import utilities.Utilities;

public class CatAnimation {
    private final ImageView catImage;

    public CatAnimation(final int wTile, final int hTile, final double translateX, final double translateY,
            final String string) {
        catImage = new ImageView(new Image(string));
        setCatImageDimension(wTile, hTile);
        setCatAnimationNoMove(translateX, translateY);
    }

    private void setCatImageDimension(final int wTile, final int hTile) {
        catImage.setFitWidth((double) Utilities.W / (wTile));
        catImage.setFitHeight((double) Utilities.H / (hTile));
    }

    private void setCatAnimationNoMove(final double translateX, final double translateY) {
        Animation catAnim = new SpriteAnimation(catImage, Duration.millis(1), 0, 3, 3, 0, 0, 32, 32);
        catAnim.play();
        catAnim = new SpriteAnimation(catImage, Duration.millis(2500), Animation.INDEFINITE, 3, 3, 0, 0, 32, 32);
        catAnim.play();
        catAnim.setAutoReverse(true);
        catImage.setTranslateX(translateX);
        catImage.setTranslateY(translateY);
    }

    public void addCatImageToPane(final Pane root) {
        root.getChildren().add(catImage);
    }
}