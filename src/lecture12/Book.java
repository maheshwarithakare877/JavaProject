package lecture12;

public class Book
{
    String title;
    int page;

    //No argument Constructor
    Book()
    {
        title="Java";
        page=100;
        System.out.println("No-argument Constructor : ");

    }
    void display()
    {
        System.out.print("Title of book = "+title +"\n" +" Page of Book = "+page);
    }
    public static void main(String[]arg)
    {
        Book b=new Book();
        b.display();
    }

}
