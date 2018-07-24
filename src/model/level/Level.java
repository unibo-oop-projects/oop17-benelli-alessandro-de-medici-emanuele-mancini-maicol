package model.level;

import java.awt.Point;
import java.util.List;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;

/**
 * LevelImpl interface.
 *
 */
public interface Level {
    /**
     * Getter of level's root.
     * 
     * @return level's root
     */
    AnchorPane getRoot();

    /**
     * Getter of level's scene.
     * 
     * @return level's scene
     */
    Scene getGameScene();

    /**
     * Getter of level's grid.
     * 
     * @return level's grid
     */
    GridPane getGrid();

    /**
     * Clears level's grid and removes it and the score from the root.
     */
    void resetGrid();

    /**
     * Getter of level's tilePath.
     * 
     * @return level's tilePath
     */
    String getTilePath();

    /**
     * Getter of level's background.
     * 
     * @return level's background
     */
    ImageView getBackground();

    /**
     * Getter of level's background's path.
     * 
     * @return level's background's path
     */
    String getBackgroundPath();

    /**
     * Getter of level's playable map.
     * 
     * @return level's playable map
     */
    List<Point> getPlayableMap();

    /**
     * Prints the playable map's values.
     */
    void printPlayableMap();

    /**
     * Getter of level's ending position.
     * 
     * @return level's ending position.
     */
    Point getEndPosition();

    /**
     * Getter of level's maximum value of the x coordinate.
     * 
     * @return level's maximum value of the x coordinate
     */
    int getMapBoundMaxX();

    /**
     * Getter of level's minimum value of the x coordinate.
     * 
     * @return level's minimum value of the x coordinate
     */
    int getMapBoundMinX();

    /**
     * Getter of level's maximum value of the y coordinate.
     * 
     * @return level's maximum value of the y coordinate
     */
    int getMapBoundMaxY();

    /**
     * Getter of level's minimum value of the y coordinate.
     * 
     * @return minimum value of the y coordinate
     */
    int getMapBoundMinY();

    /**
     * Getter of level's starting column.
     * 
     * @return level's starting column
     */
    int getCharStartCol();

    /**
     * Getter of level's starting column.
     * 
     * @return level's starting column
     */
    int getCharStartRow();

    /**
     * Getter of level's ending column.
     * 
     * @return level's ending column
     */
    int getCharFinishCol();

    /**
     * Getter of level's ending row.
     * 
     * @return ending row
     */
    int getCharFinishRow();

    /**
     * Getter of level's step sound's path.
     * 
     * @return level's step sound's path
     */
    String getStepSoundPath();

    /**
     * Sets level's step sound's path.
     * 
     * @param stepSoundPath path of step sound
     */
    void setStepSoundPath(String stepSoundPath);

    /**
     * Sets level's music's path.
     * 
     * @param musicPath path of music
     */
    void setMusicPath(String musicPath);

    /**
     * Starts the music.
     */
    void playMusic();
}
