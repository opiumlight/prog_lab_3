package exception;

import character.Obstacle;

public class ObstacleException extends Exception {
    private final String reason;
    private final int required;
    private final int available;

    public ObstacleException(String reason, int required, int available) {
        super(reason);
        this.reason = reason;
        this.required = required;
        this.available = available;
    }

    @Override
    public String getMessage() {
        return String.format("%s: нужно %d, есть %d", reason, required, available);
    }

    public Obstacle toObstacle() {
        return new Obstacle(reason, required, available);
    }
}
