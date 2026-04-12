package lecture15;

public class VehicleDemo
{
    public static void main(String[]arg)
    {
        Vehicle car=new Car();
        Vehicle bike=new Bike();
        car.displayTire();
        car.start();
        car.stop();

        bike.displayTire();
        bike.start();
        bike.stop();
    }
}
