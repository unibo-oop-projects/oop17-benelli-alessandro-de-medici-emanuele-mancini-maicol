package controller;

import javafx.application.Application;
import javafx.application.Platform;
import view.MainWindow;

/**
 * Class that manages the application's launch and quit.
 *
 */
public final class ControllerImpl implements Controller {

    /**
     * Main method.
     * 
     * @param args
     *            the command line arguments
     */
    public static void main(final String[] args) {
        Application.launch(MainWindow.class, args);
    }

    @Override
    public void quit() {
        Platform.exit();
    }
}
