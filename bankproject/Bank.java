import java.util.ArrayList;
import java.util.List;

public class Bank {

    private final String name;
    private final List<Account> accounts = new ArrayList<>();
    private int nextAccountNumber = 1001;

    public Bank(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Bank name cannot be empty");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public List<Account> getAccounts() {
        return List.copyOf(accounts);
    }

    public Account createAccount(String ownerName, double startingBalance) {
        Account account = new Account(nextAccountNumber, ownerName, startingBalance);
        accounts.add(account);
        nextAccountNumber++;
        return account;
    }

    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        throw new IllegalArgumentException("Account not found: " + accountNumber);
    }

    public void transfer(int fromNumber, int toNumber, double amount) {
        if (fromNumber == toNumber) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        Account from = findAccount(fromNumber);
        Account to = findAccount(toNumber);
        from.withdraw(amount);
        to.deposit(amount);
    }
}
