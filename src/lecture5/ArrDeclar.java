package lecture5;

public class ArrDeclar
{
    int a=10;
    int b=2;
    public void div()
    {
        int c=a/b;
        System.out.println(+c);
        int d=a%b;
        System.out.print("div="+d);
    }
    public static void main(String[]arg)
    {
        ArrDeclar a=new ArrDeclar();
        a.div();
    }
}
