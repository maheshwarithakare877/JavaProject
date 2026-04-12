package lecture5;

public class PrimeNumberWithF
{
    public void getPrime()
    {
        int num=19;
         boolean isPrime=true;
         for(int i=2;i<num;i++)
         {
             if (num % i == 0)
             {
                 isPrime = false;
                 break;
             }
         }
             if(isPrime)
             {
                 System.out.println("Number is prime");
             }
             else
             {
                 System.out.println("number is not prime");
             }
    }
    public static void main(String[]arg)
    {
        PrimeNumberWithF p=new PrimeNumberWithF();
        p.getPrime();
    }
}

