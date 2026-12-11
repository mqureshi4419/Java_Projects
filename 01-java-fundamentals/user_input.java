import java.util.Scanner;

public class user_input {

    //class scanner - allow to accept user input

    public static void main(String[] args) {
        
        // Scanner scanner = new Scanner(System.in);

        // System.out.print("Enter your name: ");
        // String name = scanner.nextLine(); // read string of character

        // System.out.print("Enter your age: ");
        // int age = scanner.nextInt();

        // System.out.print("What is your gpa: ");
        // double gpa = scanner.nextDouble();

        // System.out.println("Are you a student? (true/false): ");
        // boolean isStudent = scanner.nextBoolean();

        // System.out.println("Hello " + name);
        // System.out.println("Your are " + age + " years old.");
        // System.out.println("Your gpa is: " + gpa);
        

        // if(isStudent){
        //     System.out.println("You are enrolled as a student");
        // }
        // else{
        //     System.out.println("You are NOT enrolled as a student");
        // }


        // scanner.close(); // if you don't close it lead to unexpected error


        // Calculate are of rectangle

        double width = 0;
        double height = 0;
        double area = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the width: ");
        width = scanner.nextDouble();

        System.out.print("Enter the height: ");
        height = scanner.nextDouble();

        area = width * height;

        System.out.println("The are is: " + area + "cm");



        scanner.close();

    }
    
}
