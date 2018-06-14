package view.levels;

import model.level.Level;
import view.PlayerGraphic;
import view.Score;

public class LevelTwo extends Level {

    public LevelTwo() {
        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelOneMusic.mp3");
        playMusic();

        setGame();

        setMapBounds(6, 14, 9, 12);
        setCharStartFinish(10, 14, 10, 7);
        setPlayableMap();        

        setBackground("file:res/levelTwo/levelTwo.png");

        PlayerGraphic.playerSetup(charStartCol, charStartRow);

        obstacle.addObstacleToGrid("file:res/obstacles/obstacleFlower.png", 21, 14.61, 6, 9);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleFlower.png", 21, 14.61, 7, 11);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBush.png", 21, 14.61, 9, 11);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleRock.png", 21, 14.61, 9, 12);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleBush.png", 21, 14.61, 12, 10);
        obstacle.addObstacleToGrid("file:res/obstacles/obstacleRock.png", 21, 14.61, 12, 11);
        
        modifyPlayableMap();
        printPlayableMap();
        
        root.getChildren().add(background);
        Score.startScore();
        Score.addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }
}