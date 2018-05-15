package controller;

import java.nio.file.Paths;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundManager {
    
    public static MediaPlayer mediaPlayer;
    private static boolean isPlaying = false;
    
    public void startMusic(String string) {
        if (!isPlaying) {
            isPlaying = true;
            String bip = string;
            Media hit = new Media(Paths.get(bip).toUri().toString());
            mediaPlayer = new MediaPlayer(hit);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            mediaPlayer.setVolume(0.03);
            mediaPlayer.play();
        }
    }
    
    public void stopMusic() {
        isPlaying = false;
        mediaPlayer.stop();
    }
}
