import java.util.Scanner;

public class DeliveryCalculator {

    //DeliveryCalculator

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double distance;
        double perMiles = 2.50;
        char currency = '$';

        System.out.print("Enter distance of the delivery: ");
        distance = scanner.nextDouble();

        double total = distance * perMiles;

        System.out.println("\nDistance: " + distance);
        System.out.println("Total: " + currency + total);


        scanner.close();
    }
    
}
