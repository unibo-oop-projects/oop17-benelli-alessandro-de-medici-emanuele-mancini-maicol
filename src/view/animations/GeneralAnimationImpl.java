package view.animations;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import utilities.Utilities;

public class GeneralAnimationImpl implements GeneralAnimation {
    protected double x;
    protected double y;
    protected ImageView image;
    protected int directionImage;
    
    public GeneralAnimationImpl(final String path) {
        this.image = new ImageView(new Image(path));
    }

    public void setImageDimension(final double wTile, final double hTile) {
        this.image.setFitWidth((double) Utilities.W / (wTile));
        this.image.setFitHeight((double) Utilities.H / (hTile));
    }
    
    public void addImageToPane(final Pane root) {
        root.getChildren().add(this.image);
    }
}
