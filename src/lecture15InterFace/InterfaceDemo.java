package lecture15InterFace;

public class InterfaceDemo
{
    public static void main(String[]arg)
    {
        Vehicle car=new Car();
        Vehicle bike=new Bike();
        System.out.println( "Car Tire=" +car.tire());
        car.start();
        car.stop();
        System.out.println("Bike Tire = " +bike.tire());
        bike.start();
        bike.stop();
    }
}
