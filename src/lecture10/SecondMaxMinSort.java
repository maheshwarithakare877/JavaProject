package lecture10;

import java.util.Arrays;

public class SecondMaxMinSort
{
    public static void main(String[]arg)
    {
        //without function
        int[] arr = {85, 12, 65, 44, 37};
        Arrays.sort(arr);
        System.out.println("2nd min ="+arr[1]);
        System.out.println("2nd Max ="  +arr[arr.length-2]);
    }

}
