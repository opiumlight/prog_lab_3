package character;

import enums.WaterBody;
import exception.ObstacleException;
import item.Watercraft;

public interface Sailor {
    void launch(Watercraft craft, WaterBody water) throws ObstacleException;
    void setOut(Watercraft craft) throws IllegalStateException;
}
