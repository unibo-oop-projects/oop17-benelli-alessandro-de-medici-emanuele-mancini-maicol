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

public class Level {
    protected AnchorPane root;
    private static GridPane grid;
    protected Scene gameScene;
    protected ImageView background;
    protected String stepSoundPath;
    protected SoundManager levelMusic = new SoundManager();
    protected SoundManager levelStepSound = new SoundManager();
    protected String musicPath;
    protected static Obstacle obstacle = new Obstacle();
    protected int mapBoundMinX;
    protected int mapBoundMaxX;
    protected int mapBoundMinY;
    protected int mapBoundMaxY;
    protected int charStartCol;
    protected int charStartRow;
    public int charFinishCol;
    public int charFinishRow;
    private static List<Point> playableMap = new ArrayList<Point>();
    private static Point endPosition;

    public void setGame() {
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
    
    // Root
    public void setRoot() {
        this.root = new AnchorPane();

        AnchorPane.setLeftAnchor(grid, 0.0);
        AnchorPane.setRightAnchor(grid, 0.0);
        AnchorPane.setTopAnchor(grid, 0.0);
        AnchorPane.setBottomAnchor(grid, 0.0);
    }

    public AnchorPane getRoot() {
        return this.root;
    }
    
    // Scene
    public void setGameScene() {
        this.gameScene = new Scene(this.root);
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

    public static GridPane getGrid() {
        return grid;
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
    }
    
    public void modifyPlayableMap() {
        playableMap.removeAll(Obstacle.getObstaclePositions().keySet());
    }
    
    public static List<Point> getPlayableMap() {
        return playableMap;
    }
    
    public static void clearPlayableMap() {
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
    
    public static Point getEndPosition() {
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

    public String getStepSoundPath() {
        return this.stepSoundPath;
    }

    public SoundManager getLevelStepSound() {
        return this.levelStepSound;
    }

    public void setMusicPath(String musicPath) {
        this.musicPath = musicPath;
    }

    public String getMusicPath() {
        return this.musicPath;
    }

    public void playMusic() {
        // Background music
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                levelMusic.startMusic(getMusicPath());
            }
        });
        thread.start();
    }
    
    // Input
    protected void inputEvent() {
        getGameScene().setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                getLevelStepSound().stopEffect();
                PlayerInput.keyPressed(event);
                getLevelStepSound().startEffect(getStepSoundPath());
            }
        });

        getGameScene().setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                PlayerInput.keyReleased(event);
            }
        });
    }
}
