package lecture10;

public class SecondMaxNoSort
{
    public static void main(String[]arg)
    {
        int[]arr={20,50,10,80,30};
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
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
        System.out.println("2na Maximum = "+secondMax);
    }
}
