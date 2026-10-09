import java.util.Scanner;

public class IntegerSwap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("enter first digit");
        int numberOne = scanner.nextInt();
        
        System.out.print("enter second digit");
        int numberTwo = scanner.nextInt();
        
        System.out.printf("before, numberOne was %d and number two = %d", numberOne, numberTwo);
        
        System.out.printf("After, numberOne became %d and number two = %d", numberTwo, numberOne);
    }
}
