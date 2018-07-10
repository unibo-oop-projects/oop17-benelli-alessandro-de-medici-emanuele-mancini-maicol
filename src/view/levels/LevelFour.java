package view.levels;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.level.Level;
import utilities.Utilities;
import view.PlayerGraphic;
import view.Score;
import view.animations.CatAnimation;
import view.animations.MovingUpAnimation;

public class LevelFour extends Level {

    private static final LevelFour SINGLETON = new LevelFour();
    private final String obstacleOrangeBlueBallsPath;
    private final String obstacleRedYellowBallsPath;
    private final String obstacleWhiteBlackBallsPath;

    public LevelFour() {
        super();

        final MovingUpAnimation smoke1 = new MovingUpAnimation(35, 35, (Utilities.W / 21) * 6.2, Utilities.H / 4, 2500,
                0, "file:res/images/smoke.png");
        final MovingUpAnimation smoke2 = new MovingUpAnimation(35, 35, (Utilities.W / 21) * 15.7,
                (Utilities.H / 21) * 5.6, 3000, 0, "file:res/images/smoke.png");
        final CatAnimation cat = new CatAnimation(21, 21, (Utilities.W / 21) * 3, (Utilities.H / 21) * 15,
                "file:res/catAnimationFrame/spriteCat.png");

        obstacleOrangeBlueBallsPath = "file:res/obstacles/obstacleOrangeBlueBalls.png";
        obstacleRedYellowBallsPath = "file:res/obstacles/obstacleRedYellowBalls.png";
        obstacleWhiteBlackBallsPath = "file:res/obstacles/obstacleWhiteBlackBalls.png";

        setMapBounds(5, 15, 11, 15);
        setCharStartFinish(10, 15, 10, 9);

        setBackground("file:res/levelFour/levelFour.png");
        setTilePath("file:res/images/touchTile4.png");

        final ImageView imageTV = new ImageView(new Image("file:res/images/imageTV.gif"));

        imageTV.fitWidthProperty().setValue((Utilities.W / 21) * 2.2);
        imageTV.fitHeightProperty().setValue((Utilities.H / 21) * 2.2);
        imageTV.preserveRatioProperty();
        imageTV.setTranslateX((Utilities.W / 21) * 11);
        imageTV.setTranslateY((Utilities.H / 21) * 1);

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow(), getGrid());

        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 7, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 14, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 9, 13, getGrid());
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 12, 13, getGrid());
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 6, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 15, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 11, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 15, 11, getGrid());

        setPlayableMap();

        root.getChildren().add(imageTV);
        root.getChildren().add(background);
        smoke1.addMovingUpImageToPane(root);
        smoke2.addMovingUpImageToPane(root);
        cat.addCatImageToPane(root);
        Score.get().startScore();
        Score.get().addScoreToPane(root);
        root.getChildren().add(getGrid());

        inputEvent();
    }

    public void resetLevelFour() {
        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow(), getGrid());

        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 7, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 14, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 9, 13, getGrid());
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 12, 13, getGrid());
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 6, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleRedYellowBallsPath, 21, 21, 15, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleWhiteBlackBallsPath, 21, 21, 11, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleOrangeBlueBallsPath, 21, 21, 15, 11, getGrid());

        Score.get().startScore();
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }

    public static LevelFour get() {
        return SINGLETON;
    }
}