package model;

public class Car {

    public int id;
    public boolean inQueue = false;

    public double tankCapacity;
    public double fuelLevel;
    public double desiredFuel;

    public double arrivalTime;
    public double startServiceTime;
    public double endServiceTime;

    public double waitTime() {
        return startServiceTime - arrivalTime;
    }

    public double serviceTime() {
        return endServiceTime - startServiceTime;
    }

}