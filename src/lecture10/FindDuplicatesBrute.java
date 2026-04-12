package lecture10;

public class FindDuplicatesBrute
{
    public static void main(String[]arg)
    {
        int []arr={5,4,9,1,2,5,9};
        System.out.println("Duplicate");
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
