package lecture15;

public class Dog extends Animal
{
    String color ="Black";
    Dog()
    {
        super();//Animal constructor call
        System.out.println("Dog constructor call");

    }
    void display()
    {
        System.out.println("Dog Color =" +color);//own field
        System.out.println("Animal color="+super.color);//parent filed
    }
    void show()
    {
        super.display();//call parent method

    }

}
