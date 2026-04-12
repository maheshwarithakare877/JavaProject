package lecture5;

public class PrimeNumber {
    public static void main(String[] arg) {
        int num = 15;
        boolean isPrime = true;
        for (int i = 2; i < num; i++)
        {
            if (num % i == 0)
            {
                isPrime = false;
                break;
            }
        }
           /* if (isPrime)
            {
                System.out.println("This is a prime number");
            }
            else
            {
                System.out.println("Not a prime number");
            }
            /*

            */


        System.out.println(isPrime ? "it is prime number" : "it is not a prime number");
    }
}



