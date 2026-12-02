package item;

import enums.WatercraftState;
import enums.WaterBody;
import exception.ObstacleException;

import java.util.Random;

public class Boat extends AWatercraft {

    public Boat(int weight, int distanceToWater) {
        super(weight, distanceToWater);
    }

    @Override
    public void launch(WaterBody water) throws ObstacleException {
        if (this.getDistanceToWater() > 0) {
            throw new ObstacleException("Пройденный путь до воды", getDistanceToWater(), 0);
        }
        this.setState(WatercraftState.AFLOAT);
        this.setWaterBody(water);
        System.out.printf("Шлюпка спущена на воду (%s).%n", getWaterBody());
    }
    public void undermine(Diggable ground) {
        if (ground.getDepth() >= this.getWeight() / 10) {
            this.setState(WatercraftState.UNDERMINED);
            System.out.println("Шлюпка подкопана.");
        } else {
            System.out.printf("Подкоп: глубина %d из %d.%n", ground.getDepth(), getWeight() / 10);
        }
    }
    public void fall(Random rnd) {
        if (getState() == WatercraftState.UNDERMINED) {
            this.setState(WatercraftState.OVERTURNED);
            int guidance_all = 0;
            for (Placeable aid : getAids()) {
                guidance_all += aid.guidance();
            }
            this.setClearance(1 + guidance_all + rnd.nextInt(0, 2));
            double probability = Double.min(0.9, 0.3 + 0.15 * guidance_all);
            if (rnd.nextDouble(0.0, 1.0) < probability) {
                this.pushToWater(5);
            } else {
                this.pushFromWater(5);
            }
            System.out.printf("Шлюпка упала и перевернулась сама. До воды теперь %d, зазор под ней %d%n", getDistanceToWater(), getClearance());
        }
    }

    @Override
    public void shift(int force) throws ObstacleException {
        for (Placeable aid : super.getAids()) {
            force = aid.amplify(force);
        }
        if (force < this.getWeight()) {
            throw new ObstacleException("Тяжесть", getWeight(), force);
        }
        this.pushToWater(10);
        System.out.println(String.format("Шлюпка сдвинулась к воде, до воды %d.", getDistanceToWater()));
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Boat b)) {
            return false;
        }
        return super.equals(b);
    }
    @Override
    public String toString() {
        return String.format("Boat(weight=%d, distanceToWater=%d)", getWeight(), getDistanceToWater());
    }
}
