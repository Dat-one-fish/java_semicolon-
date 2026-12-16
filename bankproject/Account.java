import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Bank bank = null;
        while (bank == null) {
            try {
                System.out.print("Enter the bank name: ");
                String bankName = scanner.nextLine();
                bank = new Bank(bankName);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        boolean running = true;
        while (running) {
            printMenu(bank);
            try {
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        createAccount(bank, scanner);
                        break;
                    case 2:
                        showAccounts(bank);
                        break;
                    case 3:
                        deposit(bank, scanner);
                        break;
                    case 4:
                        withdraw(bank, scanner);
                        break;
                    case 5:
                        transfer(bank, scanner);
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose a number from the menu.");
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Error: Please enter a number");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void printMenu(Bank bank) {
        System.out.println();
        System.out.println("=== " + bank.getName() + " ===");
        System.out.println("1. Create account");
        System.out.println("2. Show all accounts");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("0. Exit");
    }

    private static void createAccount(Bank bank, Scanner scanner) {
        System.out.print("Owner name: ");
        String ownerName = scanner.nextLine();
        System.out.print("Starting balance: ");
        double startingBalance = scanner.nextDouble();
        scanner.nextLine();
        Account account = bank.createAccount(ownerName, startingBalance);
        System.out.println("Created: " + account);
    }

    private static void showAccounts(Bank bank) {
        if (bank.getAccounts().isEmpty()) {
            System.out.println("There are no accounts yet.");
        }
        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }
    }

    private static void deposit(Bank bank, Scanner scanner) {
        System.out.print("Account number: ");
        int accountNumber = scanner.nextInt();
        System.out.print("Amount to deposit: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        Account account = bank.findAccount(accountNumber);
        account.deposit(amount);
        System.out.println("Done: " + account);
    }

    private static void withdraw(Bank bank, Scanner scanner) {
        System.out.print("Account number: ");
        int accountNumber = scanner.nextInt();
        System.out.print("Amount to withdraw: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        Account account = bank.findAccount(accountNumber);
        account.withdraw(amount);
        System.out.println("Done: " + account);
    }

    private static void transfer(Bank bank, Scanner scanner) {
        System.out.print("From account number: ");
        int fromNumber = scanner.nextInt();
        System.out.print("To account number: ");
        int toNumber = scanner.nextInt();
        System.out.print("Amount to transfer: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        bank.transfer(fromNumber, toNumber, amount);
        System.out.println("Transfer complete.");
        System.out.println(bank.findAccount(fromNumber));
        System.out.println(bank.findAccount(toNumber));
    }
}
