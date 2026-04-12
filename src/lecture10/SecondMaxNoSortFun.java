package lecture10;

public class SecondMaxNoSortFun
{
    public static int findSecondMax(int[]arr)
    {
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]>max)
            {
                secondMax=max;
                max=arr[i];
            }
            else if(arr[i]>secondMax && arr[i]!=max)
            {
                secondMax=arr[i];
            }
        }
        return secondMax;
    }
    public static void main(String[]arg)

    {
        int[]arr={4,2,1,9,7,6,10};
       int secondMax= findSecondMax(arr);
       System.out.println("2nd Max =  "+secondMax);
    }

}
