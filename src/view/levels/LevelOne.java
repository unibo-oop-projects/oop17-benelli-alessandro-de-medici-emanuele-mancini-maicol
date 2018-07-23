package view.levels;

import controller.Score;
import model.level.Level;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.PlayerGraphic;
import view.animations.FishAnimation;
import view.animations.OneDirectionAnimation;

public class LevelOne extends Level {

    private static final LevelOne SINGLETON = new LevelOne();
    private final String obstacleBarrelPath;

    public LevelOne() {
        super();

        final OneDirectionAnimation movingShip = new OneDirectionAnimation("/images/ship.png", 3.5, 3.5,
                Utilities.W / 2 - Utilities.W / 7, +Utilities.H / 12, 0, 20000000);
        final FishAnimation movingFish = new FishAnimation(36, 36, Utilities.H / 1.5, Utilities.H / 6, Utilities.W / 4,
                Utilities.W / 6);
        final OneDirectionAnimation movingWaterFlowers = new OneDirectionAnimation("/images/waterFlowers.png",
                21, 21, Utilities.W / 1.3, Utilities.H / 2, 0, 80000000);
        
        this.obstacleBarrelPath = "/obstacles/obstacleBarrel.png";

        this.setMapBounds(8, 12, 10, 14);
        this.setCharStartFinish(10, 16, 10, 8);

        this.setBackground("/levelOne/levelOne.png");
        this.setTilePath("/images/touchTile.png");

        PlayerGraphic.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 11, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 12, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 10, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 11, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 8, 10, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 9, 10, this.getGrid());

        this.setPlayableMap();

        this.root.getChildren().add(this.background);
        movingShip.addOneDirectionImageToPane(this.root);
        movingFish.addFishImageToPane(this.root);
        movingWaterFlowers.addOneDirectionImageToPane(this.root);
        this.root.getChildren().add(this.getGrid());
        Score.get().addScoreToPane(this.root);

        this.inputEvent();
    }

    public void resetLevelOne() {
        PlayerGraphic.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 11, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 12, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 10, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 11, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 8, 10, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleBarrelPath, 21, 14.61, 9, 10, this.getGrid());

        Score.get().addScoreToPane(this.root);

        this.root.getChildren().add(this.getGrid());
    }

    public static LevelOne get() {
        return SINGLETON;
    }
}