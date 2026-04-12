package javaPracticeProgram;

public class ReversNo {
public static void main(String[]arg)
{
    int n=456,rev=0;
    while(n!=0)
    {
        rev =rev*10+n%10;
        n/=10;
    }
    System.out.println(rev);
}
}