package view;

import controller.LevelManager;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.util.Duration;
import utilities.Utilities;

public class Score {

    private static int score = 0;
    private static Text t = new Text();
    private static Timeline scoreTimer;

    public Score() {
    }

    public static void startScore() {
        scoreTimer = new Timeline(new KeyFrame(Duration.seconds(1), new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                score++;
                t.setText("Time: " + score);
            }
        }));
        scoreTimer.setCycleCount(Timeline.INDEFINITE);
        scoreTimer.play();
    }

    public static void addScoreToPane(Pane root) {
        t.setText("Time: " + score);
        t.setStyle(String.format("-fx-font-size: %dpx;"
                + " -fx-fill: #fea056;"
                + " -fx-font-family: \"Impact\";"
                + " -fx-stroke: #323232;\n"
                + " -fx-stroke-width: 2px;"
                , (int) (Utilities.H / 24)));
        
        LevelManager.root.getChildren().add(t);
        t.setTranslateY(Utilities.H / 21);
        t.setTranslateX(Utilities.W / 42);
    }

    public static void stopTimer() {
        scoreTimer.stop();
    }
    
    public static void resetTimer() {
        score = 0;
    }
}
