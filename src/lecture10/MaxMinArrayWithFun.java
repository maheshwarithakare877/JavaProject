package lecture10;

public class MaxMinArrayWithFun
{
    public static void findMaxMin(int[]arr)
    {

        int max=arr[0];
        int min=arr[0];
        for(int i=1;i< arr.length;i++){
            if (arr[i] < max) max = arr[i];
            if (arr[i]> min) min = arr[i];
        }
        System.out.println("Maximum = "+max);
        System.out.println("Minimum = "+min);
    }
    public static void main(String[]arg)
    {
        int[] arr={20,60,80,10,30,90};
        findMaxMin(arr);

    }
}
