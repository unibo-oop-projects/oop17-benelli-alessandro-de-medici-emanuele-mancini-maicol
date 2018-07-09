package view.levels;

import controller.SoundManager;
import model.level.Level;
import utilities.Utilities;
import view.PlayerGraphic;
import view.Score;
import view.animations.FishAnimation;
import view.animations.OneDirectionAnimation;

public class LevelOne extends Level {

    private static final LevelOne SINGLETON = new LevelOne();
    private final String obstacleBarrelPath;

    public LevelOne() {
        super();

        final OneDirectionAnimation movingShip = new OneDirectionAnimation("file:res/images/ship.png", 3.5, 3.5,
                Utilities.W / 2 - Utilities.W / 7, +Utilities.H / 12, 0, 20000000);
        final FishAnimation movingFish = new FishAnimation(36, 36, Utilities.H / 1.5, Utilities.H / 6, Utilities.W / 4,
                Utilities.W / 6);
        final OneDirectionAnimation movingWaterFlowers = new OneDirectionAnimation("file:res/images/waterFlowers.png",
                21, 21, Utilities.W / 1.3, Utilities.H / 2, 0, 80000000);
        obstacleBarrelPath = "file:res/obstacles/obstacleBarrel.png";

        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelOneMusic.mp3");
        playMusic();

        setMapBounds(8, 12, 10, 14);
        setCharStartFinish(10, 16, 10, 8);

        setBackground("file:res/levelOne/levelOne.png");
        setTilePath("file:res/images/touchTile.png");

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 11, 14);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 12, 14);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 10, 12);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 11, 12);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 8, 10);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 9, 10);

        setPlayableMap();

        root.getChildren().add(background);
        movingShip.addOneDirectionImageToPane(root);
        movingFish.addFishImageToPane(root);
        movingWaterFlowers.addOneDirectionImageToPane(root);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelOne() {
        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 11, 14);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 12, 14);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 10, 12);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 11, 12);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 8, 10);
        obstacle.addObstacleToGrid(obstacleBarrelPath, 21, 14.61, 9, 10);

        Score.get().startScore();
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }
    
    public void restartMusic() {
        SoundManager.get().startMusic("res/songs/levelOneMusic.mp3", 1);
    }

    public static LevelOne get() {
        return SINGLETON;
    }
}