public class FuelCostCalculator {

    public static void main(String[] args) {
        
        // FuelCostCalculator

        int distance = 175;
        int milesPerGallon = 20;
        double gasPrice = 3.60;
        char currency = '$';

        double gallonsNeeded = distance / (double) milesPerGallon;
        double fuelCost = gallonsNeeded * gasPrice;

        System.out.println("Gallons needed: " + gallonsNeeded);
        System.out.println("Estimated fuel cost: " + currency + fuelCost);

    }
    
}
