package view;

import javafx.geometry.VPos;
import javafx.scene.layout.GridPane;
import utilities.Utilities;

public class PlayerGraphic {

    public static void playerSetup() {
        Game.characterUp.setFitWidth((double)Utilities.W/22);
        Game.characterUp.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(Game.characterUp, VPos.BOTTOM);
        
        Game.characterDown.setFitWidth((double)Utilities.W/22);
        Game.characterDown.setFitHeight((double)Utilities.H/11);
        Game.myGrid.add(Game.characterDown, 10, 16);
        GridPane.setValignment(Game.characterDown, VPos.BOTTOM);
        
        Game.characterLeft.setFitWidth((double)Utilities.W/22);
        Game.characterLeft.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(Game.characterLeft, VPos.BOTTOM);
        
        Game.characterRight.setFitWidth((double)Utilities.W/22);
        Game.characterRight.setFitHeight((double)Utilities.H/11);
        GridPane.setValignment(Game.characterRight, VPos.BOTTOM);
    }
}
