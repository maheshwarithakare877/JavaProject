package lecture5;

public class HelloP {
    public static void main(String[] args)
    {
        int n =15; // number of terms
        int a = 0, b = 1; // first two Fibonacci numbers

        System.out.print("Fibonacci series: ");

        for (int i = 1; i <= n; i++)
        {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }
}
