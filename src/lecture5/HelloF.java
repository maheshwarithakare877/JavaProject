package lecture5;

public class HelloF {
    public static void printFibonacci(int n)
    {
        int a = 0, b = 1; // first two numbers
        System.out.print("Fibonacci series: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }

    public static void main(String[] args) {
        int n = 10; // number of terms
        printFibonacci(n); // call the function
    }

}
