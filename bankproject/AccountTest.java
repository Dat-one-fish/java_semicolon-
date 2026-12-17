import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AccountTest {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account("Aliyah Bello", "1234", 1);
    }

    @Test
    void newAccountHasCorrectDetails() {
        assertEquals("Aliyah Bello", account.getName());
        assertEquals(1, account.getNumber());
        assertEquals(0, account.checkBalance("1234"));
    }

    @Test
    void blankNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Account(" ", "1234", 2));
        assertThrows(IllegalArgumentException.class, () -> new Account(null, "1234", 2));
    }

    @Test
    void badPinFormatIsRejected() {
        assertThrows(InvalidPinException.class, () -> new Account("Deo", null, 2));
        assertThrows(InvalidPinException.class, () -> new Account("Deo", "12", 2));
        assertThrows(InvalidPinException.class, () -> new Account("Deo", "abcd", 2));
    }

    @Test
    void depositsAddUp() {
        account.deposit(10);
        account.deposit(20);
        assertEquals(30, account.checkBalance("1234"));
    }

    @Test
    void zeroNegativeAndOverflowingDepositsAreRejected() {
        assertThrows(InvalidAmountException.class, () -> account.deposit(0));
        assertThrows(InvalidAmountException.class, () -> account.deposit(-5));
        account.deposit(1);
        assertThrows(InvalidAmountException.class, () -> account.deposit(Integer.MAX_VALUE));
        assertEquals(1, account.checkBalance("1234"));
    }

    @Test
    void canWithdrawWholeBalance() {
        account.deposit(100);
        account.withdraw(100, "1234");
        assertEquals(0, account.checkBalance("1234"));
    }

    @Test
    void badWithdrawalsKeepBalance() {
        account.deposit(100);
        assertThrows(InvalidAmountException.class, () -> account.withdraw(0, "1234"));
        assertThrows(InsufficientFundsException.class, () -> account.withdraw(101, "1234"));
        assertThrows(InvalidPinException.class, () -> account.withdraw(10, "0000"));
        assertEquals(100, account.checkBalance("1234"));
    }

    @Test
    void wrongPinCannotCheckBalance() {
        assertThrows(InvalidPinException.class, () -> account.checkBalance("0000"));
    }

    @Test
    void toStringDoesNotShowPin() {
        assertFalse(account.toString().contains("1234"));
    }
}
