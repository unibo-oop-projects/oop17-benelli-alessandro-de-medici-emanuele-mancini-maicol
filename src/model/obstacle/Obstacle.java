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

    private static final Obstacle SINGLETON = new Obstacle();
    private static Map<Point, ImageView> obstaclePositions = new HashMap<Point, ImageView>();

    public void addObstacleToGrid(final String filePath, final double width, final double height, final int col,
            final int row) {
        final ImageView setImage = new ImageView(new Image(filePath));
        setImage.setFitWidth((double) Utilities.W / width);
        setImage.setFitHeight((double) Utilities.H / height);
        GridPane.setValignment(setImage, VPos.BOTTOM);
        Level.get().getGrid().add(setImage, col, row);
        obstaclePositions.put(new Point(col, row), setImage);
    }

    public Map<Point, ImageView> getObstaclePositions() {
        return obstaclePositions;
    }

    public void clearObstaclePositions() {
        obstaclePositions.clear();
    }

    public static Obstacle get() {
        return SINGLETON;
    }
}
