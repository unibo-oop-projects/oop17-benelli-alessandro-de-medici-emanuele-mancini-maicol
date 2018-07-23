package controller;

import java.io.IOException;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import utilities.UserPreferences;
import utilities.Utilities;

public class SoundManager {

    private static final SoundManager SINGLETON = new SoundManager();
    private MediaPlayer musicPlayer;
    private MediaPlayer effectPlayer;
    private boolean isPlaying;
    private double musicVolume;

    public SoundManager() {
        musicVolume = Utilities.MUSIC_VOLUME;
    }

    public void startMusic(final String path, final boolean repeat) {
        if (!this.isPlaying) {
            this.isPlaying = true;
            final Media music = new Media(this.getClass().getResource(path).toExternalForm());
            this.musicPlayer = new MediaPlayer(music);
            if (repeat) {
                this.musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            }
            this.setMusicVolume();
            this.musicPlayer.play();
        }
    }

    public void startEffect(final String path) {
        final Media effect = new Media(this.getClass().getResource(path).toExternalForm());
        this.effectPlayer = new MediaPlayer(effect);
        this.setEffectVolume();
        this.effectPlayer.play();
    }

    public void stopMusic() {
        if (this.isPlaying) {
            this.isPlaying = false;
            this.musicPlayer.stop();
        }
    }

    public void stopEffect() {
        this.effectPlayer.stop();
    }

    public double getMusicVolume() {
        return this.musicVolume;
    }

    public void updateMusicVolume(final double volume) {
        this.musicVolume = volume;
        this.setMusicVolume();
        this.saveSoundVolume();
    }

    private void setMusicVolume() {
        this.musicPlayer.setVolume(this.getMusicVolume());
    }

    private void setEffectVolume() {
        if (this.getMusicVolume() == 0) {
            this.effectPlayer.setVolume(0);
        } else {
            this.effectPlayer.setVolume(this.getMusicVolume() + Utilities.EFFECT_VOLUME_DELTA);
        }
    }

    public void loadSoundVolume() {
        String ret = null;

        try {
            ret = UserPreferences.get().loadProperty("sound_volume");
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (ret != null) {
            this.musicVolume = Double.parseDouble(ret);
        }
    }

    public void saveSoundVolume() {
        try {
            UserPreferences.get().saveProperty("sound_volume", String.valueOf(this.musicVolume));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static SoundManager get() {
        return SINGLETON;
    }
}
