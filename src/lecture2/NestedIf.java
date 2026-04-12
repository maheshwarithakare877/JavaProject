package lecture2;

public class NestedIf
{
    public static void main(String[]arg)
    {
        int age=20;
        if(age>0)   //outer if
        {
            if(age>=18)  //inner if
            {
                System.out.println("Eligible for voting");
            }

        }
    }
}
