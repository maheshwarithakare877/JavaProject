package lecture10;

public class FirstDuplicate
{
    public static void main(String[]arg)
    {
        int[]arr={8,5,3,4,3,1,2,5};
        for(int i=0;i<arr.length;i++)
        {
            int temp=0;

            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.println("First Duplicate = " +arr[i]);
                    temp++;
                    break;
                }
            }
            if(temp>0) break;
        }
    }
}
