package controller;

import java.nio.file.Paths;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import utilities.Utilities;

public class SoundManager{
    
    private static MediaPlayer mediaPlayer;
    private static MediaPlayer soundEffect;
    
    private static boolean isPlaying = false;
    public static double musicVolume = Utilities.MUSIC_VOLUME;
    public static double effectVolume = Utilities.MUSIC_VOLUME + Utilities.EFFECT_VOLUME_DELTA;
    
    public void startMusic(String string) {
        if (!isPlaying) {
            isPlaying = true;
            String bip = string;
            Media hit = new Media(Paths.get(bip).toUri().toString());
            mediaPlayer = new MediaPlayer(hit);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            setVolumeMusic();
            mediaPlayer.play();
        }
    }
    
    public void startEffect(String string) {
        String bip = string;
        Media hit = new Media(Paths.get(bip).toUri().toString());
        soundEffect = new MediaPlayer(hit);
        setVolumeEffect();
        soundEffect.play();
    }
    
    public void stopMusic() {
        isPlaying = false;
        mediaPlayer.stop();
    }
    
    public void stopEffect() {
        soundEffect.stop();
    }
    
    
    public static void setVolumeMusic() {
        // To-do: Leggo valore volume da file, se presente; altrimenti imposto il valore predefinito
        mediaPlayer.setVolume(musicVolume);
    }
    
    public static void setVolumeEffect() {
        // To-do: Leggo valore volume da file, se presente; altrimenti imposto il valore predefinito
        soundEffect.setVolume(effectVolume);
    }
}
