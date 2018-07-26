package controller;

import javafx.scene.layout.Pane;
import javafx.scene.text.Text;

/**
 * ScoreImpl interface.
 *
 */
public interface Score {

    /**
     * Starts timer that increments time.
     */
    void startScore();

    /**
     * Adds score to the chosen Pane.
     * 
     * @param root
     *            the chosen Pane
     */
    void addScoreToPane(Pane root);

    /**
     * Adds leaderboard to the chosen Pane.
     * 
     * @param root
     *            the chosen Pane
     */
    void addLeaderboardToPane(Pane root);

    /**
     * Getter of the score's text.
     * 
     * @return the textScore
     */
    Text getText();

    /**
     * Stops timer.
     */
    void stopTimer();

    /**
     * Resets timer.
     */
    void resetTimer();
}
