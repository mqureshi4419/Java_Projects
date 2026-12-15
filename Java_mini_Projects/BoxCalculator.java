public class BoxCalculator {

    public static void main(String[] args) {
        
        int notebooks = 137;
        int boxCapacity = 12;

        int fullBoxes = notebooks / boxCapacity;
        int leftOver = notebooks % boxCapacity;

        System.out.println("Full boxes: " + fullBoxes);
        System.out.println("Leftover notebooks: " + leftOver);


    }
    
}
