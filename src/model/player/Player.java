package model.player;

import java.awt.Point;

public interface Player {

    void move(final int direction);
    
    Point getPlayerPosition();
    
    Integer getCharacterX();
    
    Integer getCharacterY();
    
    void setCharacterX(final Integer x);
    
    void setCharacterY(final Integer y);
}
