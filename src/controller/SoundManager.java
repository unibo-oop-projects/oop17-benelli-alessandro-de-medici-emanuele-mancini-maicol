package controller;

import java.nio.file.Paths;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundManager {
    
    public static MediaPlayer mediaPlayer;
    
    public void startMusic (String string){  
        String bip = string;
        Media hit = new Media(Paths.get(bip).toUri().toString());
        mediaPlayer = new MediaPlayer(hit);
        mediaPlayer.setCycleCount(mediaPlayer.INDEFINITE);
        mediaPlayer.play();
    }
    
    public void stopMusic() {
        mediaPlayer.stop();
    }
   
}
