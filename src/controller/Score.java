package controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.util.Duration;
import utilities.Utilities;

public class Score {

    private static final Score SINGLETON = new Score();
    private int time;
    private final Text text;
    private Timeline scoreTimer;
    private boolean isRunning;
    
    public Score() {
        text = new Text();
    }

    public void startScore() {
        if (!this.isRunning) {
            this.isRunning = true;
            scoreTimer = new Timeline(new KeyFrame(Duration.seconds(1), new EventHandler<ActionEvent>() {
                @Override
                public void handle(final ActionEvent event) {
                    time++;
                    text.setText("Time: " + time);
                }
            }));
            scoreTimer.setCycleCount(Timeline.INDEFINITE);
            scoreTimer.play();
        }
    }

    public void addScoreToPane(final Pane root) {
        text.setText("Time: " + time);
        text.setStyle(String.format("-fx-font-size: %dpx;" + " -fx-fill: #fea056;" + " -fx-font-family: \"Impact\";"
                + " -fx-stroke: #323232;\n" + " -fx-stroke-width: 2px;", (int) (Utilities.H / 24)));

        root.getChildren().add(text);
        text.setTranslateY(Utilities.H / 21);
        text.setTranslateX(Utilities.W / 42);
    }

    public Text getText() {
        return this.text;
    }

    public void stopTimer() {
        if (this.isRunning) {
            this.isRunning = false;
            scoreTimer.stop();
        }
    }

    public void resetTimer() {
        time = 0;
    }

    public static Score get() {
        return SINGLETON;
    }
}
