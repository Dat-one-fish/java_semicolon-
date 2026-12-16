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
        try {
            new Account(2, null, 0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void emptyOwnerNameIsRejected() {
        try {
            new Account(2, "", 0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void blankOwnerNameIsRejected() {
        try {
            new Account(2, " ", 0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void negativeStartingBalanceIsRejected() {
        try {
            new Account(2, "Deo", -1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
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
        try {
            account.deposit(0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void negativeDepositIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        try {
            account.deposit(-10);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void failedDepositKeepsBalance() {
        Account account = new Account(1, "Aliyah", 100);
        try {
            account.deposit(-10);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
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
        try {
            account.withdraw(0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void negativeWithdrawIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        try {
            account.withdraw(-5);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void withdrawingTooMuchIsRejected() {
        Account account = new Account(1, "Aliyah", 100);
        try {
            account.withdraw(101);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void failedWithdrawKeepsBalance() {
        Account account = new Account(1, "Aliyah", 100);
        try {
            account.withdraw(500);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(100, account.getBalance());
    }

    @Test
    void cannotWithdrawFromEmptyAccount() {
        Account account = new Account(2, "Deo", 0);
        try {
            account.withdraw(1);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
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
