package javaPracticeProgram;

public class PalindromeNo {
 public static void main(String[]arg)
 {
     int n=121,temp=n,rev=0;
     while (n!=0)
     {
         rev=rev*10+n%10;
         n/=10;
     }
     if (temp==rev)
     {
         System.out.println("Number is palimdrome");
     }
     else
     {
         System.out.println("No is not Palimdrome");
     }
 }
}

