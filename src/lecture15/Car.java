package lecture15;

public  class Car extends Vehicle
{
    Car()
    {
        super(5);


    }

    @Override
    void start() {
        System.out.println("Car Start with the key Engine");
    }

    @Override
    void stop() {
        System.out.println("Car Stop with Break");
    }
}
