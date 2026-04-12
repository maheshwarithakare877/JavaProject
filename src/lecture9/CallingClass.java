package lecture9;

import static lecture9.LinerSortWithFunction.linerSort;

public class CallingClass {
    public static void main(String []arg)
    {
        BubbleShortWithFunction b=new BubbleShortWithFunction();
        System.out.print(" \n Array shorted in Ascending order  :  ");
        BubbleShortWithFunction.shorting();//calling static method
        System.out.print(" \n Array shorted in Descending order  :  ");
        b.arrangeNumber(); //calling non- static method

        int[]arr={6,8,9,0,4};
        int index= linerSort(arr,9);
        System.out.print("\n Index found = "+index);
    }
}
