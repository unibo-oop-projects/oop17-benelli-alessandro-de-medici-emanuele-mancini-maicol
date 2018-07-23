package view.levels;

import controller.Score;
import model.level.Level;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.PlayerGraphic;
import view.animations.FishAnimation;
import view.animations.MovingDownAnimation;

public class LevelThree extends Level {

    private static final LevelThree SINGLETON = new LevelThree();
    private final String obstacleBinPath;
    private final String obstacleBushPath;
    private final String obstacleBranchPath;

    public LevelThree() {
        super();

        final String snowBallPath = "/images/snowBall.png";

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

        this.obstacleBinPath = "/obstacles/obstacleBinSnow.png";
        this.obstacleBushPath = "/obstacles/obstacleBushSnow.png";
        this.obstacleBranchPath = "/obstacles/obstacleBranchSnow.png";

        this.setMapBounds(5, 15, 8, 11);
        this.setCharStartFinish(10, 13, 10, 6);

        this.setBackground("/levelThree/levelThree.png");
        this.setTilePath("/images/touchTile3.png");

        PlayerGraphic.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 7, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 13, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 10, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 13, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 14, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBinPath, 21, 11.5, 9, 8, this.getGrid());

        this.setPlayableMap();

        this.root.getChildren().add(this.background);
        noMovingFish.addFishImageToPane(this.root);
        this.root.getChildren().add(this.getGrid());
        snowBall1.addMovingDownImageToPane(this.root);
        snowBall2.addMovingDownImageToPane(this.root);
        snowBall3.addMovingDownImageToPane(this.root);
        snowBall4.addMovingDownImageToPane(this.root);
        snowBall5.addMovingDownImageToPane(this.root);
        snowBall6.addMovingDownImageToPane(this.root);
        snowBall7.addMovingDownImageToPane(this.root);
        snowBall8.addMovingDownImageToPane(this.root);
        snowBall9.addMovingDownImageToPane(this.root);
        snowBall10.addMovingDownImageToPane(this.root);
        snowBall11.addMovingDownImageToPane(this.root);
        snowBall12.addMovingDownImageToPane(this.root);
        snowBall13.addMovingDownImageToPane(this.root);
        snowBall14.addMovingDownImageToPane(this.root);
        snowBall15.addMovingDownImageToPane(this.root);
        snowBall16.addMovingDownImageToPane(this.root);
        snowBall17.addMovingDownImageToPane(this.root);
        snowBall18.addMovingDownImageToPane(this.root);
        snowBall19.addMovingDownImageToPane(this.root);
        snowBall20.addMovingDownImageToPane(this.root);
        Score.get().addScoreToPane(this.root);

        this.inputEvent();
    }

    public void resetLevelThree() {
        PlayerGraphic.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 7, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 13, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 10, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 13, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 14, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBinPath, 21, 11.5, 9, 8, this.getGrid());

        Score.get().addScoreToPane(this.root);

        this.root.getChildren().add(this.getGrid());
    }

    public static LevelThree get() {
        return SINGLETON;
    }
}