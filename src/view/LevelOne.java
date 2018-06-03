package view;

import controller.PlayerInput;
import javafx.event.EventHandler;
import javafx.geometry.VPos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import model.level.Level;
import utilities.Utilities;
import view.animations.CharAnimation;
import view.animations.FishAnimation;
import view.animations.OneDirectionAnimation;

public class LevelOne extends Level {
    private OneDirectionAnimation movingShip = new OneDirectionAnimation("file:res/images/ship.png");
    private FishAnimation movingFish = new FishAnimation();
    private OneDirectionAnimation movingWaterFlowers = new OneDirectionAnimation(
            "file:res/images/waterFlowers.png");

    public static final ImageView obstacle1 = new ImageView(new Image("file:res/obstacles/obstacleBarrel.png"));

    public LevelOne() {
        System.out.println("test");
        setStepSoundPath("res/songs/stepSound.wav");
        setMusicPath("res/songs/levelOneMusic.mp3");
        playMusic();
        
        FishAnimation.fishAnimation.stop();
        FishAnimation.fishTimer.stop();
        CharAnimation.charAnimation.stop();
        
        setGame();
        
        setMapBounds(8, 12, 10, 14);
        setCharStartFinish(10, 16, 10, 7);
        
        setBackground("file:res/levelOne/levelOne.png");

        PlayerGraphic.playerSetup(charStartCol, charStartRow);

        obstacle1.setFitWidth((double) Utilities.W / 21);
        obstacle1.setFitHeight((double) Utilities.W / 14.61);
        GridPane.setValignment(obstacle1, VPos.BOTTOM);

        grid.add(obstacle1, 10, 13);

        movingShip.setOneDirectionImageDimension(3.5, 3.5);
        movingShip.setOneDirectionAnimation(Utilities.W / 2 - Utilities.W / 7, +Utilities.H / 12, 0, 20000000);

        movingWaterFlowers.setOneDirectionImageDimension(21, 21);
        movingWaterFlowers.setOneDirectionAnimation(Utilities.W / 1.3, Utilities.H / 2, 0, 80000000);

        movingFish.setFishImageDimension(36, 36);
        movingFish.setFishAnimationFourDirection(Utilities.H / 1.5, Utilities.H / 6, Utilities.W / 4, Utilities.W / 6);

        root.getChildren().add(background);
        movingShip.addOneDirectionImageToPane(root);
        movingFish.addFishImageToPane(root);
        movingWaterFlowers.addOneDirectionImageToPane(root);
        Score.startScore();
        Score.addScoreToPane(root);
        root.getChildren().add(grid);
        
     // Input
        gameScene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                getLevelStepSound().stopEffect();
                PlayerInput.keyPressed(event);
                getLevelStepSound().startEffect(getStepSoundPath());
            }
        });

        gameScene.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                PlayerInput.keyReleased(event);
            }
        });

    }
}