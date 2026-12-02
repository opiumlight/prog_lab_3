package item;

import exception.ObstacleException;

import java.util.Objects;
import java.util.Random;

public class Tree {
    private final String species;
    private int logsLeft;

    public Tree(String species, int logsLeft) {
        this.species = species;
        this.logsLeft = logsLeft;
    }

    public Log cutLog(Random rnd) throws IllegalStateException {
        if (logsLeft == 0) {
            throw new IllegalStateException("Закончились брёвна");
        }
        this.logsLeft--;
        return new Log(5 + rnd.nextInt(11));
    }

    public class Log implements Placeable,Movable {
        private final int weight;

        public Log(int weight) {
            this.weight = weight;
        }

        @Override
        public int getWeight() {
            return this.weight;
        }

        @Override
        public void shift(int force) throws ObstacleException {
            if (force < weight) {
                throw new ObstacleException("Тяжесть обрубка", weight, force);
            }
        }

        @Override
        public void placeOn(AWatercraft target, int force) throws ObstacleException {
            shift(force);
            target.addAid(this);
            System.out.printf("Под шлюпку подложен обрубок дерева (на дереве осталось %d).%n", logsLeft);
        }

        @Override
        public int amplify(int force) {
            return force;
        }

        @Override
        public int guidance() {
            return 1;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(species, logsLeft);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Tree t)) {
            return false;
        }
        return species.equals(t.species) && logsLeft == t.logsLeft;
    }
    @Override
    public String toString() {
        return String.format("Tree(species=%s, logsLeft=%d)", species, logsLeft);
    }
}
