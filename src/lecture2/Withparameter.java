package lecture2;

public class Withparameter
{
    public void login(String a,String b)
    {
        System.out.println("Enter user name="+a);
        System.out.println("Enter password="+b);

    }
    public static void main(String[]arg)
    {
        Withparameter w=new Withparameter();
        w.login("mahi@gmail.com","123456");
        System.out.println("Enter user name and password successfully");

    }
}
