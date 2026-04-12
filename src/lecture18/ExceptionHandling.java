package lecture18;

public class ExceptionHandling
{
    //divided by zero exception
    public static void main(String[]arg)
    { try {
        int a = 10;
        int b = 0;
        int c = a / b; //exception
        System.out.println(c);

    }
    catch (ArithmeticException e)
    {
        System.out.println("Can not Divided by zero");
    }

    }
}
