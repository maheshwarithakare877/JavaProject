package lecture18;

import java.io.FileReader;

public class ThrowsKeyWord
{
    static void readFile()throws Exception
    {
        FileReader fr=new FileReader("text.txt");
    }
    public static void main(String[]arg)
    {
        try

        {
            readFile();

        }
        catch (Exception e)
        {
            System.out.println("File is not found");
        }
    }
}