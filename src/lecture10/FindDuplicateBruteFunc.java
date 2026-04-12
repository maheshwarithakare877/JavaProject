package lecture10;

public class FindDuplicateBruteFunc
{
    public static void findDuplicate(int[]arr)
    {
        System.out.print("Duplicate Element=");
        for(int i=0;i<=arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.print( " "+ arr[i]);
                    break;
                }
            }
        }
    }
    public static void main(String[]arg)
    {
        int []arr={20,55,88,33,11,66,20,88,11};
        findDuplicate(arr);
    }
}
