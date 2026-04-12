package lecture11;

import java.util.Arrays;

public class MergeArrayWithFun
{
    public void mergeFun()
    {
        int[]a={5,8,6,10,2};
        int[]b={9,3,7,4,1};
        int[]c=new int[a.length+ b.length];
        for (int i=0;i<a.length;i++)
        {
            c[i]=a[i];
        }
        for (int i=0;i<b.length;i++)
        {
            c[a.length+i]=b[i];
        }
        Arrays.sort(c);
        for (int i=0;i< c.length;i++)
        {
            System.out.print( +c[i] +"  ");
        }
    }
    public static void main(String[]arg)
    {
        MergeArrayWithFun m=new MergeArrayWithFun();
        System.out.println("New Merge Array :");
        m.mergeFun();
    }
}
