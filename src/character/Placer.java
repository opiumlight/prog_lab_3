package character;

import exception.ObstacleException;
import item.Placeable;
import item.Watercraft;

public interface Placer {
    void place(Placeable item, Watercraft target) throws ObstacleException;
}
