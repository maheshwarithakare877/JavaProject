package lecture14;

public class Calculator
{
//1.diff number of argument
    public int add(int a,int b)
    {
        return a+b;
    }
    public int add(int a,int b,int c)

    {
        return a+b+c;
    }
    //2.diff data type
    public double add(double a,double b)
    {
        return  a+b;
    }
    //3.diff sequence
    public void show(String name,int id)
    {
        System.out.println("Name = "+name  +"  , " +"ID = "+id);
    }
    public void show(int id,String name)
    {
        System.out.println("Id = "+id + " ,  " +"Name = "+name);
    }
    //Can overload main method
    public static void main(String[]arg)
    {
        Calculator c=new Calculator();
        System.out.println("sum of 2 integer number = "+c.add(2,3));
        System.out.println("sum of 3 integer number = "+c.add(5,4,1));
        System.out.println("sum of 2 decimal number = "+c.add(5.2,3.5));
        c.show("Mahi",28);
        c.show(30,"Raghav");

    }
    public static void main(int[]arg)
    {
        System.out.println("overloading main method");
    }
}
