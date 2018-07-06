package utilities;

import java.awt.Toolkit;

public class Utilities {

    public static final double SCALE_FACTOR = 0.8;

    public static final double W = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;

    public static final double H = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * SCALE_FACTOR;

    public static final double MUSIC_VOLUME = 0.05;

    public static final double EFFECT_VOLUME_DELTA = 0.05;

    public static final int PLAYER_MOVEMENT_DELTA = 1;

    public static final int PLAYER_ANIMATION_DURATION_X = 400;

    public static final int PLAYER_ANIMATION_DURATION_Y = 600;
    
    public static final int FIRST_LEVEL = 1;
    
    public static final int TOTAL_LEVELS = 4;
}
