import character.Narrator;
import character.Obstacle;
import character.Path;
import character.Undertaking;
import enums.UndertakingStatus;
import enums.WaterBody;
import enums.WatercraftState;
import exception.ObstacleException;
import item.Boat;
import item.Lever;
import item.Sand;
import item.Tree;

import java.util.Random;

public class Main {
    private static int between(Random rnd, int l, int h) {
        return rnd.nextInt(l, h+1);
    }
    private static boolean prepareFall(Narrator n, Boat b, Sand s, Tree t, Random r) {
        for (int i = 0; i < 5; i++) {
            try {
                n.place(t.cutLog(r), b);
            } catch (IllegalStateException e) {
                System.out.printf("Нечего подкладывать: %s.%n", e.getMessage());
            } catch (ObstacleException e) {
                n.faceObstacle(e);
            }
            n.dig(s);
            b.undermine(s);
            if (b.getState() == WatercraftState.UNDERMINED) {
                b.fall(r);
                return true;
            }
        }
        return false;
    }
    private static void driveToWater(Narrator n, Boat b) {
        for (int i = 0; i < 20; i++) {
            if (b.getDistanceToWater() == 0) {
                break;
            }
            try {
                n.move(b);
            } catch (ObstacleException e) {
                n.faceObstacle(e);
                break;
            }
        }
    }
    private static void report(Narrator n, Boat b, Path p, Undertaking u, int startAspiration) {
        System.out.println("----Итог----");
        System.out.printf("Затея: %s%n", u.getStatus());
        System.out.printf("Стремление: %d -> %d%n", startAspiration, n.intensity());
        System.out.printf("Препятствий на пути: %d, суммарная тяжесть %d%n", p.count(), p.totalSeverity());
        if (p.count() > 0) {
            Obstacle o = p.mostSevere();
            System.out.printf("Самое серьёзное препятствие на пути: %s (нужно %d, есть %d)%n",
                    o.reason(), o.required(), o.available());
        }
        System.out.printf("Потрачено недель: %d, сил: %d%n", u.getWeeksSpent(), u.getEffortSpent());
        System.out.printf("Шлюпка: %s, до воды %d%n", b.getState(), b.getDistanceToWater());
    }

    // 0 аргумент - выбор сценария
    public static void main(String[] args) {
        String scenario;
        Random rnd = new Random();
        try {
            scenario = args[0].toUpperCase();
        } catch (ArrayIndexOutOfBoundsException ignored) {
            scenario = "null";
        }
        // base parameters
        int strength = between(rnd, 25, 35);
        int resolve = between(rnd, 50, 80);
        int startAspiration = between(rnd, 40, 60);
        int weight = between(rnd, 100, 140);
        int distanceToWater = between(rnd, 60, 80);
        int resistance = between(rnd, 2, 5);
        int logs = between(rnd, 4, 8);
        int thickness = between(rnd, 5, 8);
        double ratio = 3.0;

        switch (scenario) {
            case "A" -> strength = 140;
            case "B" -> {weight = 80; thickness = 2;}
            case "C" -> resistance = 15;
            case "D" -> {resolve = 30; startAspiration = 15;}
            case "E" -> logs = 0;
            case "F" -> strength = 10;
            default -> {}
        }

        Path path = new Path();
        String description = "спустить шлюпку на воду";
        Undertaking undertaking = new Undertaking(description);
        Boat boat = new Boat(weight, distanceToWater);
        Sand sand = new Sand(resistance);
        Tree tree = new Tree("Сосна", logs);
        Lever lever = new Lever(thickness, ratio);
        Narrator narrator = new Narrator("Робинзон", strength, resolve, startAspiration, rnd, path, undertaking);

        int weeks = between(rnd, 3, 4);

        System.out.printf("%s принялся за затею: %s. Тяжесть шлюпки - %d, сил у него - %d.%n",
                narrator.getName(), description, weight, strength);
        boolean lifted = narrator.toil(boat, weeks);

        scenario: {
            if (lifted) {
                driveToWater(narrator, boat);
                try {
                    narrator.launch(boat, WaterBody.SHALLOWS);
                } catch (ObstacleException e) {
                    narrator.faceObstacle(e);
                }
                break scenario;
            }

            if (!prepareFall(narrator, boat, sand, tree, rnd)) {
                narrator.giveUp();
                break scenario;
            }

            narrator.finishPreparation();
            try {
                narrator.move(boat);
            } catch (ObstacleException e) {
                narrator.faceObstacle(e);
                if (narrator.intensity() == 0) {
                    narrator.giveUp();
                    break scenario;
                }
            }

            boolean leverPlaced = true;
            try {
                narrator.place(lever, boat);
            } catch (ObstacleException e) {
                leverPlaced = false;
                narrator.faceObstacle(e);
                if (narrator.intensity() == 0) {
                    narrator.giveUp();
                    break scenario;
                }
            }

            if (leverPlaced) {
                driveToWater(narrator, boat);
            }

            try {
                narrator.launch(boat, WaterBody.SHALLOWS);
            } catch (ObstacleException e) {
                narrator.faceObstacle(e);
                if (narrator.intensity() == 0) {
                    narrator.giveUp();
                }
            }
        }
        try {
            narrator.setOut(boat);
        } catch (IllegalStateException e) {
            if (undertaking.getStatus() != UndertakingStatus.ABANDONED){
                narrator.giveUp();
            }
            System.out.println(e.getMessage());
        }
        report(narrator, boat, path, undertaking, startAspiration);
    }
}
