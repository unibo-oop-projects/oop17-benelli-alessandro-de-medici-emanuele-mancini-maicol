package controller;

import com.sun.javafx.application.LauncherImpl;
import javafx.application.Platform;
import view.MainWindow;

/**
 * Class that manages the application's launch and quit.
 *
 */
public class ControllerImpl implements Controller {

    private static final ControllerImpl SINGLETON = new ControllerImpl();

    /**
     * Main method.
     * 
     * @param args
     *            ignored
     */
    public static void main(final String[] args) {
        LauncherImpl.launchApplication(MainWindow.class, args);
    }

    public void quit() {
        Platform.exit();
    }

    /**
     * Method that returns an instance of ControllerImpl.
     * 
     * @return an instance of ControllerImpl
     */
    public static ControllerImpl get() {
        return SINGLETON;
    }
}
