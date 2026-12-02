package character;

import java.util.Objects;

public abstract class Person {
    private final String name;
    private final int strength;

    public Person(String name, int strength) {
        this.name = name;
        this.strength = strength;
    }

    public abstract int force();
    public String getName() {
        return this.name;
    }
    public int getStrength() {
        return this.strength;
    }
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.strength);
    }
    @Override
    public String toString() {
        return String.format("Person(name=%s, strength=%d)", name, strength);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Person p)) {
            return false;
        }
        return this.name.equals(p.name) && this.strength == p.strength;
    }
}
