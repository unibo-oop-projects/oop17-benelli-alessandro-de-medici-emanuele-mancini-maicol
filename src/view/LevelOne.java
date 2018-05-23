package view;

import controller.LevelManager;
import controller.SoundManager;
import javafx.geometry.VPos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import utilities.Utilities;
import view.animations.FishAnimation;
import view.animations.OneDirectionAnimation;

public class LevelOne {
    public static SoundManager levelOneMusic = new SoundManager();
    public static SoundManager levelOneStepSound = new SoundManager();
    private static OneDirectionAnimation movingShip = new OneDirectionAnimation("file:res/images/ship.png");
    private static FishAnimation movingFish = new FishAnimation();
    private static OneDirectionAnimation movingWaterFlowers = new OneDirectionAnimation("file:res/images/waterFlowers.png");
    public static final ImageView obstacle1 = new ImageView(new Image("file:res/obstacles/obstacleBarrel.png"));
    
    public static final int charStartCol = 10;
    public static final int charStartRow = 16;
    
    public static final int charFinishRow = 7;
    
    public static final int mapBoundMinX = 8;
    public static final int mapBoundMaxX = 12;
    public static final int mapBoundMinY = 10;
    public static final int mapBoundMaxY = 14;

    public static void buildLevel() {
        // Background music
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run(){
               levelOneMusic.startMusic("res/songs/levelOneMusic.mp3");
            }
        });
        thread.start();
        
        LevelManager.backgroundLevel = new ImageView(new Image("file:res/levelOne/levelOne.png"));

        PlayerGraphic.playerSetup(charStartCol, charStartRow);
                       
        obstacle1.setFitWidth((double)Utilities.W/21);
        obstacle1.setFitHeight((double)Utilities.W/14.61);
        GridPane.setValignment(obstacle1, VPos.BOTTOM);
        
        LevelManager.myGrid.add(obstacle1, 10, 13);        
        
        movingShip.setOneDirectionImageDimension(3.5, 3.5);
        movingShip.setOneDirectionAnimation(Utilities.W/2 - Utilities.W/7, +Utilities.H/12, 0, 20000000);
        
        movingWaterFlowers.setOneDirectionImageDimension(21, 21);
        movingWaterFlowers.setOneDirectionAnimation(Utilities.W/1.3, Utilities.H/2, 0, 80000000);
        
        movingFish.setFishImageDimension(36, 36);
        movingFish.setFishAnimationFourDirection(Utilities.H/1.5, Utilities.H/6, Utilities.W/4, Utilities.W/6);
                       
        LevelManager.root.getChildren().add(LevelManager.backgroundLevel);
        movingShip.addOneDirectionImageToPane(LevelManager.root);
        movingFish.addFishImageToPane(LevelManager.root);
        movingWaterFlowers.addOneDirectionImageToPane(LevelManager.root);
    }
}