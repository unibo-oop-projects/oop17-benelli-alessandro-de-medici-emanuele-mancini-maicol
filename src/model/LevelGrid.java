package model;

import javafx.scene.Node;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class LevelGrid {
    
    public GridPane myGrid = new GridPane();
    
    public LevelGrid(GridPane myGrid, int numRow, int numCol) {
        this.myGrid = myGrid;
        
        for (int i = 0; i < numRow; i++) {
            RowConstraints row = new RowConstraints();
            row.setPercentHeight((double) 100/numRow);
            this.myGrid.getRowConstraints().add(row);
        }
        
        for (int i = 0; i < numCol; i++) { 
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth((double) 100/numCol);
            this.myGrid.getColumnConstraints().add(column);
        }
    }
    public static int getRowIndex(Node child) {
        return GridPane.getRowIndex(child);
    }
    
    public static int getColumnIndex(Node child) {
        return GridPane.getColumnIndex(child);
    }
    
    public static void setGridVisible(GridPane myGrid, boolean bool) {
        myGrid.setGridLinesVisible(bool);
    }
    
    /*public void setObstacles(GridPane myGrid, int row, int col) {
        
    }*/
    
    public void setStart(GridPane myGrid, Node start, int numCol) {
        int startTile = numCol/2 + numCol%2;
        GridPane.setColumnIndex(start, startTile);        
    }
}

