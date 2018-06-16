package controller;

import java.nio.file.Paths;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import utilities.Utilities;

public class SoundManager {

    private static SoundManager soundManager;
    private static MediaPlayer mediaPlayer;
    private static MediaPlayer soundEffect;
    private static boolean isPlaying = false;
    private static double musicVolume = Utilities.MUSIC_VOLUME;
    private static double effectVolume = Utilities.MUSIC_VOLUME + Utilities.EFFECT_VOLUME_DELTA;

    public void startMusic(String string) {
        if (!isPlaying) {
            isPlaying = true;
            String bip = string;
            Media hit = new Media(Paths.get(bip).toUri().toString());
            mediaPlayer = new MediaPlayer(hit);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            setMusicVolume();
            mediaPlayer.play();
        }
    }

    public void startEffect(String string) {
        String bip = string;
        Media hit = new Media(Paths.get(bip).toUri().toString());
        soundEffect = new MediaPlayer(hit);
        setEffectVolume();
        soundEffect.play();
    }

    public void stopMusic() {
        setIsPlaying(false);
        mediaPlayer.stop();
    }

    public void stopEffect() {
        soundEffect.stop();
    }

    public boolean getIsPlaying() {
        return isPlaying;
    }
    
    public void setIsPlaying(boolean currentStatus) {
        isPlaying = currentStatus;
    }
    
    public double getMusicVolume() {
        return musicVolume;
    }

    public double getEffectVolume() {
        return effectVolume;
    }

    public void updateMusicVolume(double volume) {
        musicVolume = volume;
        setMusicVolume();
    }

    public void updateEffectVolume(double volume) {
        effectVolume = volume;
        setEffectVolume();
    }

    private void setMusicVolume() {
        mediaPlayer.setVolume(getMusicVolume());
    }

    private void setEffectVolume() {
        soundEffect.setVolume(getEffectVolume());
    }

    public static SoundManager get() {
        if (soundManager == null) {
            soundManager = new SoundManager();
        }
        return soundManager;
    }
}
