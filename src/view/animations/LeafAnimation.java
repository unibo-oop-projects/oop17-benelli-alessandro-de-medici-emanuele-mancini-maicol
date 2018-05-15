package view.animations;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import utilities.Utilities;

public class LeafAnimation {
    
    private int directionLeaf = 0;
    private long lastUpdate = 0 ;
    private double leafX;
    private double leafY;
    ImageView leafImage;
    
    public LeafAnimation(String filePath) {
        this.leafImage = new ImageView(new Image(filePath));
    }

    public void setLeafImageDimension(int WTile, int HTile) {
        leafImage.setFitWidth(Utilities.W/WTile);
        leafImage.setFitHeight(Utilities.H/HTile);
    }
    
    public void setLeafAnimation (double translateX, double translateY) {
        this.leafX = translateX;
        this.leafY = translateY;
        leafImage.setTranslateX(translateX);
        leafImage.setTranslateY(translateY);
        leafImage.setRotate(215);
        AnimationTimer leaf = new AnimationTimer() {
        @Override
            public void handle(long now) {
                if (now - lastUpdate >= 50000000) {
                    
                    if (directionLeaf == 0) {
                        leafX += 0.1;
                        leafImage.setTranslateX(leafX);
                        leafImage.setTranslateY(leafY);
                        lastUpdate = now ;
                        if (leafX >= (int) (translateX + 5)) {
                            directionLeaf = 1;
                        }
                        
                    } else if (directionLeaf == 1) {
                        leafX -= 0.1;
                        leafImage.setTranslateX(leafX);
                        leafImage.setTranslateY(leafY);
                        lastUpdate = now ;
                        if (leafX <= (int) (translateX - 5)) {
                            directionLeaf = 0;
                        }
                    }
                
                }
                  
            }
        };
        leaf.start();
    }
    
    public void addLeafImageToPane (StackPane root) {
        root.getChildren().add(leafImage);
    }

}
