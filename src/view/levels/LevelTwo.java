package view.levels;

import controller.Score;
import model.level.Level;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.PlayerGraphic;
import view.animations.MovingDownAnimation;
import view.animations.OneDirectionAnimation;

public class LevelTwo extends Level {

    private static final LevelTwo SINGLETON = new LevelTwo();
    private final String obstacleFlowersPath;
    private final String obstacleBushPath;
    private final String obstacleBranchPath;

    public LevelTwo() {
        super();

        final OneDirectionAnimation movingShip = new OneDirectionAnimation("/images/ship.png", 3.5, 3.5,
                Utilities.W / 2.4, Utilities.H / 1.4, 0, 20000000);
        final OneDirectionAnimation movingWaterFlowers = new OneDirectionAnimation("/images/waterFlowers.png",
                21, 21, Utilities.W / 3.5, Utilities.H / 1.15, 0, 80000000);
        final MovingDownAnimation movingLeafOrange1 = new MovingDownAnimation(21, 21, Utilities.W / 5.5,
                Utilities.H / 4, 3000, 120, "/images/leafOrange.png");
        final MovingDownAnimation movingLeafOrange2 = new MovingDownAnimation(21, 21, Utilities.W / 1.2,
                Utilities.H / 8, 4000, 120, "/images/leafOrange.png");
        final MovingDownAnimation movingLeafOrange3 = new MovingDownAnimation(21, 21, Utilities.W / 1.15,
                Utilities.H / 1.4, 4500, 120, "/images/leafOrange.png");

        this.obstacleFlowersPath = "/obstacles/obstacleFlowers.png";
        this.obstacleBushPath = "/obstacles/obstacleBush.png";
        this.obstacleBranchPath = "/obstacles/obstacleBranch.png";

        this.setMapBounds(6, 14, 8, 11);
        this.setCharStartFinish(10, 13, 10, 6);

        this.setBackground("/levelTwo/levelTwo.png");
        this.setTilePath("/images/touchTile2.png");

        PlayerGraphic.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleFlowersPath, 21, 21, 6, 8, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleFlowersPath, 21, 21, 7, 10, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 9, 10, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 9, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 12, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 12, 10, this.getGrid());

        this.setPlayableMap();

        this.root.getChildren().add(this.background);
        movingShip.addOneDirectionImageToPane(this.root);
        movingWaterFlowers.addOneDirectionImageToPane(this.root);
        movingLeafOrange1.addMovingDownImageToPane(this.root);
        movingLeafOrange2.addMovingDownImageToPane(this.root);
        movingLeafOrange3.addMovingDownImageToPane(this.root);
        this.root.getChildren().add(this.getGrid());
        Score.get().addScoreToPane(this.root);

        this.inputEvent();
    }

    public void resetLevelTwo() {
        PlayerGraphic.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleFlowersPath, 21, 21, 6, 8, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleFlowersPath, 21, 21, 7, 10, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 9, 10, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 9, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBushPath, 21, 21, 12, 9, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBranchPath, 21, 21, 12, 10, this.getGrid());

        Score.get().addScoreToPane(this.root);

        this.root.getChildren().add(this.getGrid());
    }

    public static LevelTwo get() {
        return SINGLETON;
    }
}