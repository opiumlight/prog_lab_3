package item;

import enums.WaterBody;
import enums.WatercraftState;
import exception.ObstacleException;

import java.util.ArrayList;
import java.util.Objects;

public abstract class AWatercraft implements Movable {
    private final int weight;
    private int distanceToWater;
    private int clearance;
    private WatercraftState state;
    private WaterBody waterBody;
    private ArrayList<Placeable> aids;

    public AWatercraft(int weight, int distanceToWater) {
        this.weight = weight;
        this.distanceToWater = distanceToWater;
        this.state = WatercraftState.UPRIGHT;
        this.aids = new ArrayList<Placeable>();
        this.waterBody = null;
        this.clearance = 0;
    }

    public abstract void launch(WaterBody water) throws ObstacleException;
    public int getWeight() {
        return weight;
    }
    public WatercraftState getState() {
        return this.state;
    }
    protected void setState(WatercraftState state) {
        this.state = state;
    }
    public int getDistanceToWater() {
        return distanceToWater;
    }
    protected void pushToWater(int val) {
        if (distanceToWater <= val) {
            this.distanceToWater = 0;
        } else {
            this.distanceToWater -= val;
        }
    }
    protected void pushFromWater(int val) {
        distanceToWater += val;
    }
    public int getClearance() {
        return clearance;
    }
    protected void setClearance(int clearance) {
        this.clearance = clearance;
    }
    public void addAid(Placeable aid) {
        this.aids.add(aid);
    }
    protected ArrayList<Placeable> getAids() {
        return this.aids;
    }
    public WaterBody getWaterBody() {
        return waterBody;
    }
    protected void setWaterBody(WaterBody waterBody) {
        this.waterBody = waterBody;
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, distanceToWater, clearance, state, waterBody);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof AWatercraft w)) {
            return false;
        }
        return weight == w.weight && distanceToWater == w.distanceToWater && clearance == w.clearance && state == w.state && waterBody == w.waterBody;
    }
    @Override
    public String toString() {
        return String.format("Watercraft(weight=%d, distanceToWater=%d, clearance=%d, state=%s, waterbody=%s, aids=%s)",
                weight, distanceToWater, clearance, state, waterBody, aids);
    }
}
