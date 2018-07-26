package view.animations;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import utilities.Utilities;

/**
 * Class that manages common methods for animations.
 *
 */
public class GeneralAnimationImpl implements GeneralAnimation {
    private double x;
    private double y;
    private final ImageView image;
    private int directionImage;

    /**
     * Constructor that selects the image's path.
     * 
     * @param path
     *            of the image
     */
    public GeneralAnimationImpl(final String path) {
        this.image = new ImageView(new Image(path));
    }

    public void setImageDimension(final double wTile, final double hTile) {
        this.getImage().setFitWidth((double) Utilities.W / (wTile));
        this.getImage().setFitHeight((double) Utilities.H / (hTile));
    }

    public void addImageToPane(final Pane root) {
        root.getChildren().add(this.getImage());
    }

    public double getX() {
        return x;
    }

    public void setX(final double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(final double y) {
        this.y = y;
    }

    public int getDirectionImage() {
        return directionImage;
    }

    public void setDirectionImage(final int directionImage) {
        this.directionImage = directionImage;
    }

    public ImageView getImage() {
        return image;
    }
}
