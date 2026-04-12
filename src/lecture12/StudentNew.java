package lecture12;

public class StudentNew
{
    String name;
    int age;


    StudentNew(String a,int b)
    {
        name=a;
        age=b;
        System.out.println("Parameterize Constructor");
    }
     void show()
     {
         System.out.print("Student Name = "+name +"\n" +"Student Age = "+age );
     }
     public static void main(String[]arg)
     {
         StudentNew sn=new StudentNew("Raghav",20);
         sn.show();
     }
}
