package item;

import exception.ObstacleException;

public interface Placeable {
    void placeOn(Watercraft target, int force) throws ObstacleException;
    int amplify(int force);
    int guidance();
}
