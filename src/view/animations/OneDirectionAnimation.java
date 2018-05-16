package view.animations;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import utilities.Utilities;

public class OneDirectionAnimation {
    
    private int directionimage = 0;
    private long lastUpdate = 0 ;
    private double imageX;
    private double imageY;
    ImageView setImage;
    
    public OneDirectionAnimation(String filePath) {
        this.setImage = new ImageView(new Image(filePath));
    }

    public void setOneDirectionImageDimension(double WTile, double HTile) {
        setImage.setFitWidth(Utilities.W/WTile);
        setImage.setFitHeight(Utilities.H/HTile);
    }
    
    public void setOneDirectionAnimation (double translateX, double translateY, double rotateAngle, double animationSpeed) {
        this.imageX = translateX;
        this.imageY = translateY;
        setImage.setTranslateX(translateX);
        setImage.setTranslateY(translateY);
        setImage.setRotate(rotateAngle);
        AnimationTimer image = new AnimationTimer() {
        @Override
            public void handle(long now) {
                if (now - lastUpdate >= animationSpeed) {
                    
                    if (directionimage == 0) {
                        imageX += 0.1;
                        setImage.setTranslateX(imageX);
                        setImage.setTranslateY(imageY);
                        lastUpdate = now ;
                        if (imageX >= (int) (translateX + 5)) {
                            directionimage = 1;
                        }
                        
                    } else if (directionimage == 1) {
                        imageX -= 0.1;
                        setImage.setTranslateX(imageX);
                        setImage.setTranslateY(imageY);
                        lastUpdate = now ;
                        if (imageX <= (int) (translateX - 5)) {
                            directionimage = 0;
                        }
                    }
                
                }
                  
            }
        };
        image.start();
    }
    
    public void addOneDirectionImageToPane (Pane root) {
        root.getChildren().add(setImage);
    }
}
