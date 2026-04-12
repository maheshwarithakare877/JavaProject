package lecture16StaticKeyword;

public class StaticExample
{
    static int counter; //static variable
    static
    {
        //static block, run once when class  loads
        counter=100;
        System.out.println("Static block executed.\ncounter initialized to :"+counter);

    }
    static void incrementCounter() //static method
    {
        counter++;
        System.out.println("Counter incremented :"+counter);

    }
    public static void main(String[]arg)
    {
        StaticExample.incrementCounter();  //call static method without object
        System.out.println("Counter :"+StaticExample.counter);//Access static variable
    }
}
