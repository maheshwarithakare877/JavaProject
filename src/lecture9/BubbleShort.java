package lecture9;

public class BubbleShort
{
    public static void main(String[]arg)
    {
        int[] arr = {6, 3, 9, 1, 5, 2};//

        int n=arr.length;

        for(int i=0;i<n-1;i++)
        {
            for (int j=0;j<n-1;j++)//descending without method
            {
                if(arr[j+1]>arr[j])
              {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
              }
            }

        }
        for(int val:arr)
        {
            System.out.print(val+"  ");
        }

    }







}
