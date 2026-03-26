package simulation;

import config.Config;
import model.*;
import stats.Statistics;

public class Simulation {

    private EventQueue events = new EventQueue();

    private GasStation station = new GasStation();

    private CarGenerator generator =
            new CarGenerator(Config.RANDOM_SEED);

    private Statistics stats = new Statistics();

    private double currentTime = 0;

    public void run() {

        double firstArrival = generator.generateInterval(0);

        events.add(new Event(firstArrival, EventType.CAR_ARRIVAL));

        events.add(new Event(
                Config.DELIVERY_INTERVAL_HOURS * 60,
                EventType.FUEL_DELIVERY
        ));

        while (!events.isEmpty()
                && currentTime < Config.SIMULATION_TIME) {

            Event e = events.poll();

            currentTime = e.time;

            switch (e.type) {

                case CAR_ARRIVAL:
                    handleArrival();
                    break;

                case SERVICE_END:
                    handleServiceEnd(e);
                    break;

                case FUEL_DELIVERY:
                    handleDelivery();
                    break;

                case PUMP_OPEN:
                    station.openPump(currentTime);
                    break;

                case LEAVE_QUEUE:
                    handleLeaveQueue(e);
                    break;
            }

        }

        stats.print(station.pumps, Config.SIMULATION_TIME);

    }

    private void handleArrival() {

        Car car = generator.generateCar(currentTime);

        stats.arrived++;

        if (station.fuelReserve < car.desiredFuel) {

            Logger.log(currentTime, "Конец топлива на АЗС");
            Logger.log(currentTime, "Машина №" + car.id + " не обслужена");

            stats.refused++;

        } else {

            FuelPump pump = station.findFreePump();

            if (pump != null) {

                pump.serve(car, currentTime);

                Event end = new Event(
                        car.endServiceTime,
                        EventType.SERVICE_END
                );

                end.pump = pump;

                events.add(end);

            } else {

                station.queue.add(car);
                car.inQueue = true;

                stats.updateQueue(station.queue.size());

                Event leaveEvent = new Event(
                        currentTime + Config.QUEUE_THRESHOLD,
                        EventType.LEAVE_QUEUE
                );

                leaveEvent.car = car;

                events.add(leaveEvent);

            }

        }

        double next =
                currentTime + generator.generateInterval(currentTime);

        events.add(new Event(next, EventType.CAR_ARRIVAL));

    }

    private void handleServiceEnd(Event e) {

        FuelPump pump = e.pump;

        Car car = pump.currentCar;

        station.fuelReserve -= car.desiredFuel;

        stats.record(car);

        stats.updateFuel(station.fuelReserve);

        pump.release();

        while (!station.queue.isEmpty()) {

            Car next = station.queue.poll();

            next.inQueue = false;

            pump.serve(next, currentTime);

            Event end = new Event(
                    next.endServiceTime,
                    EventType.SERVICE_END
            );

            end.pump = pump;

            events.add(end);

            break;

        }

    }

    private void handleDelivery() {

        Logger.log(currentTime, "Доставка топлива");

        station.deliverFuel();

        stats.deliveries++;

        double next =
                currentTime +
                        Config.DELIVERY_INTERVAL_HOURS * 60;

        events.add(new Event(next, EventType.FUEL_DELIVERY));

    }
    private void handleLeaveQueue(Event e){

        Car car = e.car;

        if (!car.inQueue) return;

        station.queue.remove(car);

        Logger.log(currentTime, "Машина №" + car.id + " уехала из-за долгого ожидания.");

        stats.refused++;

        if (!station.expansionScheduled()){

            station.expansionScheduled();

            double openTime = currentTime + Config.EXPANSION_DELAY_DAYS * Config.MINUTES_IN_DAY;

            events.add(new Event(openTime, EventType.PUMP_OPEN));

        }
    }

}