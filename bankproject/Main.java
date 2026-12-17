import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static Bank bank;

    public static void main(String[] args) {
        while (bank == null) {
            try {
                bank = new Bank(ask("Enter the bank name: "));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        boolean running = true;
        while (running) {
            printMenu();
            String choice = ask("Choose an option: ");
            try {
                switch (choice) {
                    case "1" -> register();
                    case "2" -> deposit();
                    case "3" -> withdraw();
                    case "4" -> transfer();
                    case "5" -> checkBalance();
                    case "6" -> removeAccount();
                    case "0" -> running = false;
                    default -> System.out.println("Please choose a number from the menu.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid whole number");
            } catch (IllegalArgumentException | InvalidAmountException
                     | InsufficientFundsException | InvalidPinException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== " + bank.getName() + " ===");
        System.out.println("1. Register customer");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Check balance");
        System.out.println("6. Remove account");
        System.out.println("0. Exit");
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int askNumber(String prompt) {
        return Integer.parseInt(ask(prompt).trim());
    }

    private static void register() {
        String firstName = ask("First name: ");
        String lastName = ask("Last name: ");
        String pin = ask("Choose a 4-digit PIN: ");
        System.out.println("Created: " + bank.registerCustomer(firstName, lastName, pin));
    }

    private static void deposit() {
        int number = askNumber("Account number: ");
        bank.deposit(number, askNumber("Amount to deposit: "));
        System.out.println("Deposit complete.");
    }

    private static void withdraw() {
        int number = askNumber("Account number: ");
        int amount = askNumber("Amount to withdraw: ");
        bank.withdraw(number, amount, ask("PIN: "));
        System.out.println("Withdrawal complete.");
    }

    private static void transfer() {
        int from = askNumber("From account number: ");
        int to = askNumber("To account number: ");
        int amount = askNumber("Amount to transfer: ");
        bank.transfer(from, to, amount, ask("PIN: "));
        System.out.println("Transfer complete.");
    }

    private static void checkBalance() {
        int number = askNumber("Account number: ");
        System.out.println("Balance: " + bank.checkBalance(number, ask("PIN: ")));
    }

    private static void removeAccount() {
        int number = askNumber("Account number: ");
        bank.removeAccount(number, ask("PIN: "));
        System.out.println("Account removed.");
    }
}
