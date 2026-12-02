package character;

import enums.WaterBody;
import exception.ObstacleException;
import item.AWatercraft;

public interface ISail {
    void launch(AWatercraft craft, WaterBody water) throws ObstacleException;
    void setOut(AWatercraft craft) throws IllegalStateException;
}
