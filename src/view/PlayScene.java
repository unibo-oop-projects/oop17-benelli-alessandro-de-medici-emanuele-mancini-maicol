/*package view;

import controller.LevelManager;
import controller.PlayerInput;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import model.LevelGrid;

public class PlayScene {
    public static AnchorPane root;
    public static GridPane grid;
    public static LevelGrid levelGrid;
    public Scene gameScene;
    public static ImageView backgroundLevel = new ImageView();

    public PlayScene() {
        root = new AnchorPane();
        gameScene = new Scene(root);
        grid = new GridPane();
        levelGrid = new LevelGrid(grid, 21, 21);

        AnchorPane.setLeftAnchor(levelGrid.myGrid, 0.0);
        AnchorPane.setRightAnchor(levelGrid.myGrid, 0.0);
        AnchorPane.setTopAnchor(levelGrid.myGrid, 0.0);
        AnchorPane.setBottomAnchor(levelGrid.myGrid, 0.0);
        LevelGrid.setGridVisible(levelGrid.myGrid, true);

        LevelManager.buildLevel();

        LevelManager.setMusic();

        backgroundLevel.fitWidthProperty().bind(root.widthProperty());
        backgroundLevel.fitHeightProperty().bind(root.heightProperty());
        backgroundLevel.preserveRatioProperty();

        root.getChildren().add(levelGrid.myGrid);

        // Input
        gameScene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                LevelManager.getLevelStepSound().stopEffect();
                PlayerInput.keyPressed(event);
                LevelManager.getLevelStepSound().startEffect(LevelManager.getStepSoundPath());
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
*/