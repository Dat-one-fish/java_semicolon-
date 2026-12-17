public class Account {

    private final String name;
    private int balance;
    private final String pin;
    private final int number;

    public Account(String name, String pin, int number) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be empty");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new InvalidPinException("PIN must be exactly 4 digits");
        }
        this.name = name.trim();
        this.pin = pin;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public void deposit(int amount) {
        validateAmount(amount);
        if (amount > Integer.MAX_VALUE - balance) {
            throw new InvalidAmountException("Amount is too large");
        }
        balance += amount;
    }

    public void withdraw(int amount, String pin) {
        validatePin(pin);
        validateAmount(amount);
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough money in the account");
        }
        balance -= amount;
    }

    public int checkBalance(String pin) {
        validatePin(pin);
        return balance;
    }

    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
    }

    private void validatePin(String pin) {
        if (!this.pin.equals(pin)) {
            throw new InvalidPinException("Incorrect PIN");
        }
    }

    @Override
    public String toString() {
        return number + " | " + name;
    }
}
