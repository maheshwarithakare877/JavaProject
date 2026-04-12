package lecture12;


class Student {

    // Variables (Data members)
    int id;
    String name;

    // Constructor
    Student(int i, String n)
    {
        id = i;
        name = n;
    }

    // Method
    void display()
    {
        System.out.println("Student Id: " + id);
        System.out.println("Student Name: " + name);
    }

    // Main method
    public static void main(String[] args)
    {

        // Object creation
        Student s1 = new Student(101, "Maheshwari");

        // Method call
        s1.display();
    }
}

