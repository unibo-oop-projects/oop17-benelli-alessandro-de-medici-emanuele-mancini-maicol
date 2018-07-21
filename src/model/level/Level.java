package model.level;

import controller.player.PlayerInput;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import controller.Score;
import controller.SoundManager;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import model.obstacle.Obstacle;

public class Level {

    protected AnchorPane root;
    protected Scene gameScene;
    private final GridPane grid;
    protected ImageView background;
    private String backgroundPath;
    private String tilePath;
    protected String stepSoundPath;
    protected String musicPath;
    protected Obstacle obstacle = new Obstacle();
    private int mapBoundMinX;
    private int mapBoundMaxX;
    private int mapBoundMinY;
    private int mapBoundMaxY;
    private int charStartCol;
    private int charStartRow;
    private int charFinishCol;
    private int charFinishRow;
    private final List<Point> playableMap = new ArrayList<Point>();
    private Point endPosition;

    public Level() {
        this.root = new AnchorPane();
        this.gameScene = new Scene(this.root);
        grid = new GridPane();

        final int numRow = 21;
        final int numCol = 21;

        for (int i = 0; i < numRow; i++) {
            final RowConstraints row = new RowConstraints();
            row.setPercentHeight((double) 100 / numRow);
            grid.getRowConstraints().add(row);
        }

        for (int i = 0; i < numCol; i++) {
            final ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth((double) 100 / numCol);
            grid.getColumnConstraints().add(column);
        }

        grid.setGridLinesVisible(false);

        AnchorPane.setLeftAnchor(grid, 0.0);
        AnchorPane.setRightAnchor(grid, 0.0);
        AnchorPane.setTopAnchor(grid, 0.0);
        AnchorPane.setBottomAnchor(grid, 0.0);
    }

    public void resetGrid() {
        grid.getChildren().clear();
        root.getChildren().remove(grid);
        root.getChildren().remove(Score.get().getText());
    }

    public AnchorPane getRoot() {
        return this.root;
    }

    public Scene getGameScene() {
        return this.gameScene;
    }

    // Grid
    public GridPane getGrid() {
        return grid;
    }

    // Tile
    public void setTilePath(final String tilePath) {
        this.tilePath = tilePath;
    }

    public String getTilePath() {
        return this.tilePath;
    }

    // Background
    public void setBackground(final String backgroundPath) {
        this.backgroundPath = backgroundPath;
        this.background = new ImageView(new Image(this.backgroundPath));

        this.background.fitWidthProperty().bind(this.root.widthProperty());
        this.background.fitHeightProperty().bind(this.root.heightProperty());
        this.background.preserveRatioProperty();
    }
    
    public String getBackgroundPath() {
        return this.backgroundPath;
    }

    // Map
    public void setMapBounds(final int mapBoundMinX, final int mapBoundMaxX, final int mapBoundMinY,
            final int mapBoundMaxY) {
        this.mapBoundMinX = mapBoundMinX;
        this.mapBoundMaxX = mapBoundMaxX;
        this.mapBoundMinY = mapBoundMinY;
        this.mapBoundMaxY = mapBoundMaxY;
    }

    public void setPlayableMap() {
        for (int x = this.mapBoundMinX; x <= this.mapBoundMaxX; x++) {
            for (int y = this.mapBoundMinY; y <= this.mapBoundMaxY; y++) {
                playableMap.add(new Point(x, y));
            }
        }
        playableMap.removeAll(Obstacle.get().getObstaclePositions().keySet());
    }

    public List<Point> getPlayableMap() {
        return playableMap;
    }

    public void clearPlayableMap() {
        playableMap.clear();
    }

    public void printPlayableMap() {
        System.out.println(playableMap.toString());
    }

    // Bounds
    public void setCharStartFinish(final int charStartCol, final int charStartRow, final int charFinishCol,
            final int charFinishRow) {
        this.charStartCol = charStartCol;
        this.charStartRow = charStartRow;
        this.charFinishCol = charFinishCol;
        this.charFinishRow = charFinishRow;
        endPosition = new Point(this.charFinishCol, this.charFinishRow);
    }

    public Point getEndPosition() {
        return endPosition;
    }

    public int getMapBoundMaxX() {
        return this.mapBoundMaxX;
    }

    public int getMapBoundMinX() {
        return this.mapBoundMinX;
    }

    public int getMapBoundMaxY() {
        return this.mapBoundMaxY;
    }

    public int getMapBoundMinY() {
        return this.mapBoundMinY;
    }

    public int getCharStartCol() {
        return this.charStartCol;
    }

    public int getCharStartRow() {
        return this.charStartRow;
    }

    public int getCharFinishCol() {
        return this.charFinishCol;
    }

    public int getCharFinishRow() {
        return this.charFinishRow;
    }

    // Sounds
    public String getStepSoundPath() {
        return stepSoundPath;
    }

    public void setStepSoundPath(final String stepSoundPath) {
        this.stepSoundPath = stepSoundPath;
    }

    public void setMusicPath(final String musicPath) {
        this.musicPath = musicPath;
    }

    public void playMusic() {
        SoundManager.get().startMusic(musicPath, true);
    }

    // Input
    protected void inputEvent() {
        getGameScene().setOnKeyPressed(new EventHandler<KeyEvent>() {
            public void handle(final KeyEvent event) {
                PlayerInput.get().keyPressed(event);
            }
        });

        getGameScene().setOnKeyReleased(new EventHandler<KeyEvent>() {
            public void handle(final KeyEvent event) {
                PlayerInput.get().keyReleased(event);
            }
        });
    }
}
