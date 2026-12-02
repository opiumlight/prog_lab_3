package character;

import enums.WaterBody;
import exception.ObstacleException;

public interface Striving {
    WaterBody goal();
    int intensity();
    void faceObstacle(ObstacleException e);
    void giveUp();
    void finishPreparation();
}
