package controller;

import javafx.application.Platform;

public class ControllerImpl {

    private static final ControllerImpl controller = new ControllerImpl();
    
    public void quit() {
        Platform.exit();
    }
    
    public static ControllerImpl get() {
        return controller;
    }
}