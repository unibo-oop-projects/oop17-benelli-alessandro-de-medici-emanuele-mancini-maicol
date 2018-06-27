package view;

import com.sun.javafx.application.LauncherImpl;

public final class Launcher {

    private Launcher() {
        
    }
    
    public static void main(final String[] args) {
        LauncherImpl.launchApplication(MainWindow.class, args);
    }
}
