package view.levels;

import controller.SoundManager;
import model.level.Level;
import utilities.Utilities;
import view.PlayerGraphic;
import view.Score;
import view.animations.MovingDownAnimation;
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
        final OneDirectionAnimation movingWaterFlowers = new OneDirectionAnimation("file:res/images/waterFlowers.png",
                21, 21, Utilities.W / 3.5, Utilities.H / 1.15, 0, 80000000);
        final MovingDownAnimation movingLeafOrange1 = new MovingDownAnimation(21, 21, Utilities.W / 5.5,
                Utilities.H / 4, 3000, 120, "file:res/images/leafOrange.png");
        final MovingDownAnimation movingLeafOrange2 = new MovingDownAnimation(21, 21, Utilities.W / 1.2,
                Utilities.H / 8, 4000, 120, "file:res/images/leafOrange.png");
        final MovingDownAnimation movingLeafOrange3 = new MovingDownAnimation(21, 21, Utilities.W / 1.15,
                Utilities.H / 1.4, 4500, 120, "file:res/images/leafOrange.png");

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
        movingWaterFlowers.addOneDirectionImageToPane(root);
        movingLeafOrange1.addMovingDownImageToPane(root);
        movingLeafOrange2.addMovingDownImageToPane(root);
        movingLeafOrange3.addMovingDownImageToPane(root);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelTwo() {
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
    
    public void restartMusic() {
        SoundManager.get().startMusic("res/songs/levelTwoMusic.mp3", 1);
    }

    public static LevelTwo get() {
        return SINGLETON;
    }
}