public class variable {
    public static void main(String[] args) {
        
        // Variable = a resubale container for a value
        //            a variable behaves as if it was the value it contains

        // Primitive = simple valye stores directly in memory(stack)
        // Reference = memory address (stack) that points to the (heap)

        // Primitive vs Reference 
        //-------------------------
        //.  int          string
        //  double         array
        //.  char         object
        // boolean


        // Primitive
        

        // 2 steps to creating a variable
        // ------------------------------
        // 1. declaration ex. int age;
        // 2. assignment ex. int age = 30;

        int age = 30; 
        int year = 2025;
        int quantity = 1;

        System.out.println("The year is " + year);

        double price = 19;
        double gpa = 3.5;
        double temperature = -12.5;

        System.out.println("$" + price);

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        System.out.println(currency);

        // boolean - true or false

        boolean isStudent = true;
        boolean forSale = false;
        boolean isOnline = true;

        System.out.println(forSale);

        if(isStudent) {
            System.out.println("You are a student");
        }
        else{
            System.out.println("You are not a student");
        }
        

        // Reference

        String name = "Moe Codes";
        String food = "pizza";
        String email = "your@gmail.com";


        System.out.println("Hello " + name);
        System.out.println("Your fav food is: " + food);


        String sName = "Bro code";
        int gta = 6;
        double pi = 3.14159;
        char gender = 'M';;
        boolean isAdmin = true;



    }
}
