package lecture15InterFace;

public class Bike implements Vehicle
{
    @Override
    public int tire()
    {
        return 2;
    }

    @Override
    public void start()
    {
       System.out.println("Bike Start With kick");
    }

    @Override
    public void stop()
    {
      System.out.println("Bike Stop with hand break");
    }
}
