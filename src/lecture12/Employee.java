package lecture12;

public class Employee
{
    String name;
    int id;
    void display()
    {
        System.out.println("Name = "+name +"\n"+ " Id = "+id);
    }
    public static void main(String[]arg)
    {
        Employee emp=new Employee();//default constructor
        emp.display();
    }
}
