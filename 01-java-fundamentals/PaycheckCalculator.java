import java.util.Scanner;

public class PaycheckCalculator {

    public static void main(String[] args) {
        
        // PaycheckCalculator

        Scanner scanner = new Scanner(System.in);

        String employeeName;
        int hours;
        double rate;
        double taxrate = 0.10;
        char currency = '$';

        System.out.print("Enter employee name: ");
        employeeName = scanner.nextLine();

        System.out.print("Hours worked: ");
        hours = scanner.nextInt();

        System.out.print("Hourly rate: ");
        rate = scanner.nextDouble();

        double grossPay = hours * rate;
        double tax = grossPay * taxrate ;
        double netPay = grossPay - tax;

        System.out.println("\nEmployee: " + employeeName);
        System.out.println("Gross Pay: " + currency + grossPay);
        System.out.println("Tax (10%): " + currency + tax);
        System.out.println("Net Pay: " + currency + netPay);


        scanner.close();

    }

    
}
