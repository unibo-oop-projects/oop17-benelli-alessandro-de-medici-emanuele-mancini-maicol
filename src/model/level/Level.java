package model.level;

import java.awt.Point;
import java.util.List;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;

public interface Level {
    public void resetGrid();

    public Scene getGameScene();

    public GridPane getGrid();

    public String getTilePath();

    public String getBackgroundPath();

    public List<Point> getPlayableMap();

    public void printPlayableMap();

    public Point getEndPosition();

    public int getMapBoundMaxX();

    public int getMapBoundMinX();

    public int getMapBoundMaxY();

    public int getMapBoundMinY();

    public int getCharStartCol();

    public int getCharStartRow();

    public int getCharFinishCol();

    public int getCharFinishRow();

    public String getStepSoundPath();

    public void setStepSoundPath(final String stepSoundPath);

    public void setMusicPath(final String musicPath);

    public void playMusic();
}
