package lecture3;

public class ContinueTest
{
    public static void main(String[]arg)
    {
        for(int i=1;i<=7;i++)
        {
            if(i==5)
            {
                continue;
            }System.out.println("Element is found="+i);
        }
    }
}
