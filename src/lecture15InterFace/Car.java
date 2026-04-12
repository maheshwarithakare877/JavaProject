package lecture15InterFace;

public class Car implements Vehicle
{
    @Override
    public int tire()
    {
        return 4;
    }

    @Override
    public void start()
    {
        System.out.println("Car Start with Key Engine");

    }

    @Override
    public void stop()
    {
        System.out.println("Car Stop with break");

    }
}
