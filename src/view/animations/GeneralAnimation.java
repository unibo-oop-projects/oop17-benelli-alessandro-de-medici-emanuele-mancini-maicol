package view.animations;

import javafx.scene.layout.Pane;

public interface GeneralAnimation {

    void setImageDimension(final double wTile, final double hTile);
    
    void addImageToPane(final Pane root);
}
