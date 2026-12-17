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

    public void deposit(int number, int amount) {
        findAccount(number).deposit(amount);
    }

    public void withdraw(int number, int amount, String pin) {
        findAccount(number).withdraw(amount, pin);
    }

    public void transfer(int fromNumber, int toNumber, int amount, String pin) {
        if (fromNumber == toNumber) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        Account from = findAccount(fromNumber);
        Account to = findAccount(toNumber);
        from.withdraw(amount, pin);
        try {
            to.deposit(amount);
        } catch (InvalidAmountException e) {
            from.deposit(amount);
            throw e;
        }
    }

    public int checkBalance(int number, String pin) {
        return findAccount(number).checkBalance(pin);
    }

    public Account registerCustomer(String firstName, String lastName, String pin) {
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("First and last name cannot be empty");
        }
        String fullName = firstName.trim() + " " + lastName.trim();
        Account account = new Account(fullName, pin, nextAccountNumber);
        accounts.add(account);
        nextAccountNumber++;
        return account;
    }

    public void removeAccount(int number, String pin) {
        Account account = findAccount(number);
        account.checkBalance(pin); // throws if the PIN is wrong
        accounts.remove(account);
    }

    public Account findAccount(int number) {
        for (Account account : accounts) {
            if (account.getNumber() == number) {
                return account;
            }
        }
        throw new IllegalArgumentException("Account not found: " + number);
    }
}
