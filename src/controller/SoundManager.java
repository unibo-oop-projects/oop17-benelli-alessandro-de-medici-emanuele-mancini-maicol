package controller;

import java.nio.file.Paths;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import utilities.Utilities;

public class SoundManager {

    private static final SoundManager SINGLETON = new SoundManager();
    private MediaPlayer musicPlayer;
    private MediaPlayer effectPlayer;
    private boolean isPlaying;
    private double musicVolume = Utilities.MUSIC_VOLUME;
    private double effectVolume = Utilities.MUSIC_VOLUME + Utilities.EFFECT_VOLUME_DELTA;

    public void startMusic(final String string, final int repeat) {
        if (!this.isPlaying) {
            this.isPlaying = true;
            final Media music = new Media(Paths.get(string).toUri().toString());
            this.musicPlayer = new MediaPlayer(music);
            if (repeat == 1) {
                this.musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            }
            setMusicVolume();
            this.musicPlayer.play();
        }
    }

    public void startEffect(final String string) {
        final Media effect = new Media(Paths.get(string).toUri().toString());
        this.effectPlayer = new MediaPlayer(effect);
        setEffectVolume();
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

    public double getEffectVolume() {
        return this.effectVolume;
    }

    public void updateMusicVolume(final double volume) {
        this.musicVolume = volume;
        setMusicVolume();
    }

    public void updateEffectVolume(final double volume) {
        this.effectVolume = volume;
        setEffectVolume();
    }

    private void setMusicVolume() {
        this.musicPlayer.setVolume(getMusicVolume());
    }

    private void setEffectVolume() {
        this.effectPlayer.setVolume(getEffectVolume());
    }

    public static SoundManager get() {
        return SINGLETON;
    }
}