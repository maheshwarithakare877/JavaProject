package lecture4;

public class PrintTableWithF
{     //with function
    public void table(int num)
    {

        for(int i=1;i<=10;i++)
        {
            int number=num*i;
            System.out.println(num +   "*"  +i +  "="  +number);

        }
    }
    public static void main(String[]arg)
    {
        PrintTableWithF a=new PrintTableWithF();
        System.out.println("TAble of 10");
        a.table(10);
        System.out.println("Table of 5");
        a.table ( 5);
    }
}
