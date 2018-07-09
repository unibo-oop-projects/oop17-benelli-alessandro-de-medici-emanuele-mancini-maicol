package view.levels;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import model.level.Level;
import view.PlayerGraphic;
import view.Score;

public class LevelFour extends Level {

    private static final LevelFour SINGLETON = new LevelFour();
    private final String obstacleOrangeBlueBallsPath;
    private final String obstacleRedYellowBallsPath;
    private final String obstacleWhiteBlackBallsPath;

    public LevelFour() {
        super();
        
        obstacleOrangeBlueBallsPath = "file:res/obstacles/obstacleOrangeBlueBalls.png";
        obstacleRedYellowBallsPath = "file:res/obstacles/obstacleRedYellowBalls.png";
        obstacleWhiteBlackBallsPath = "file:res/obstacles/obstacleWhiteBlackBalls.png";

        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelFourMusic.mp3");
        playMusic();

        setMapBounds(5, 15, 11, 15);
        setCharStartFinish(10, 15, 10, 9);

        setBackground("file:res/levelFour/levelFour.png");
        setTilePath("file:res/images/touchTile4.png");

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 7, 14);
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 14, 14);
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 9, 13);
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 12, 13);
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 6, 12);
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 15, 12);
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 11, 11);
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 15, 11);

        setPlayableMap();

        root.getChildren().add(background);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelFour() {
        playMusic();

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 7, 14);
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 14, 14);
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 9, 13);
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 12, 13);
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 6, 12);
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 15, 12);
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 11, 11);
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 15, 11);

        Score.get().startScore();
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }

    public static LevelFour get() {
        return SINGLETON;
    }
}