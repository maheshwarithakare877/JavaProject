package lecture17;

public class StringHandling
{ public static void main(String[]arg) {
    String s1 = "Hello"; //using String Literal
    String s="hello";
    String s2= new String("Java");//using new keyword
System.out.println("String ="+s1);
System.out.println("String ="+s2);
//Find length of string
    System.out.println("Length of S1:"+s1.length());
    System.out.println("Length of S2 :"+s2.length());
    //Convert Lowercase & UpperCase
    System.out.println(s1.toUpperCase());
    System.out.println(s2.toUpperCase());
    System.out.println(s1.toLowerCase());
    System.out.println(s2.toLowerCase());
    //Compare Two String
    System.out.println(s1.equals(s2));
    System.out.println(s1.equalsIgnoreCase(s2));
    System.out.println(s1.equals(s));
    System.out.println(s1.equalsIgnoreCase(s));
    //count Character in String
    System.out.println("Characters :"+s1.length());
    System.out.println("Characters :"+s2.length());
    //concat
    s1.concat("Test");
    System.out.println(s1);
    //charAt
    System.out.println(s.charAt(1));
    //trim
    System.out.println(s.trim());
}

}
