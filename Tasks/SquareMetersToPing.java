import java.util.Scanner;

public class SquareMetersToPing {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter measurement in square meters:");
        double squareMeters = input.nextDouble();
        
        double squareMetersToPing = squareMeters * 0.3025;
        
        System.out.println(squareMeters + " square meters is " + squareMetersToPing + " ping");
    }
}
