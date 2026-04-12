package lecture10;

import java.util.Arrays;

public class SecondMaxMinWithFunc

{
    public static void findSecondMaxMin(int[]arr)
    {
        Arrays.sort(arr);
        System.out.println("2nd Min = "+arr[1]);
        System.out.println("2nd Max = "+arr[arr.length-2]);


    }
    public static  void main(String[]arg)
    {
        int[] arr ={5,8,3,2,4};
        findSecondMaxMin(arr);
    }
}
