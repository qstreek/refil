package config;

public class Config {

    public static final int SIMULATION_DAYS = 7;

    public static final int INITIAL_PUMPS = 2;
    public static final int MAX_PUMPS = 10;

    public static final double DEFAULT_FLOW_RATE = 0.01;

    public static final double QUEUE_THRESHOLD = 12.0;

    public static final double EXPANSION_DELAY_DAYS = 2.0;

    public static final double INITIAL_FUEL = 10000.0;
    public static final double MAX_FUEL_CAPACITY = 15000.0;

    public static final double DELIVERY_INTERVAL_HOURS = 24.0;
    public static final double DELIVERY_VOLUME = 10000.0;
    //public static final double DELIVERY_DURATION = 30.0;

    public static final long RANDOM_SEED = 42;

    public static final double MINUTES_IN_DAY = 1440.0;

    public static final double SIMULATION_TIME =
            SIMULATION_DAYS * MINUTES_IN_DAY;

}