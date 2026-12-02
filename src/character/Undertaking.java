package character;

import enums.UndertakingStatus;

import java.util.Objects;

public class Undertaking {
    private final String description;
    private UndertakingStatus status;
    private int weeksSpent;
    private int effortSpent;

    public Undertaking(String description) {
        this.description = description;
        this.status = UndertakingStatus.IN_PROGRESS;
    }

    public void invest(int weeks, int effort) {
        this.weeksSpent += weeks;
        this.effortSpent += effort;
    }
    public void markPrepared() {
        this.status = UndertakingStatus.PREPARED;
    }
    public void abandon() {
        this.status = UndertakingStatus.ABANDONED;
    }
    public void accomplish() {
        this.status = UndertakingStatus.ACCOMPLISHED;
    }
    public UndertakingStatus getStatus() {
        return this.status;
    }
    public int getWeeksSpent() {
        return weeksSpent;
    }
    public int getEffortSpent() {
        return effortSpent;
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, status, weeksSpent, effortSpent);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Undertaking u)) {
            return false;
        }
        return description.equals(u.description) && status == u.status && weeksSpent == u.weeksSpent && effortSpent == u.effortSpent;
    }
    @Override
    public String toString() {
        return String.format("Undertaking(description=%s, status=%s, weeksSpent=%d, effortSpent=%d)", description, status, weeksSpent, effortSpent);
    }
}
