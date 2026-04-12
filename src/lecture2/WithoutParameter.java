package lecture2;

public class WithoutParameter
{
    int a=50;
    int b=20;

   public void sum()
    {   //int a=10;
       // int b=20;
        int add=a+b;
        System.out.println("Addition="+add);
    }
    public static void main(String[]args)
    {
        WithoutParameter w=new WithoutParameter();
        w.sum();
    }
}
