package character;

public record Obstacle(String reason, int required, int available) {
    public int severity() {
        return required-available;
    }
}
