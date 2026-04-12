package lecture18;

public class MultipleCatch
{
    public static void main(String[]arg){
        try
        {
            int a= 10 / 0;
        }
    catch (ArithmeticException e)
    {
       System.out.println("Arithmetic Exception Occurred");
    }
        catch (Exception e)
        {
            System.out.println("Genral Exception Occurred");
        }
    }
}
