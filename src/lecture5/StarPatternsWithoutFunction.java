package lecture5;

public class StarPatternsWithoutFunction
{
    public static void main(String[] args)
    {
        int rows = 5;

        // Right-angle triangle
        System.out.println("Right-angle Triangle:");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Square
        System.out.println("\nSquare:");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
