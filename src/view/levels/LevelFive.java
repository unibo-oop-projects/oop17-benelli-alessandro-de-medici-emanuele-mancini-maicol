package view.levels;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.level.Level;
import utilities.Utilities;
import view.PlayerGraphic;
import view.Score;

public class LevelFive extends Level {

    private static final LevelFive SINGLETON = new LevelFive();
    private final String obstacleDoubleBookLeftPath;
    private final String obstacleDoubleBookRightPath;
    private final String obstacleWhiteTeddyPath;
    private final String obstacleBrownTeddyPath;
    private final String obstacleBallPath;
    private final String obstacleQuadBookBottomLeftPath;
    private final String obstacleQuadBookBottomRightPath;
    private final String obstacleQuadBookUpLeftPath;
    private final String obstacleQuadBookUpRightPath;

    public LevelFive() {
        super();

        obstacleDoubleBookLeftPath = "file:res/obstacles/obstacleBook.png";
        obstacleDoubleBookRightPath = "file:res/obstacles/obstacleBook.png";
        obstacleWhiteTeddyPath = "file:res/obstacles/obstaclePeluche2.png";
        obstacleBrownTeddyPath = "file:res/obstacles/obstaclePeluche1.png";
        obstacleBallPath = "file:res/obstacles/obstacleBall.png";
        obstacleQuadBookBottomLeftPath = "file:res/obstacles/obstacleBooks1.png";
        obstacleQuadBookBottomRightPath = "file:res/obstacles/obstacleBooks2.png";
        obstacleQuadBookUpLeftPath = "file:res/obstacles/obstacleBook.png";
        obstacleQuadBookUpRightPath = "file:res/obstacles/obstacleBook.png";

        setMapBounds(4, 16, 9, 14);
        setCharStartFinish(10, 15, 10, 7);

        setBackground("file:res/levelFive/levelFive.png");
        setTilePath("file:res/images/touchTile5.png");

        final ImageView imageTV1 = new ImageView(new Image("file:res/images/toTheMoon.gif"));

        imageTV1.fitWidthProperty().setValue((Utilities.W / 21) * 1.7);
        imageTV1.fitHeightProperty().setValue((Utilities.H / 21) * 1.2);
        imageTV1.preserveRatioProperty();
        imageTV1.setTranslateX((Utilities.W / 21) * 4.5);
        imageTV1.setTranslateY((Utilities.H / 21) * 5.25);

        final ImageView imageTV2 = new ImageView(new Image("file:res/images/pressStartFerrari.gif"));

        imageTV2.fitWidthProperty().setValue((Utilities.W / 21) * 1.1);
        imageTV2.fitHeightProperty().setValue((Utilities.H / 21) * 0.8);
        imageTV2.preserveRatioProperty();
        imageTV2.setTranslateX((Utilities.W / 21) * 4.0);
        imageTV2.setTranslateY((Utilities.H / 21) * 2.5);

        final ImageView imageTV3 = new ImageView(new Image("file:res/images/gameBoy.gif"));

        imageTV3.fitWidthProperty().setValue((Utilities.W / 21) * 1.1);
        imageTV3.fitHeightProperty().setValue((Utilities.H / 21) * 1.0);
        imageTV3.preserveRatioProperty();
        imageTV3.setTranslateX((Utilities.W / 21) * 1.95);
        imageTV3.setTranslateY((Utilities.H / 21) * 2.5);

        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow(), getGrid());

        obstacle.addObstacleToGrid(obstacleDoubleBookLeftPath, 21, 21, 4, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleDoubleBookRightPath, 21, 21, 5, 14, getGrid());

        obstacle.addObstacleToGrid(obstacleWhiteTeddyPath, 21, 21, 9, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleBrownTeddyPath, 21, 21, 11, 14, getGrid());

        obstacle.addObstacleToGrid(obstacleBallPath, 21, 21, 16, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleBallPath, 21, 21, 8, 12, getGrid());

        obstacle.addObstacleToGrid(obstacleDoubleBookLeftPath, 21, 21, 10, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleDoubleBookRightPath, 21, 21, 10, 11, getGrid());

        obstacle.addObstacleToGrid(obstacleQuadBookBottomLeftPath, 21, 21, 13, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookBottomRightPath, 21, 21, 14, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpLeftPath, 21, 21, 13, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpRightPath, 21, 21, 14, 11, getGrid());

        obstacle.addObstacleToGrid(obstacleQuadBookBottomLeftPath, 21, 21, 5, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookBottomRightPath, 21, 21, 6, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpLeftPath, 21, 21, 5, 10, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpRightPath, 21, 21, 6, 10, getGrid());

        obstacle.addObstacleToGrid(obstacleWhiteTeddyPath, 21, 21, 16, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleBrownTeddyPath, 21, 21, 13, 9, getGrid());

        setPlayableMap();

        root.getChildren().add(imageTV1);
        root.getChildren().add(imageTV2);
        root.getChildren().add(imageTV3);
        root.getChildren().add(background);
        root.getChildren().add(getGrid());
        Score.get().addScoreToPane(root);

        inputEvent();
    }

    public void resetLevelFive() {
        PlayerGraphic.get().playerSetup(getCharStartCol(), getCharStartRow(), getGrid());

        obstacle.addObstacleToGrid(obstacleDoubleBookLeftPath, 21, 21, 4, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleDoubleBookRightPath, 21, 21, 5, 14, getGrid());

        obstacle.addObstacleToGrid(obstacleWhiteTeddyPath, 21, 21, 9, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleBrownTeddyPath, 21, 21, 11, 14, getGrid());

        obstacle.addObstacleToGrid(obstacleBallPath, 21, 21, 16, 14, getGrid());
        obstacle.addObstacleToGrid(obstacleBallPath, 21, 21, 8, 12, getGrid());

        obstacle.addObstacleToGrid(obstacleDoubleBookLeftPath, 21, 21, 10, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleDoubleBookRightPath, 21, 21, 10, 11, getGrid());

        obstacle.addObstacleToGrid(obstacleQuadBookBottomLeftPath, 21, 21, 13, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookBottomRightPath, 21, 21, 14, 12, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpLeftPath, 21, 21, 13, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpRightPath, 21, 21, 14, 11, getGrid());

        obstacle.addObstacleToGrid(obstacleQuadBookBottomLeftPath, 21, 21, 5, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookBottomRightPath, 21, 21, 6, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpLeftPath, 21, 21, 5, 10, getGrid());
        obstacle.addObstacleToGrid(obstacleQuadBookUpRightPath, 21, 21, 6, 10, getGrid());

        obstacle.addObstacleToGrid(obstacleWhiteTeddyPath, 21, 21, 16, 11, getGrid());
        obstacle.addObstacleToGrid(obstacleBrownTeddyPath, 21, 21, 13, 9, getGrid());
        Score.get().addScoreToPane(root);

        root.getChildren().add(getGrid());
    }

    public static LevelFive get() {
        return SINGLETON;
    }
}