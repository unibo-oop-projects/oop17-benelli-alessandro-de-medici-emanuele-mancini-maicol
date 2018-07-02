package view.levels;

import javafx.scene.layout.GridPane;
import model.level.Level;
import utilities.Utilities;
import view.PlayerGraphic;
import view.Score;
import view.animations.OneDirectionAnimation;

public class LevelTwo extends Level {

    private static final LevelTwo SINGLETON = new LevelTwo();
    private final String obstacleFlowersPath;
    private final String obstacleBushPath;
    private final String obstacleBranchPath;

    public LevelTwo() {
        super();

        final OneDirectionAnimation movingShip = new OneDirectionAnimation("file:res/images/ship.png", 3.5, 3.5,
                Utilities.W / 2.4, Utilities.H / 1.4, 0, 20000000);

        obstacleFlowersPath = "file:res/obstacles/obstacleFlowers.png";
        obstacleBushPath = "file:res/obstacles/obstacleBush.png";
        obstacleBranchPath = "file:res/obstacles/obstacleBranch.png";

        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelTwoMusic.mp3");
        playMusic();

        setMapBounds(6, 14, 8, 11);
        setCharStartFinish(10, 13, 10, 6);

        setBackground("file:res/levelTwo/levelTwo.png");
        setTilePath("file:res/images/touchTile2.png");

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleFlowersPath, 21, 21, 6, 8);
        obstacle.addObstacleToGrid(obstacleFlowersPath, 21, 21, 7, 10);
        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 9, 10);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 9, 11);
        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 12, 9);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 12, 10);

        setPlayableMap();

        root.getChildren().add(background);
        movingShip.addOneDirectionImageToPane(root);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelTwo() {
        playMusic();

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleFlowersPath, 21, 21, 6, 8);
        obstacle.addObstacleToGrid(obstacleFlowersPath, 21, 21, 7, 10);
        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 9, 10);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 9, 11);
        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 12, 9);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 12, 10);

        Score.get().startScore();
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }

    public static LevelTwo get() {
        return SINGLETON;
    }
}