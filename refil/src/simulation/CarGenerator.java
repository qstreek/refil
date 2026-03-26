package simulation;

import model.Car;

import java.util.Random;

public class CarGenerator {

    private Random random;

    private int nextId = 1;

    public CarGenerator(long seed) {
        random = new Random(seed);
    }

    public Car generateCar(double time) {

        Car car = new Car();

        car.id = nextId++;

        double[] tanks = {40, 50, 60, 70, 80};

        car.tankCapacity = tanks[random.nextInt(tanks.length)];

        car.fuelLevel =
                car.tankCapacity * (0.1 + random.nextDouble() * 0.8);

        double maxFuel = car.tankCapacity - car.fuelLevel;

        car.desiredFuel = 5 + random.nextDouble() * (maxFuel - 5);

        car.arrivalTime = time;

        return car;

    }

    public double generateInterval(double time) {

        double hour = (time % 1440) / 60;

        double lambda;

        if (hour < 6) lambda = 0.03;
        else if (hour < 10) lambda = 0.25;
        else if (hour < 16) lambda = 0.12;
        else if (hour < 20) lambda = 0.30;
        else lambda = 0.08;

        double u = random.nextDouble();

        return -Math.log(u) / lambda;

    }

}