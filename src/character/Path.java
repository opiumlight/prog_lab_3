package character;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Path {
    private final ArrayList<Obstacle> obstacles;

    public Path() {
        this.obstacles = new ArrayList<Obstacle>();
    }

    public void add(Obstacle obstacle) {
        this.obstacles.add(obstacle);
    }
    public int count() {
        return obstacles.size();
    }
    public int totalSeverity() {
        int result = 0;
        for (Obstacle o : obstacles) {
            result += o.severity();
        }
        return result;
    }
    public Obstacle mostSevere() {
        return Collections.max(obstacles, new Comparator<Obstacle>() {
            @Override
            public int compare(Obstacle a, Obstacle b) {
                return Integer.compare(a.severity(), b.severity());
            }
        });
    }
}
