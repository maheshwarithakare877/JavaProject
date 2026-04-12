package lecture4;

public class WithFunctionFact
{
    public static int factorial(int n)
    {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args)
    {
        int n = 6;
        int result = factorial(n);
        System.out.println("Factorial of " + n + " is: " + result);
    }
}
