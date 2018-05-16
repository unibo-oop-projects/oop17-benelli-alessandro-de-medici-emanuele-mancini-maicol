package controller;

import java.nio.file.Paths;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import utilities.Utilities;

public class SoundManager {
    
    public static MediaPlayer mediaPlayer;
    private static boolean isPlaying = false;
    public static double musicVolume = Utilities.MUSIC_VOLUME;
    
    public void startMusic(String string) {
        if (!isPlaying) {
            isPlaying = true;
            String bip = string;
            Media hit = new Media(Paths.get(bip).toUri().toString());
            mediaPlayer = new MediaPlayer(hit);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            setVolume();
            mediaPlayer.play();
        }
    }
    
    public void stopMusic() {
        isPlaying = false;
        mediaPlayer.stop();
    }
    
    public static void setVolume() {
        // To-do: Leggo valore volume da file, se presente; altrimenti imposto il valore predefinito
        mediaPlayer.setVolume(musicVolume);
    }
}
