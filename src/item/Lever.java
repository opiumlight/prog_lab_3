package item;

import exception.ObstacleException;

import java.util.Objects;

public class Lever implements Placeable {
    private final int thickness;
    private final double ratio;

    public Lever(int thickness, double ratio) {
        this.thickness = thickness;
        this.ratio = ratio;
    }

    @Override
    public void placeOn(AWatercraft target, int force) throws ObstacleException {
        if (target.getClearance() < this.thickness) {
            throw new ObstacleException("Зазор под шлюпкой", thickness, target.getClearance());
        }
        target.addAid(this);
        System.out.println("Под шлюпку подведён рычаг.");
    }

    @Override
    public int amplify(int force) {
        return (int) (force*ratio);
    }

    @Override
    public int guidance() {
        return 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(thickness, ratio);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Lever l)) {
            return false;
        }
        return thickness == l.thickness && ratio == l.ratio;
    }
    @Override
    public String toString() {
        return String.format("Lever(thickness=%d, ratio=%s)", thickness, ratio);
    }
}
