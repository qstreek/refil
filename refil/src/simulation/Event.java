package simulation;

import model.Car;
import model.FuelPump;

public class Event implements Comparable<Event> {

    public double time;

    public EventType type;

    public Car car;

    public FuelPump pump;

    public Event(double time, EventType type) {
        this.time = time;
        this.type = type;
    }

    @Override
    public int compareTo(Event o) {
        return Double.compare(this.time, o.time);
    }

}