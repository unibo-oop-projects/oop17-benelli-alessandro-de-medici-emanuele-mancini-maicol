package model.obstacle;

import java.awt.Point;
import java.util.HashMap;
import java.util.Map;
import javafx.geometry.VPos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import model.level.Level;
import utilities.Utilities;

public class Obstacle {

    private static final Obstacle obstacle = new Obstacle();
    private static Map<Point, ImageView> obstaclePositions = new HashMap<Point, ImageView>();
    private ImageView setImage;

    // Set dimensions
    private void setObstacleDimensions(final double WTile, final double HTile) {
        this.setImage.setFitWidth((double) Utilities.W / WTile);
        this.setImage.setFitHeight((double) Utilities.H / HTile);
    }

    public void addObstacleToGrid(final String filePath, final double width, final double height, final int col,
            final int row) {
        this.setImage = new ImageView(new Image(filePath));
        setObstacleDimensions(width, height);
        GridPane.setValignment(this.setImage, VPos.BOTTOM);
        Level.get().getGrid().add(this.setImage, col, row);
        obstaclePositions.put(new Point(col, row), this.setImage);
    }

    public Map<Point, ImageView> getObstaclePositions() {
        return obstaclePositions;
    }

    public void clearObstaclePositions() {
        obstaclePositions.clear();
    }

    public static Obstacle get() {
        return obstacle;
    }
}
