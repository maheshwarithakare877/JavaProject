package lecture10;

public class FirstDuplicateWithFunc
{
    public static void firstDuplicate(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int temp=0;
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.println("1st Duplicate = "+arr[i]);
                    temp++;
                    break;
                }
            }
            if(temp>0)break;
        }
    }
    public static void main(String[]arg)
    {
        int[]arr={10,50,80,60,50};
        firstDuplicate(arr);
    }
}
