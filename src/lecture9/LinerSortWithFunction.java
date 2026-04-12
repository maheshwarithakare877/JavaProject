package lecture9;

public class LinerSortWithFunction
{
    static int linerSort(int[] arr, int target)
    {
        for(int i=0;i<arr.length;i++) {
            if (arr[i] == target)
                return i;
        }
        return -1;
    }
    /*
    public static void main(String[]arg)
    {

        int[]arr={6,8,9,0,4};
       int index= linerSort(arr,9);
        System.out.print("Index found = "+index);

    }

     */
}
