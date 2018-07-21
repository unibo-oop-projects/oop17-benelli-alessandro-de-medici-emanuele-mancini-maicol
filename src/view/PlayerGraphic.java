package view;

import controller.GameStatus;
import javafx.animation.Animation;
import javafx.geometry.VPos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;
import model.player.Player;
import utilities.Utilities;
import view.animations.SpriteAnimation;

public class PlayerGraphic {

    private static final PlayerGraphic SINGLETON = new PlayerGraphic();
    public ImageView charFrames;
    private static Animation character;
    
    public PlayerGraphic() {
        charFrames = new ImageView(new Image("file:res/charAnimationFrame/charMovement.png"));
    }

    public void charUp(final double duration) {
        character = new SpriteAnimation(charFrames, Duration.millis(1), 0, 5, 6, 112, 288, 56, 96);
        character.play();
        character = new SpriteAnimation(charFrames, Duration.millis(duration), 1, 5, 6, 112, 288, 56, 96);
        character.play();
    }

    public void charDown(final double duration) {
        character = new SpriteAnimation(charFrames, Duration.millis(1), 0, 5, 6, 112, 0, 56, 96);
        character.play();
        character = new SpriteAnimation(charFrames, Duration.millis(duration), 1, 5, 6, 112, 0, 56, 96);
        character.play();
    }

    public void charLeft(final double duration) {
        character = new SpriteAnimation(charFrames, Duration.millis(1), 0, 4, 6, 112, 96, 56, 96);
        character.play();
        character = new SpriteAnimation(charFrames, Duration.millis(duration), 1, 4, 6, 112, 96, 56, 96);
        character.play();
    }

    public void charRight(final double duration) {
        character = new SpriteAnimation(charFrames, Duration.millis(1), 0, 4, 6, 112, 192, 56, 96);
        character.play();
        character = new SpriteAnimation(charFrames, Duration.millis(duration), 1, 4, 6, 112, 192, 56, 96);
        character.play();
    }

    public void playerSetup(final int column, final int row, final GridPane grid) {
        charFrames.setFitWidth((double) Utilities.W / 21.5);
        charFrames.setFitHeight((double) Utilities.H / 12);
        if (GameStatus.get().isGamePause()) {
            grid.add(charFrames, Player.get().getCharacterX(), Player.get().getCharacterY());
        } else {
            grid.add(charFrames, column, row);
        }
        GridPane.setValignment(charFrames, VPos.BOTTOM);

        Player.get().setCharacterX(GridPane.getColumnIndex(charFrames));
        Player.get().setCharacterY(GridPane.getRowIndex(charFrames));
        charDown(1);
    }

    public void stopAnimation() {
        character.stop();
    }
    
    public ImageView getCharFrames() {
        return this.charFrames;
    }

    public static PlayerGraphic get() {
        return SINGLETON;
    }
}
