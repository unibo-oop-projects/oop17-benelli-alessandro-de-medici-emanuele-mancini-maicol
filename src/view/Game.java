package view;

import view.StartMenu;
import javafx.scene.layout.GridPane;
import model.Map;

public class Game {

    GridPane myGrid = new GridPane();
    Map map = new Map();
    
    public void start() {
        map.makeGrid(myGrid, 5, 5);
        StartMenu.root.getChildren().add(myGrid);
        map.setGridVisible(myGrid, true);
    }
}