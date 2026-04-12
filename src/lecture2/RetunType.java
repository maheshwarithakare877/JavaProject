package lecture2;

public class RetunType
{
    static void sub()  //without return type
    {
        int x=90;
        int y=30;
        int sub=x-y;
        System.out.println("Sub="+sub);

    }
    static int mul()
    {    int a=5;
        int b=20;
        int result=a*b;
        return result;
       // System.out.println("mul="+result);
    }
    public static void main(String[]arg)
    {
        RetunType.sub();
        RetunType r=new RetunType();
        int result=r.mul();
        System.out.println("mul="+result);


       // r.sub();

    }
}
