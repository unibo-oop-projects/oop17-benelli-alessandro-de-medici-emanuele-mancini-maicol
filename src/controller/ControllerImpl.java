package controller;

import view.Game;
import view.StartMenu;

public class ControllerImpl {
    
    static Game game = new Game();

    public static void play() throws Exception {
        StartMenu.root.getChildren().clear();
        game.start();
    }
}
