package view.levels;

import controller.Score;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.level.LevelImpl;
import model.obstacle.Obstacle;
import utilities.Utilities;
import view.PlayerGraphicImpl;
import view.animations.CatAnimation;
import view.animations.MovingUpAnimation;

public class LevelFour extends LevelImpl {

    private static final LevelFour SINGLETON = new LevelFour();
    private final String obstacleOrangeBlueBallsPath;
    private final String obstacleRedYellowBallsPath;
    private final String obstacleWhiteBlackBallsPath;

    public LevelFour() {
        super();

        final MovingUpAnimation smoke1 = new MovingUpAnimation(35, 35, (Utilities.W / 21) * 6.2, Utilities.H / 4, 2500,
                0, "/images/smoke.png");
        final MovingUpAnimation smoke2 = new MovingUpAnimation(35, 35, (Utilities.W / 21) * 15.7,
                (Utilities.H / 21) * 5.6, 3000, 0, "/images/smoke.png");
        final CatAnimation cat = new CatAnimation(21, 21, (Utilities.W / 21) * 3, (Utilities.H / 21) * 15,
                "/catAnimationFrame/spriteCat.png");        
        final ImageView imageTV = new ImageView(new Image("/images/imageTV.gif"));

        imageTV.fitWidthProperty().setValue((Utilities.W / 21) * 2.5);
        imageTV.fitHeightProperty().setValue((Utilities.H / 21) * 2.5);
        imageTV.preserveRatioProperty();
        imageTV.setTranslateX((Utilities.W / 21) * 11);
        imageTV.setTranslateY((Utilities.H / 21) * 1);

        this.obstacleOrangeBlueBallsPath = "/obstacles/obstacleOrangeBlueBalls.png";
        this.obstacleRedYellowBallsPath = "/obstacles/obstacleRedYellowBalls.png";
        this.obstacleWhiteBlackBallsPath = "/obstacles/obstacleWhiteBlackBalls.png";

        this.setMapBounds(5, 15, 11, 15);
        this.setCharStartFinish(10, 15, 10, 9);

        this.setBackground("/levelFour/levelFour.png");
        this.setTilePath("/images/touchTile4.png");        

        PlayerGraphicImpl.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleOrangeBlueBallsPath, 21, 21, 7, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleRedYellowBallsPath, 21, 21, 14, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleWhiteBlackBallsPath, 21, 21, 9, 13, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleRedYellowBallsPath, 21, 21, 12, 13, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleOrangeBlueBallsPath, 21, 21, 6, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleRedYellowBallsPath, 21, 21, 15, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleWhiteBlackBallsPath, 21, 21, 11, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleOrangeBlueBallsPath, 21, 21, 15, 11, this.getGrid());

        this.setPlayableMap();

        this.root.getChildren().add(imageTV);
        this.root.getChildren().add(this.background);
        smoke1.addImageToPane(this.root);
        smoke2.addImageToPane(this.root);
        cat.addImageToPane(this.root);
        this.root.getChildren().add(this.getGrid());
        Score.get().addScoreToPane(this.root);

        this.inputEvent();
    }

    public void resetLevelFour() {
        PlayerGraphicImpl.get().playerSetup(this.getCharStartCol(), this.getCharStartRow(), this.getGrid());

        Obstacle.get().addObstacleToGrid(this.obstacleOrangeBlueBallsPath, 21, 21, 7, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleRedYellowBallsPath, 21, 21, 14, 14, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleWhiteBlackBallsPath, 21, 21, 9, 13, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleRedYellowBallsPath, 21, 21, 12, 13, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleOrangeBlueBallsPath, 21, 21, 6, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleRedYellowBallsPath, 21, 21, 15, 12, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleWhiteBlackBallsPath, 21, 21, 11, 11, this.getGrid());
        Obstacle.get().addObstacleToGrid(this.obstacleOrangeBlueBallsPath, 21, 21, 15, 11, this.getGrid());

        Score.get().addScoreToPane(this.root);

        this.root.getChildren().add(this.getGrid());
    }

    public static LevelFour get() {
        return SINGLETON;
    }
}