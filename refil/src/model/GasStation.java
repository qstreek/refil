package model;

import config.Config;

import java.util.*;

public class GasStation {

    public List<FuelPump> pumps = new ArrayList<>();

    public Queue<Car> queue = new LinkedList<>();

    public double fuelReserve = Config.INITIAL_FUEL;

    public double maxFuelCapacity = Config.MAX_FUEL_CAPACITY;

    public double lastDeliveryTime = 0;

    public int expansions = 0;

    private boolean expansionScheduled = false;

    public GasStation() {

        for (int i = 1; i <= Config.INITIAL_PUMPS; i++) {

            pumps.add(new FuelPump(i, Config.DEFAULT_FLOW_RATE, 0));

        }

    }

    public FuelPump findFreePump() {

        for (FuelPump pump : pumps) {

            if (!pump.busy) return pump;

        }

        return null;

    }

    public void openPump(double time) {

        if (pumps.size() >= Config.MAX_PUMPS) return;

        int day = (int) (time / Config.MINUTES_IN_DAY);

        FuelPump pump = new FuelPump(
                pumps.size() + 1,
                Config.DEFAULT_FLOW_RATE,
                day
        );

        pumps.add(pump);

        simulation.Logger.log(time, "Открытие колонки №" + pump.id);

        expansions++;

        expansionScheduled = false;

    }

    public boolean expansionScheduled() {
        return expansionScheduled;
    }

    public void setExpansionScheduled() {
        expansionScheduled = true;
    }

    public void deliverFuel() {

        fuelReserve = Math.min(
                fuelReserve + Config.DELIVERY_VOLUME,
                maxFuelCapacity
        );

    }

}