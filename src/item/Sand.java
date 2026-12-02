package item;

import java.util.Objects;

public class Sand implements Diggable {
    private final int resistance;
    private int depth;


    public Sand(int resistance) {
        this.resistance = resistance;
        this.depth = 0;
    }

    @Override
    public void dig(int force) {
        this.depth += Integer.max(1, force/resistance);
    }

    @Override
    public int getDepth() {
        return this.depth;
    }

    @Override
    public int hashCode() {
        return Objects.hash(resistance, depth);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Sand s)) {
            return false;
        }
        return resistance == s.resistance && depth == s.depth;
    }
    @Override
    public String toString() {
        return String.format("Sand(resistance=%d, depth=%d)", resistance, depth);
    }
}
