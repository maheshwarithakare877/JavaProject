package lecture4;

public class PrintTable
{
    //without function
    public static void main(String[]arg)
    {
        int num=5;
        System.out.println("Table of 5:");
        for( int i=1;i<=10;i++)
        {

            System.out.println(num+ "*"+i +  "=" +(num*i));

        }
    }
}
