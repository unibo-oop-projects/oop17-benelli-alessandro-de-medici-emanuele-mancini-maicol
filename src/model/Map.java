package model;

import javafx.scene.Node;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class Map {
    
    public void makeGrid(GridPane grid, int numRow, int numCol) {
        for (int i = 0; i < numCol; i++) { 
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth(100/numCol);
            grid.getColumnConstraints().add(column);
        }
        
        for (int i = 0; i < numRow; i++) {
            RowConstraints row = new RowConstraints();
            row.setPercentHeight(100/numRow);
            grid.getRowConstraints().add(row);
        }
    }
    
    public int getRowIndex(Node child) {
        return GridPane.getRowIndex(child);
    }
    
    public int getColumnIndex(Node child) {
        return GridPane.getColumnIndex(child);
    }
}

