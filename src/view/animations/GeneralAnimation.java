package view.animations;

import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * GeneralAnimationImpl interface.
 *
 */
public interface GeneralAnimation {

    /**
     * Sets width and height for animations.
     * 
     * @param wTile
     *            animation's width
     * @param hTile
     *            animation's height
     */
    void setImageDimension(double wTile, double hTile);

    /**
     * Adds animations to the chosen Pane.
     * 
     * @param root
     *            the chosen Pane
     */
    void addImageToPane(Pane root);

    /**
     * Getter of the x.
     * 
     * @return x, value of position on x axis of the animations
     */
    double getX();

    /**
     * Setter of the x.
     * 
     * @param x
     *            value of position on x axis of the animations
     */
    void setX(double x);

    /**
     * Getter of the y.
     * 
     * @return y, value of position on y axis of the animations
     */
    double getY();

    /**
     * Setter of the y.
     * 
     * @param y
     *            value of position on y axis of the animations
     */
    void setY(double y);

    /**
     * Getter of the directionImage.
     * 
     * @return directionImage, value from 0 to 3 that stands for north, east, south
     *         or west
     */
    int getDirectionImage();

    /**
     * Setter of the directionImage.
     * 
     * @param directionImage
     *            value from 0 to 3 that stands for north, east, south or west
     */

    void setDirectionImage(int directionImage);

    /**
     * Getter of the image.
     * 
     * @return the image
     */
    ImageView getImage();
}
