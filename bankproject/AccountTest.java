import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AccountTest {

    @Test
    void newAccountHasCorrectDetails() {
        Account account = new Account(1, "Aliyah", 100);
        assertEquals(1, account.getAccountNumber());
        assertEquals("Aliyah", account.getOwnerName());
        assertEquals(100, account.getBalance());
    }

    @Test
    void ownerNameIsTrimmed() {
        Account account = new Account(2, "  Deo  ", 0);
        assertEquals("Deo", account.getOwnerName());
    }

    @Test
    void zeroStartingBalanceIsAllowed() {
        Account account = new Account(2, "Deo", 0);
        assertEquals(0, account.getBalance());
    }

    @Test
    void nullOwnerNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Account(2, null, 0));
    }

    @Test
    void emptyOwnerNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Account(2, "", 0));
    }

    @Test
    void blankOwnerNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Account(2, "   ", 0));
    }

    @Test
    void negativeStartingBalanceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Account(2, "Deo", -1));
    }

    @Test
    void depositIncreasesBalance() {
        Account account = new Account(1, "Aliyah", 100);
        account.deposit(50);
        assertEquals(150, account.getBalance());
    }

    @Test
    void severalDepositsAddUp() {
        Account account = new Account(1, "Aliyah", 100);
        account.deposit(10);
        account.deposit(20);
        assertEquals(130, account.getBalance());
    }

    @Test
    void depositOfZeroIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
    }

    @Test
    void negativeDepositIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10));
    }

    @Test
    void failedDepositKeepsBalance() {
        Account account = new Account(1, "Aliyah", 100);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10));
        assertEquals(100, account.getBalance());
    }

    @Test
    void withdrawDecreasesBalance() {
        Account account = new Account(1, "Aliyah", 100);
        account.withdraw(40);
        assertEquals(60, account.getBalance());
    }

    @Test
    void canWithdrawWholeBalance() {
        Account account = new Account(1, "Aliyah", 100);
        account.withdraw(100);
        assertEquals(0, account.getBalance());
    }

    @Test
    void withdrawOfZeroIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
    }

    @Test
    void negativeWithdrawIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-5));
    }

    @Test
    void withdrawingTooMuchIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        assertThrows(IllegalStateException.class, () -> account.withdraw(101));
    }

    @Test
    void failedWithdrawKeepsBalance() {
        Account account = new Account(1, "Aliyah", 100);
        assertThrows(IllegalStateException.class, () -> account.withdraw(500));
        assertEquals(100, account.getBalance());
    }

    @Test
    void cannotWithdrawFromEmptyAccount() {
        Account account = new Account(2, "Deo", 0);
        assertThrows(IllegalStateException.class, () -> account.withdraw(1));
    }

    @Test
    void depositThenWithdrawGivesCorrectBalance() {
        Account account = new Account(1, "Aliyah", 100);
        account.deposit(50);
        account.withdraw(120);
        assertEquals(30, account.getBalance());
    }

    @Test
    void toStringShowsDetails() {
        Account account = new Account(1, "Aliyah", 100);
        String text = account.toString();
        assertTrue(text.contains("1"));
        assertTrue(text.contains("Aliyah"));
        assertTrue(text.contains("100"));
    }
}
