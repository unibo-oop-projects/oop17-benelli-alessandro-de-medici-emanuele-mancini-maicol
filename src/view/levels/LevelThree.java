package view.levels;

import model.level.Level;
import view.PlayerGraphic;
import view.Score;

public class LevelThree extends Level {

    private static final LevelThree SINGLETON = new LevelThree();
    private final String obstacleBarrelPath;

    public LevelThree() {
        super();

        obstacleBarrelPath = "file:res/obstacles/obstacleBarrel.png";

        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelThreeMusic.mp3");
        playMusic();

        setMapBounds(5, 15, 8, 11);
        setCharStartFinish(10, 14, 10, 5);

        setBackground("file:res/levelThree/levelThree.png");
        setTilePath("file:res/images/touchTile3.png");

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 7, 11);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 13, 11);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 10, 9);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 13, 9);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 14, 9);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 9, 8);

        setPlayableMap();

        root.getChildren().add(background);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelThree() {
        playMusic();

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 7, 11);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 13, 11);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 10, 9);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 13, 9);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 14, 9);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 9, 8);

        Score.get().startScore();
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }

    public static LevelThree get() {
        return SINGLETON;
    }
}