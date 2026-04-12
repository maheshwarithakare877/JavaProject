package lecture11;

public class CommonElement
{
    public static void main(String[]arg)
    {
        int[]arr1={1,3,4,5,9};
        int[]arr2={3,4,8,5,2};
        for (int i=0;i< arr1.length;i++) {
            for (int j=0;j<arr2.length;j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + ",");
                }
            }
        }
    }
}
