import java.util.Scanner;

public class TimeConverter {
    public static void main(String[] args) {
        
        // TimeConverter

        Scanner scanner = new Scanner(System.in);

        int seconds;

        System.out.print("Enter total seconds: ");
        seconds = scanner.nextInt();

        int hours = seconds / 3600 ;
        int remSeconds = seconds % 3600;
        int minutes = remSeconds / 60;
        int totalSeconds = remSeconds % 60;

        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + minutes);
        System.out.println("Seconds: " + totalSeconds);
        

        scanner.close();



    }
}
