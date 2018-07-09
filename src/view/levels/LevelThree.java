package view.levels;

import controller.SoundManager;
import model.level.Level;
import utilities.Utilities;
import view.PlayerGraphic;
import view.Score;
import view.animations.FishAnimation;
import view.animations.MovingDownAnimation;

public class LevelThree extends Level {

    private static final LevelThree SINGLETON = new LevelThree();
    private final String obstacleBinPath;
    private final String obstacleBushPath;
    private final String obstacleBranchPath;

    public LevelThree() {
        super();

        final String snowBallPath = "file:res/images/snowBall.png";
        obstacleBinPath = "file:res/obstacles/obstacleBinSnow.png";
        obstacleBushPath = "file:res/obstacles/obstacleBushSnow.png";
        obstacleBranchPath = "file:res/obstacles/obstacleBranchSnow.png";

        final FishAnimation noMovingFish = new FishAnimation(30, 30, Utilities.W / 3.5, Utilities.H / 3.5);
        final MovingDownAnimation snowBall1 = new MovingDownAnimation(28, 28, 1000, 0, snowBallPath);
        final MovingDownAnimation snowBall2 = new MovingDownAnimation(28, 28, 1050, 0, snowBallPath);
        final MovingDownAnimation snowBall3 = new MovingDownAnimation(28, 28, 1100, 0, snowBallPath);
        final MovingDownAnimation snowBall4 = new MovingDownAnimation(28, 28, 1150, 0, snowBallPath);
        final MovingDownAnimation snowBall5 = new MovingDownAnimation(28, 28, 1200, 0, snowBallPath);
        final MovingDownAnimation snowBall6 = new MovingDownAnimation(28, 28, 1250, 0, snowBallPath);
        final MovingDownAnimation snowBall7 = new MovingDownAnimation(28, 28, 1300, 0, snowBallPath);
        final MovingDownAnimation snowBall8 = new MovingDownAnimation(28, 28, 1350, 0, snowBallPath);
        final MovingDownAnimation snowBall9 = new MovingDownAnimation(28, 28, 1400, 0, snowBallPath);
        final MovingDownAnimation snowBall10 = new MovingDownAnimation(28, 28, 1450, 0, snowBallPath);
        final MovingDownAnimation snowBall11 = new MovingDownAnimation(28, 28, 1500, 0, snowBallPath);
        final MovingDownAnimation snowBall12 = new MovingDownAnimation(28, 28, 1550, 0, snowBallPath);
        final MovingDownAnimation snowBall13 = new MovingDownAnimation(28, 28, 1600, 0, snowBallPath);
        final MovingDownAnimation snowBall14 = new MovingDownAnimation(28, 28, 1650, 0, snowBallPath);
        final MovingDownAnimation snowBall15 = new MovingDownAnimation(28, 28, 1700, 0, snowBallPath);
        final MovingDownAnimation snowBall16 = new MovingDownAnimation(28, 28, 1750, 0, snowBallPath);
        final MovingDownAnimation snowBall17 = new MovingDownAnimation(28, 28, 1800, 0, snowBallPath);
        final MovingDownAnimation snowBall18 = new MovingDownAnimation(28, 28, 1850, 0, snowBallPath);
        final MovingDownAnimation snowBall19 = new MovingDownAnimation(28, 28, 1900, 0, snowBallPath);
        final MovingDownAnimation snowBall20 = new MovingDownAnimation(28, 28, 1950, 0, snowBallPath);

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
        snowBall1.addMovingDownImageToPane(root);
        snowBall2.addMovingDownImageToPane(root);
        snowBall3.addMovingDownImageToPane(root);
        snowBall4.addMovingDownImageToPane(root);
        snowBall5.addMovingDownImageToPane(root);
        snowBall6.addMovingDownImageToPane(root);
        snowBall7.addMovingDownImageToPane(root);
        snowBall8.addMovingDownImageToPane(root);
        snowBall9.addMovingDownImageToPane(root);
        snowBall10.addMovingDownImageToPane(root);
        snowBall11.addMovingDownImageToPane(root);
        snowBall12.addMovingDownImageToPane(root);
        snowBall13.addMovingDownImageToPane(root);
        snowBall14.addMovingDownImageToPane(root);
        snowBall15.addMovingDownImageToPane(root);
        snowBall16.addMovingDownImageToPane(root);
        snowBall17.addMovingDownImageToPane(root);
        snowBall18.addMovingDownImageToPane(root);
        snowBall19.addMovingDownImageToPane(root);
        snowBall20.addMovingDownImageToPane(root);

        inputEvent();
    }

    public void resetLevelThree() {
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
    
    public void restartMusic() {
        SoundManager.get().startMusic("res/songs/levelThreeMusic.mp3", 1);
    }

    public static LevelThree get() {
        return SINGLETON;
    }
}