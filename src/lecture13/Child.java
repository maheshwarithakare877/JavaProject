package lecture13;



    class Child extends Parent
    {

        int b = 20;

        void display() {
            System.out.println("This is Child class method");
            System.out.println("Value of b: " + b);
        }

        public static void main(String[] args) {

            // Create object of Child class
            Child obj = new Child();

            // Access Parent class method
            obj.show();

            // Access Child class method
            obj.display();
        }
    }


