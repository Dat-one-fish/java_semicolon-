import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number");
        int number = scanner.nextInt();
        int divisor = 2;
        
        while (number != 1) {
            if ((number % divisor) != 0) {
                divisor = divisor + 1;
            } else {
                number = number / divisor;
                System.out.print("prime factors = " + divisor);
            }
        }
    }
}
