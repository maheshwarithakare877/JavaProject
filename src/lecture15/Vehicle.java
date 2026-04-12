package lecture15;

abstract class Vehicle
{
    int tire;
    Vehicle(int tire)
    {
        this.tire=tire;
    }
    abstract void start();
    abstract void stop();
    void displayTire()
    {
        System.out.println("Number of tire ="+tire);
    }
}
