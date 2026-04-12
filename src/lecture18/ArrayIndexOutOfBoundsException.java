package lecture18;

public class ArrayIndexOutOfBoundsException
{
    //Array Index Exception
    public static void main(String[]arg) {
        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[5]);
        }
        catch (java.lang.ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Invalid array index");
        }
    }
}
