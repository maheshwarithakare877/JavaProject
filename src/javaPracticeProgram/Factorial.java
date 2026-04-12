package javaPracticeProgram;

public class Factorial {
    public static void main(String[]arg)
    {
        int n=4,fact=1;
        for (int i=1;i<=n;i++)

            fact*=i;

        System.out.println(fact);
    }
}
