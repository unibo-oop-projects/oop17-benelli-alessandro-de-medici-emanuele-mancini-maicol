package view.levels;

import model.level.Level;
import view.PlayerGraphic;
import view.Score;

public class LevelTwo extends Level {
    
    private static final LevelTwo SINGLETON = new LevelTwo();
    
    public LevelTwo() {
        super();

        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelOneMusic.mp3");
        playMusic();

        setMapBounds(6, 14, 8, 11);
        setCharStartFinish(10, 13, 10, 6);

        setBackground("file:res/levelTwo/levelTwo.png");
        setTilePath("file:res/images/touchTile2.png");

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid("file:res/obstacles/obstacleFlowers.png", 21, 21, 6, 8);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleFlowers.png", 21, 21, 7, 10);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBush.png", 21, 21, 9, 10);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBranch.png", 21, 21, 9, 11);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBush.png", 21, 21, 12, 9);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBranch.png", 21, 21, 12, 10);

        setPlayableMap();

        root.getChildren().add(background);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelTwo() {
        playMusic();

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow());

        obstacle.addObstacleToGrid("file:res/obstacles/obstacleFlowers.png", 21, 21, 6, 8);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleFlowers.png", 21, 21, 7, 10);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBush.png", 21, 21, 9, 10);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBranch.png", 21, 21, 9, 11);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBush.png", 21, 21, 12, 9);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBranch.png", 21, 21, 12, 10);

        Score.get().startScore();
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }

    public static LevelTwo get() {
        return SINGLETON;
    }
}