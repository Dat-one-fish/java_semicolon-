import java.util.Scanner;

public class CreditCardValidator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a credit card number: ");
        String number = input.next();

        if (number.length() < 13 || number.length() > 16) {
            System.out.println("A card number must have 13 to 16 digits.");
        } else {
            String type = "Unknown";
            if (number.startsWith("4")) {
                type = "Visa";
            } else if (number.startsWith("5")) {
                type = "MasterCard";
            } else if (number.startsWith("37")) {
                type = "American Express";
            } else if (number.startsWith("6")) {
                type = "Discover";
            }
            System.out.println("Card type: " + type);

            int sum = 0;
            boolean doubleIt = false;
            for (int i = number.length() - 1; i >= 0; i--) {
                int digit = number.charAt(i) - '0';
                if (doubleIt) {
                    digit = digit * 2;
                    if (digit > 9) {
                        digit = digit - 9;
                    }
                }
                sum = sum + digit;
                doubleIt = !doubleIt;
            }

            if (sum % 10 == 0) {
                System.out.println("Status: Valid");
            } else {
                System.out.println("Status: Invalid");
            }
        }
    }
}
