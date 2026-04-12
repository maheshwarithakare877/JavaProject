package lecture15;

public class Bike extends Vehicle
{
    Bike()
    {
        super(2);
    }

    @Override
    void start() {
        System.out.println("Bike start with kick");
    }

    @Override
    void stop() {
        System.out.println("Bike Stop With hand break");
    }
}
