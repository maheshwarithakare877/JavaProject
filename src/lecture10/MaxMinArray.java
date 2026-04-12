package lecture10;

public class MaxMinArray
{
    public static void main(String[]arg)
    {
        int []arr={10,2,5,7,1,9};
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max) max=arr[i];
            if(arr[i]<min) min=arr[i];
        }
        System.out.println("Max = "+max);
        System.out.println("Min = "+min);
    }
}
