package lecture18;

public class FinallyBlock
{
    public static void main(String[]arg)
    {
        try{
            int x=5/0;
        }
        catch (Exception e)
        {
            System.out.println("Exception Handling");
        }
        finally {
            System.out.println("Finally Block Is Always Executed");
        }
    }
}
