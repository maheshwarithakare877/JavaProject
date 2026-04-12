package javaPracticeProgram;

public class LargestOfThree {
    public static void main(String[]arg)
    {
        int a=10,b=20,c=50;
        if(a>b&&a>c)
            System.out.println(a);
       else if(b>c)
            System.out.println(b);
        else
            System.out.println(c);
    }
}
