package character;


import enums.WaterBody;
import enums.WatercraftState;
import exception.ObstacleException;
import item.Diggable;
import item.Movable;
import item.Placeable;
import item.AWatercraft;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Narrator extends APerson implements ISail, IStrive, IDig, IPlace, IMove {
    private int resolve;
    private int aspiration;
    private boolean convinced;
    private Random rnd;
    private Path path;
    private Undertaking undertaking;


    public Narrator(String name, int strength, int resolve, int aspiration, Random rnd, Path path, Undertaking undertaking) {
        super(name, strength);
        this.resolve = resolve;
        this.aspiration = aspiration;
        this.convinced = false;
        this.rnd = rnd;
        this.path = path;
        this.undertaking = undertaking;
    }

    @Override
    public int force() {
        return (int) (this.getStrength() * rnd.nextDouble(0.9, 1.1));
    }

    @Override
    public void dig(Diggable ground) {
        ground.dig(force());
        System.out.printf("%s подкапывает песок с одного бока шлюпки.%n", getName());
    }

    @Override
    public void move(Movable target) throws ObstacleException {
        exert(target, force());
    }
    private void exert(Movable target, int force) throws ObstacleException {
        target.shift(force);
    }
    @Override
    public boolean toil(Movable target, int weeks) {
        class Attempt {
            final int week;
            final int force;
            final ObstacleException failure;

            Attempt(int week, int force, ObstacleException failure) {
                this.week = week;
                this.force = force;
                this.failure = failure;
            }
        }
        ArrayList<Attempt> attempts = new ArrayList<>();
        boolean succeeded = false;

        for (int week = 1; week <= weeks; week++) {
            int force = force();
            try {
                exert(target, force);
                attempts.add(new Attempt(week, force, null));
                succeeded = true;
                break;
            } catch (ObstacleException e) {
                System.out.printf("Неделя %d. Шлюпка не поддалась: %s%n", week, e.getMessage());
                attempts.add(new Attempt(week, force, e));
            }
        }

        int totalEffort = 0;
        for (Attempt a : attempts) {
            totalEffort += a.force;
        }

        undertaking.invest(attempts.size(), totalEffort);

        if (!succeeded && !attempts.isEmpty()) {
            Attempt last = attempts.get(attempts.size() - 1);
            faceObstacle(last.failure);
        }
        return succeeded;
    }

    @Override
    public void place(Placeable item, AWatercraft target) throws ObstacleException {
        item.placeOn(target, force());
    }

    @Override
    public void launch(AWatercraft craft, WaterBody water) throws ObstacleException {
        craft.launch(water);
    }

    @Override
    public void setOut(AWatercraft craft) throws IllegalStateException {
        if (craft.getState() != WatercraftState.AFLOAT) {
            throw new IllegalStateException("Шлюпка не на воде, пуститься в океан нельзя");
        }
        undertaking.accomplish();
        System.out.printf("%s пустился в океан.%n", getName());
    }

    @Override
    public WaterBody goal() {
        return WaterBody.OCEAN;
    }

    @Override
    public int intensity() {
        return this.aspiration;
    }
    @Override
    public void faceObstacle(ObstacleException e) {
        Obstacle o = e.toObstacle();
        path.add(o);
        int step = 1 + o.severity() / 10;
        if (!convinced) {
            System.out.printf("%s убедился: %s.%n", getName(), e.getMessage());
        } else {
            System.out.printf("%s снова упёрся в препятствие: %s.%n", getName(), e.getMessage());
        }
        if (resolve >= 40) {
            intensify(step);
        } else {
           fade(step);
        }
        convinced = true;
    }
    @Override
    public void giveUp() {
        this.undertaking.abandon();
        System.out.printf("%s отказался от затеи.%n", getName());
    }
    @Override
    public void finishPreparation() {
        undertaking.markPrepared();
        System.out.println("Приготовления закончены.");
    }
    private void intensify(int step) {
        System.out.printf("Стремление %s возрастает: %d -> %d%n", getName(), aspiration, step+aspiration);
        this.aspiration += step;
    }
    private void fade(int step) {
        int old = this.aspiration;
        this.aspiration -= step;
        if (this.aspiration < 0) {
            this.aspiration = 0;
        }
        System.out.printf("Стремление %s убывает: %d -> %d%n", getName(), old, aspiration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getStrength(), aspiration, resolve, convinced, undertaking);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Narrator n)) {
            return false;
        }
        return super.equals(o) && n.aspiration == aspiration && resolve == n.resolve && convinced == n.convinced && n.undertaking.equals(undertaking);
    }
    @Override
    public String toString() {
        return String.format(
                "Narrator(name=%s, strength=%d, resolve=%d, aspiration=%d, convinced=%b, rnd=%s, path=%s, undertaking=%s)",
                getName(), getStrength(), resolve, aspiration, convinced, rnd, path, undertaking
                );
    }
}
