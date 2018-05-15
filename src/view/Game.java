package view;

import controller.SoundManager;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.LevelGrid;
import utilities.Utilities;

public class Game {

    private StackPane root = new StackPane();
    private GridPane myGrid = new GridPane();
    private LevelGrid levelGrid = new LevelGrid();
    public Scene gameScene = new Scene(root);    
    private ImageView backgroundLevel1 = new ImageView(new Image("file:res/levelOne/levelOne.png"));
    private ImageView shipImage = new ImageView(new Image("file:res/images/ship.png"));
    private double shipX = 0;
    private double shipY = (-Utilities.H/4);
    private int directionShip = 0;
    private SoundManager levelOneMusic = new SoundManager();
    private long lastUpdate = 0 ;
      
    public Game(Stage stage) {
        
        levelOneMusic.startMusic("res/songs/levelOneMusic.mp3");

        stage.setScene(gameScene);
        levelGrid.makeGrid(myGrid, 21, 21);
        levelGrid.setGridVisible(myGrid, true);


        backgroundLevel1.fitWidthProperty().bind(root.widthProperty()); 
        backgroundLevel1.fitHeightProperty().bind(root.heightProperty());
        backgroundLevel1.preserveRatioProperty();        
        
        shipImage.setFitWidth((double)Utilities.W/21 * 6);
        shipImage.setFitHeight((double)Utilities.W/21 * 6);
        
        shipImage.setTranslateY(shipY);
        
        AnimationTimer leaf = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (now - lastUpdate >= 20000000) {
                    
                    if (directionShip == 0) {
                        shipX += 0.1;
                        shipImage.setTranslateX(shipX);
                        shipImage.setTranslateY(shipY);
                        lastUpdate = now ;
                        if (shipX >= (int) (5)) {
                            directionShip = 1;
                        }
                        
                    } else if (directionShip == 1) {
                        shipX -= 0.1;
                        shipImage.setTranslateX(shipX);
                        shipImage.setTranslateY(shipY);
                        lastUpdate = now ;
                        if (shipX <= (int) (- 5)) {
                            directionShip = 0;
                        }
                    }
                
                }
                  
            }
        };
        leaf.start();
        
        root.getChildren().add(backgroundLevel1);
        root.getChildren().add(shipImage);

}
}