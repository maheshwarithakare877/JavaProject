package lecture5;

public class StarPatternsWithFunction
{
    public static void printTriangle(int rows)
    {
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Function to print square
    public static void printSquare(int size) {
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args)
    {
        int n = 10;

        System.out.println("Right-angle Triangle:");
        printTriangle(n);

        System.out.println("\nSquare:");
        printSquare(n);
    }
}
