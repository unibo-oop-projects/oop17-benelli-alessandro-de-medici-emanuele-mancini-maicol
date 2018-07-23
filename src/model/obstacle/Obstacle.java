package model.obstacle;

import java.awt.Point;
import java.util.HashMap;
import java.util.Map;
import javafx.geometry.VPos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import utilities.Utilities;

public class Obstacle {

    private static final Obstacle SINGLETON = new Obstacle();
    private final Map<Point, ImageView> obstaclePositions;
    
    public Obstacle() {
        this.obstaclePositions = new HashMap<Point, ImageView>();
    }

    public void addObstacleToGrid(final String filePath, final double width, final double height, final int col,
            final int row, final GridPane grid) {
        final ImageView setImage = new ImageView(new Image(filePath));
        setImage.setFitWidth((double) Utilities.W / width);
        setImage.setFitHeight((double) Utilities.H / height);
        GridPane.setValignment(setImage, VPos.BOTTOM);
        grid.add(setImage, col, row);
        this.obstaclePositions.put(new Point(col, row), setImage);
    }

    public Map<Point, ImageView> getObstaclePositions() {
        return this.obstaclePositions;
    }

    public void clearObstaclePositions() {
        this.obstaclePositions.clear();
    }

    public static Obstacle get() {
        return SINGLETON;
    }
}
