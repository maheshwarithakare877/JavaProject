package lecture12;

public class Car
{
    String brand;
    int price;

    Car()
    {
        brand="unknown";
        price=0;
        System.out.println("No argument Constructor :");

    }
    Car(String a,int b)
    {
        brand=a;
        price=b;
        System.out.println("Parameterize Constructor :");
    }
    void display()
    {
        System.out.println(" Brand Of the car ="+brand);
        System.out.println(" Price of the Car ="+price);
    }
    public static void main(String[]arg)
    {
        Car c1=new Car();
        c1.display();
        Car c2=new Car("Toyota",1000);

        c2.display();
    }
}
