package lecture9;

public class BubbleShortWithFunction {
   public static void shorting()  //assending order
    {
        int[] arr = {20, 90, 40, 10, 80};
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        } for(int val1:arr)
    {
        System.out.print( val1 + " ");
    }
    }
    void arrangeNumber() {
        int[] arr1 = {3, 9, 1, 5, 2};
        int n1 = arr1.length;
        for (int i = 0; i < n1 - 1; i++) {
            for (int j = 0 ;j < n1 - 1; j++) {
                if (arr1[j + 1] > arr1[j]) {
                    int temp1 = arr1[j];
                    arr1[j] = arr1[j + 1];
                    arr1[j + 1] = temp1;
                }
            }
        }
        for(int val:arr1)
        {
            System.out.print(  val +" ");
        }
    }
   /* public static void main(String[]arg)
    {

        BubbleShortWithFunction b=new BubbleShortWithFunction();
        System.out.print(" \n Array shorted in Ascending order  :  ");
         b.shorting();
         System.out.print(" \n Array shorted in Descending order  :  ");
         b.arrangeNumber();
    }
       */
}
