package character;

import enums.WaterBody;
import exception.ObstacleException;

public interface IStrive {
    WaterBody goal();
    int intensity();
    void faceObstacle(ObstacleException e);
    void giveUp();
    void finishPreparation();
}
