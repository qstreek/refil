package stats;

import model.Car;
import model.FuelPump;

import java.util.List;

public class Statistics {

    public int arrived = 0;

    public int served = 0;

    public int refused = 0;

    public double totalWait = 0;

    public double maxWait = 0;

    public double totalService = 0;

    public double maxQueue = 0;

    public double minFuel = Double.MAX_VALUE;

    public int deliveries = 0;

    public void record(Car car) {

        served++;

        double wait = car.waitTime();

        totalWait += wait;

        maxWait = Math.max(maxWait, wait);

        totalService += car.serviceTime();

    }

    public void updateQueue(int size) {
        maxQueue = Math.max(maxQueue, size);
    }

    public void updateFuel(double fuel) {
        minFuel = Math.min(minFuel, fuel);
    }

    public void print(List<FuelPump> pumps, double simulationTime) {

        System.out.println("\n=== Результаты симуляции ===\n");

        System.out.println("Прибыло: " + arrived);

        System.out.println("Обслужено: " + served);

        System.out.println("Отказов: " + refused);

        System.out.println("Среднее ожидание: " +
                round(totalWait / served));

        System.out.println("Максимальное ожидание: " +
                round(maxWait));

        System.out.println("Макс очередь: " + maxQueue);

        System.out.println("Доставок топлива: " + deliveries);

        System.out.println("Минимальный остаток топлива: " +
                round(minFuel));

        System.out.println("\nЗагрузка колонок:");

        for (FuelPump p : pumps) {

            double openTime = p.openedAtDay * config.Config.MINUTES_IN_DAY;

            double workedTime = simulationTime - openTime;

            double load = (p.totalBusyTime / workedTime) * 100;

            System.out.println(
                    "Колонка #" + p.id +
                            " : " + round(load) + "%"
            );

        }

    }

    private double round(double v) {
        return Math.round(v * 10.0) / 10.0;
    }

}