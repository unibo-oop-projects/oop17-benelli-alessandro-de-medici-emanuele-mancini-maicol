package view.levels;

import model.level.Level;
import utilities.Utilities;
import view.PlayerGraphic;
import view.Score;
import view.animations.FishAnimation;

public class LevelThree extends Level {

    private static final LevelThree SINGLETON = new LevelThree();
    private final String obstacleBinPath;
    private final String obstacleBushPath;
    private final String obstacleBranchPath;

    public LevelThree() {
        super();
        
        final FishAnimation noMovingFish = new FishAnimation(30, 30, Utilities.W / 3.5, Utilities.H / 3.5);

        obstacleBinPath = "file:res/obstacles/obstacleBinSnow.png";
        obstacleBushPath = "file:res/obstacles/obstacleBushSnow.png";
        obstacleBranchPath = "file:res/obstacles/obstacleBranchSnow.png";

        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelThreeMusic.mp3");
        playMusic();

        setMapBounds(5, 15, 8, 11);
        setCharStartFinish(10, 14, 10, 6);

        setBackground("file:res/levelThree/levelThree.png");
        setTilePath("file:res/images/touchTile3.png");

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 7, 11);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 13, 11);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 10, 9);
        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 13, 9);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 14, 9);
        obstacle.addObstacleToGrid(obstacleBinPath, 21, 11.5, 9, 8);

        setPlayableMap();

        root.getChildren().add(background);
        noMovingFish.addFishImageToPane(root);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelThree() {
        playMusic();

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 7, 11);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 13, 11);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 10, 9);
        obstacle.addObstacleToGrid(obstacleBushPath, 21, 21, 13, 9);
        obstacle.addObstacleToGrid(obstacleBranchPath, 21, 21, 14, 9);
        obstacle.addObstacleToGrid(obstacleBinPath, 21, 11.5, 9, 8);

        Score.get().startScore();
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }

    public static LevelThree get() {
        return SINGLETON;
    }
}