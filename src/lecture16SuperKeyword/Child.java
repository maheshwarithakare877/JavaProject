package lecture16SuperKeyword;

public class Child extends Parent
{

    int x=20;
    void show()
    {
        System.out.println(super.x); // call Parent class variable x=10
        super.display(); // call parent class method
        System.out.println("Child Class Method");
    }
    Child()
    {
        super();//call Parent class Constructor
        System.out.println("Child Class Constructor");

    }
}
