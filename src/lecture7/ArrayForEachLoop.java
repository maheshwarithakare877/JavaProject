package lecture7;

public class ArrayForEachLoop
{
    public static void main(String[]arg)
    {
        int[]number={5,6,7,8,6,3};
        System.out.println("For Each Loop");
                for(int num:number)
        {
           System.out.println("Element from array= "+num);
        }
    }
}
