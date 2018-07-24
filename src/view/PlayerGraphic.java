package view;

import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

public interface PlayerGraphic {

    void charUp(final double duration);
    
    void charDown(final double duration);
    
    void charLeft(final double duration);
    
    void charRight(final double duration);
    
    void playerSetup(final int column, final int row, final GridPane grid);
    
    void stopAnimation();
    
    ImageView getCharFrames();
}
