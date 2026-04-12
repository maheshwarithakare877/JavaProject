package lecture4;

public class ReverseNumberWithFunction
{
    public static int reverseNumber(int num)
    {
        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        int num = 9876;
        int reversed = reverseNumber(num);
        System.out.println("Reversed number (with function): " + reversed);
    }
}
