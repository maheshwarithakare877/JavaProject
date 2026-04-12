package lecture7;

public class ArrayDeletingElement
{
    public static void main(String[]arg) {
        int[] studentRollNo = new int[10];
        for (int i = 0; i < studentRollNo.length; i++)
        {
            studentRollNo[i] = 10 + i;

        }
        for (int i = 2; i < studentRollNo.length-1; i++)
        {
            studentRollNo[i] = studentRollNo[i + 1];
        }
        for(int i=0;i<studentRollNo.length;i++) {

            System.out.println(+studentRollNo[i]);
        }
    }

}
