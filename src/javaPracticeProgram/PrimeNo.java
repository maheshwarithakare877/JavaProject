package javaPracticeProgram;

public class PrimeNo {
    public static void main(String[] arg) {
        int n = 7,count=0;
        for (int i=1;i<=n;i++)
        {
            if(n%i==0)
                count++;
        }
        if (count==2) {
            System.out.println("No is Prime");
        }
        else
            System.out.println("Number iis not prime");
    }
}