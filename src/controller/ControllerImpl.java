package controller;

import com.sun.javafx.application.LauncherImpl;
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
     *            ignored
     */
    public static void main(final String[] args) {
        LauncherImpl.launchApplication(MainWindow.class, args);
    }

    @Override
    public void quit() {
        Platform.exit();
    }
}
