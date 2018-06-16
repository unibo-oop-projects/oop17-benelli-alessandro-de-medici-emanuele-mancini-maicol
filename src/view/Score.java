package view;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.util.Duration;
import utilities.Utilities;

public class Score {

    private static final Score score = new Score();
    private static int time;
    private static Text t = new Text();
    private static Timeline scoreTimer;

    public void startScore() {
        scoreTimer = new Timeline(new KeyFrame(Duration.seconds(1), new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                time++;
                t.setText("Time: " + time);
            }
        }));
        scoreTimer.setCycleCount(Timeline.INDEFINITE);
        scoreTimer.play();
    }

    public void addScoreToPane(Pane root) {
        t.setText("Time: " + time);
        t.setStyle(String.format("-fx-font-size: %dpx;"
                + " -fx-fill: #fea056;"
                + " -fx-font-family: \"Impact\";"
                + " -fx-stroke: #323232;\n"
                + " -fx-stroke-width: 2px;"
                , (int) (Utilities.H / 24)));
        
        root.getChildren().add(t);
        t.setTranslateY(Utilities.H / 21);
        t.setTranslateX(Utilities.W / 42);
    }

    public void stopTimer() {
        scoreTimer.stop();
    }
    
    public void resetTimer() {
        time = 0;
    }

    public static Score get() {
        return score;
    }
}
