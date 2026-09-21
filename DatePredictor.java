import java.util.Scanner;

public class DatePredictor {
    public static void main(String[] args) {
        Scanner inputCollector = new Scanner(System.in);
        
        System.out.print("How many days from now ");
        int days = inputCollector.nextInt();
        
        int sum = days % 7;
        
        if (sum == 0) {
            System.out.printf("%d days from now is monday", days);
        }
        if (sum == 1) {
            System.out.printf("%d days from now is Tuesday", days);
        }
        if (sum == 2) {
            System.out.printf("%d days from now is Wednesday", days);
        }
        if (sum == 3) {
            System.out.printf("%d days from now is Thursday", days);
        }
        if (sum == 4) {
            System.out.printf("%d days from now is Friday", days);
        }
        if (sum == 5) {
            System.out.printf("%d days from now is Saturday", days);
        }
        if (sum == 6) {
            System.out.printf("%d days from now is Sunday", days);
        }
    }
}
