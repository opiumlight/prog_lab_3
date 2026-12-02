package character;

import exception.ObstacleException;
import item.Placeable;
import item.AWatercraft;

public interface IPlace {
    void place(Placeable item, AWatercraft target) throws ObstacleException;
}
