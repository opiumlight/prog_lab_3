package item;

import exception.ObstacleException;

public interface Movable {
    int getWeight();
    void shift(int force) throws ObstacleException;
}
