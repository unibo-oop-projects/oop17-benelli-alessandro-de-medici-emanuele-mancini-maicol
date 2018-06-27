package model.level;

import controller.player.PlayerInput;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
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
import utilities.Utilities;
import view.Score;

public class Level {
    protected AnchorPane root;
    public static GridPane grid;
    protected Scene gameScene;
    protected ImageView background;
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
    private List<Point> playableMap = new ArrayList<Point>();
    private Point endPosition;
    
    public Level() {
        this.root = new AnchorPane();
        this.gameScene = new Scene(this.root);
        grid = new GridPane();
        setGrid(21, 21);
        setGridVisible(false);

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
    public void setGrid(int numRow, int numCol) {
        for (int i = 0; i < numRow; i++) {
            RowConstraints row = new RowConstraints();
            row.setPercentHeight((double) 100 / numRow);
            grid.getRowConstraints().add(row);
        }

        for (int i = 0; i < numCol; i++) {
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth((double) 100 / numCol);
            grid.getColumnConstraints().add(column);
        }
    }

    public void setGridVisible(boolean bool) {
        grid.setGridLinesVisible(bool);
    }

    public GridPane getGrid() {
        return grid;
    }

    // Tile
    public void setTilePath(String tilePath) {
        this.tilePath = tilePath;
    }
    
    public String getTilePath() {
        return this.tilePath;
    }
    
    // Background
    public void setBackground(String backgroundPath) {
        this.background = new ImageView(new Image(backgroundPath));

        this.background.fitWidthProperty().bind(this.root.widthProperty());
        this.background.fitHeightProperty().bind(this.root.heightProperty());
        this.background.preserveRatioProperty();
    }

    // Map
    public void setMapBounds(int mapBoundMinX, int mapBoundMaxX, int mapBoundMinY, int mapBoundMaxY) {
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
    public void setCharStartFinish(int charStartCol, int charStartRow, int charFinishCol, int charFinishRow) {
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
    public void setStepSoundPath(String stepSoundPath) {
        this.stepSoundPath = stepSoundPath;
    }

    public void setMusicPath(String musicPath) {
        this.musicPath = musicPath;
    }

    public void playMusic() {
        SoundManager.get().startMusic(musicPath);
    }

    // Input
    protected void inputEvent() {
        getGameScene().setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                //SoundManager.get().stopEffect();
                PlayerInput.get().keyPressed(event);
                //SoundManager.get().startEffect(stepSoundPath);
            }
        });

        getGameScene().setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                PlayerInput.get().keyReleased(event);
            }
        });    
    }

}
