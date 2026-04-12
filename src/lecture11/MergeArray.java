package lecture11;

import java.util.Arrays;

public class MergeArray
{
    public static void main(String[]arg)
    {
        int[]a={10,50,30,60,20};
        int[]b={100,40,70,90,80};
        int[]c=new int[a.length+b.length];//arr[]a+arr[]b=5+5=10
        for(int i=0;i<a.length;i++)
        {
            c[i]=a[i];
        }
        for (int i=0;i<b.length;i++)
        {
            c[a.length+i]=b[i];
        }
        Arrays.sort(c);
        for(int i=0;i<c.length;i++)
        {
            System.out.print( " "+c[i]);
        }
    }
}
