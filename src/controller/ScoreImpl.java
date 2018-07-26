package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;
import utilities.Utilities;

/**
 * Class that manages score.
 *
 */
public class ScoreImpl implements Score {

    private static final ScoreImpl SINGLETON = new ScoreImpl();
    private double time;
    private Timeline scoreTimer;
    private boolean isRunning;
    private final DecimalFormat decimalFormat;
    private final Text textScore;
    private final Text textLeaderboard;
    private final List<Double> scoresList;
    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String APP_DIRECTORY = ".watcha-way";
    private static final String DEFAULT_FILE = "score";
    private static final String DEFAULT_EXT = ".txt";
    private static final File FILE = new File(
            HOME + SEPARATOR + APP_DIRECTORY + SEPARATOR + DEFAULT_FILE + DEFAULT_EXT);

    /**
     * Constructor.
     */
    public ScoreImpl() {
        textScore = new Text();
        textLeaderboard = new Text();
        decimalFormat = new DecimalFormat("#0.00");
        scoresList = new ArrayList<Double>();
    }

    public void startScore() {
        if (!this.isRunning) {
            this.isRunning = true;
            scoreTimer = new Timeline(new KeyFrame(Duration.millis(1), new EventHandler<ActionEvent>() {
                @Override
                public void handle(final ActionEvent event) {
                    time += 0.001;
                    textScore.setText("Time: " + decimalFormat.format(time));
                }
            }));
            scoreTimer.setCycleCount(Timeline.INDEFINITE);
            scoreTimer.play();
        }
    }

    public void addScoreToPane(final Pane root) {
        textScore
                .setStyle(String.format("-fx-font-size: %dpx;" + " -fx-fill: #fea056;" + " -fx-font-family: \"Impact\";"
                        + " -fx-stroke: #323232;\n" + " -fx-stroke-width: 2px;", (int) (Utilities.H / 24)));

        root.getChildren().add(textScore);
        textScore.setTranslateY(Utilities.H / 21);
        textScore.setTranslateX(Utilities.W / 42);
    }

    public void addLeaderboardToPane(final Pane root) {
        textLeaderboard
                .setStyle(String.format("-fx-font-size: %dpx;" + " -fx-fill: #fea056;" + " -fx-font-family: \"Impact\";"
                        + " -fx-stroke: #323232;\n" + " -fx-stroke-width: 2px;", (int) (Utilities.H / 16)));

        root.getChildren().add(textLeaderboard);
        textLeaderboard.setTranslateY(Utilities.H / 4.5);
    }

    public Text getText() {
        return this.textScore;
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

    public void leaderboard() {
        try {
            saveFile();
            loadFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Loads file where scores are saved.
    private void loadFile() throws IOException {
        checkFile();

        try {
            final FileReader fileReader = new FileReader(FILE);
            final BufferedReader bufferedReader = new BufferedReader(fileReader);
            scoresList.clear();

            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                scoresList.add(Double.parseDouble(line));
            }

            fileReader.close();
            bufferedReader.close();
        } catch (

        IOException e) {
            e.printStackTrace();
        }

        Collections.sort(scoresList);

        for (int i = 0; i < scoresList.size(); i++) {
            if (scoresList.get(i).equals(time)) {
                if (i == 0) {
                    textLeaderboard.setText("NEW RECORD!" + System.getProperty("line.separator") + "Time: "
                            + decimalFormat.format(time) + " s");
                } else {
                    textLeaderboard.setText("Position in leaderboard: " + (i + 1) + System.getProperty("line.separator")
                            + "Time: " + decimalFormat.format(time) + " s");
                }
                textLeaderboard.setTextAlignment(TextAlignment.CENTER);
            }
        }
    }

    // Saves scores in the file.
    private void saveFile() throws IOException {
        checkFile();

        try {
            final Writer output = new BufferedWriter(new FileWriter(FILE, true));
            output.write(Double.toString(time) + System.getProperty("line.separator"));
            output.close();
        } catch (IOException e) {
            throw new IOException("Unable to save score");
        }
    }

    // Checks if the file exists.
    private void checkFile() throws IOException {
        if (!FILE.exists()) {
            final File parent = new File(HOME + SEPARATOR + APP_DIRECTORY);
            if (!parent.exists()) {
                final boolean ret = parent.mkdir();
                if (ret) {
                    createFile();
                }
            } else {
                createFile();
            }
        }
    }

    // Creates the file.
    private void createFile() throws IOException {
        try {
            FILE.createNewFile();
        } catch (IOException e) {
            throw new IOException("An error occurred during the creation of the score's file");
        }
    }

    /**
     * Returns an instance of ScoreImpl.
     * 
     * @return an instance of ScoreImpl
     */
    public static ScoreImpl get() {
        return SINGLETON;
    }

}
