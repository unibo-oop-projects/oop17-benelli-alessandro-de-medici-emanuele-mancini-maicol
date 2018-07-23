package controller.player;

import javafx.scene.input.KeyEvent;

public interface PlayerInput {

    void keyPressed(final KeyEvent event);

    void keyReleased(final KeyEvent event);

    void setRepeat(final boolean repeat);
}
