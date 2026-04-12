package lecture19;
import java.io.*;
public class FileCreateDemo
{
    public static void main(String[]arg)throws IOException
    {
        File f = new File("D:\\test\\basic\\Demo.txt");
        if(f.createNewFile())
        {
            System.out.println("File created Successfully");
        }
        else
        {
            System.out.println("File already exists");
        }
        FileOutputStream fi = new FileOutputStream("D:\\test\\basic\\Demo.txt");
        fi.write(66);
        fi.write(32);
        fi.write(10);
        System.out.println("Write data successfully");
        FileInputStream fo = new FileInputStream("D:\\test\\basic\\Demo.txt");

        int i =fo.read();
        System.out.println("Data read Successfully "+(char)i);

        String s = "Hello How Are You";
        byte[]b=s.getBytes();
        fi.write(b);
        System.out.println("String Write Successfully");
        int j=0;
        while ((j= fo.read())!=-1)
        {
            System.out.print((char)j);
        }
    }
}
