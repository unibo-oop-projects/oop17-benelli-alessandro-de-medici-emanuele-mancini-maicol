package controller;

public interface SoundManager {

    void startMusic(final String path, final boolean repeat);
    
    void startEffect(final String path);
    
    void stopMusic();
    
    void stopEffect();
    
    double getMusicVolume();
    
    void updateMusicVolume(final double volume);
    
    void loadSoundVolume();
    
    void saveSoundVolume();
}
