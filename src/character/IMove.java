package character;

import exception.ObstacleException;
import item.Movable;

public interface IMove {
    void move(Movable target) throws ObstacleException;
    boolean toil(Movable target, int weeks);
}
