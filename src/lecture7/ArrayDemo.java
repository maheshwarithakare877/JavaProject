package lecture7;

public class ArrayDemo
{
    public static void main(String[]arg)
    {
        int[]studentId=new int[10];
        for(int i=0;i<studentId.length;i++)
        {
            studentId[i]=10+i;
        }
        for(int i=0;i<studentId.length;i++)
        {
            System.out.println(i+" indexing data = "+studentId[i]);
        }

    }
}
