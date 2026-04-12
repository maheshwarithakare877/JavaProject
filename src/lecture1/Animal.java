package lecture1;
public class Animal
{
    int leg= 4;
    String  name="Tommy";
    static int Eyes=2;  //static variable
    public void eat()   //non static method
    {
        System.out.println("Method1");
        System.out.println("Eating cookies");
        System.out.println("leg="+leg);
        System.out.println("name="+name);
    }
    public void dtails()
    {
        System.out.println("Method2");
        System.out.println("name="+name);

        System.out.println("leg="+leg);
        System.out.println("playing on the ground");
    }
    static public void run()   //Static method
    {
        System.out.println("animal runing");
    }
    public static void main(String[]args)
    {
        Animal a=new Animal();   //object of the class
        a.eat();        //calling Non static method by object
        a.dtails();
        Animal.run();   //calling static method by class name
       System.out.println("Eyes="+Animal.Eyes) ; //print static variable
         }

}
