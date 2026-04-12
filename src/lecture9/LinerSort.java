package lecture9;

public class LinerSort
{
    public static void main(String[]arg)
{


    int[]arr={7,3,9,1,10,30};
    int target=9;
    int n=arr.length;
        int index=-1;
    for(int i=0;i<n;i++)
    {
        if(arr[i]==target)
        {
            index=i;
            break;
        }

    }
System.out.println("Target Value 9 found at index =  "+index);
}
}
