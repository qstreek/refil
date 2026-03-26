package model;

public class FuelPump {

    public int id;

    public double flowRate;

    public boolean busy = false;

    public Car currentCar;

    public int openedAtDay;

    public double totalBusyTime = 0;

    public FuelPump(int id, double flowRate, int openedAtDay) {
        this.id = id;
        this.flowRate = flowRate;
        this.openedAtDay = openedAtDay;
    }

    public void serve(Car car, double currentTime) {

        busy = true;

        currentCar = car;

        car.startServiceTime = currentTime;

        double serviceTime = car.desiredFuel / flowRate;

        car.endServiceTime = currentTime + serviceTime;

        double effectiveEnd = Math.min(car.endServiceTime, config.Config.SIMULATION_TIME);

        double effectiveServiceTime = Math.max(0, effectiveEnd - currentTime);

        totalBusyTime += effectiveServiceTime;

    }

    public void release() {

        busy = false;

        currentCar = null;

    }

}