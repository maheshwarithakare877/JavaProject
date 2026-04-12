package lecture8;

import java.io.OptionalDataException;

public class ArrayMatrix
{
    public static void main(String[]arg) {
        //declaration
       // int[][] arr;
        //creation
        //arr = new int[2][3];
        //all in combine
        int[][] arr1 = {{10, 20}, {50, 40, 60}};
        for(int i=0;i<arr1.length;i++)
        {
            for(int j=0;j<arr1[i].length;j++)
            {
                System.out.print(arr1[i][j]+ "   ");
            }
            System.out.println();
        }


    }
}


