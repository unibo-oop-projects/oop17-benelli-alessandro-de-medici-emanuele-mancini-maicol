package model.level;

import java.awt.Point;
import java.util.List;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;

public interface Level {
    void resetGrid();

    Scene getGameScene();

    GridPane getGrid();

    String getTilePath();

    String getBackgroundPath();

    List<Point> getPlayableMap();

    void printPlayableMap();

    Point getEndPosition();

    int getMapBoundMaxX();

    int getMapBoundMinX();

    int getMapBoundMaxY();

    int getMapBoundMinY();

    int getCharStartCol();

    int getCharStartRow();

    int getCharFinishCol();

    int getCharFinishRow();

    String getStepSoundPath();

    void setStepSoundPath(final String stepSoundPath);

    void setMusicPath(final String musicPath);

    void playMusic();
}
