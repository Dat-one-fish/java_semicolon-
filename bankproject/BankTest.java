import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankTest {

    @Test
    void bankHasName() {
        Bank bank = new Bank("Test Bank");
        assertEquals("Test Bank", bank.getName());
    }

    @Test
    void bankNameIsTrimmed() {
        Bank bank = new Bank("  Sunrise  ");
        assertEquals("Sunrise", bank.getName());
    }

    @Test
    void newBankHasNoAccounts() {
        Bank bank = new Bank("Test Bank");
        assertTrue(bank.getAccounts().isEmpty());
    }

    @Test
    void nullBankNameIsRejected() {
        try {
            new Bank(null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void emptyBankNameIsRejected() {
        try {
            new Bank("");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void blankBankNameIsRejected() {
        try {
            new Bank(" ");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void createAccountStoresOwnerAndBalance() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        assertEquals("Aliyah", aliyah.getOwnerName());
        assertEquals(500, aliyah.getBalance());
    }

    @Test
    void firstAccountNumberIs1001() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        assertEquals(1001, aliyah.getAccountNumber());
    }

    @Test
    void accountNumbersGoUpByOne() {
        Bank bank = new Bank("Test Bank");
        bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        assertEquals(1002, deo.getAccountNumber());
    }

    @Test
    void createdAccountsAreInTheList() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        List<Account> accounts = bank.getAccounts();
        assertEquals(2, accounts.size());
        assertTrue(accounts.contains(aliyah));
        assertTrue(accounts.contains(deo));
    }

    @Test
    void sameOwnerCanHaveTwoAccounts() {
        Bank bank = new Bank("Test Bank");
        Account first = bank.createAccount("Aliyah", 500);
        Account second = bank.createAccount("Aliyah", 0);
        assertNotEquals(first.getAccountNumber(), second.getAccountNumber());
        assertEquals(2, bank.getAccounts().size());
    }

    @Test
    void invalidOwnerDoesNotCreateAccount() {
        Bank bank = new Bank("Test Bank");
        try {
            bank.createAccount("", 0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(0, bank.getAccounts().size());
    }

    @Test
    void negativeStartingBalanceDoesNotCreateAccount() {
        Bank bank = new Bank("Test Bank");
        try {
            bank.createAccount("Priest", -1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(0, bank.getAccounts().size());
    }

    @Test
    void failedCreateDoesNotUseUpANumber() {
        Bank bank = new Bank("Test Bank");
        try {
            bank.createAccount("", 0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        Account priest = bank.createAccount("Priest", 0);
        assertEquals(1001, priest.getAccountNumber());
    }

    @Test
    void accountListCannotBeChangedFromOutside() {
        Bank bank = new Bank("Test Bank");
        bank.createAccount("Aliyah", 500);
        List<Account> accounts = bank.getAccounts();
        try {
            accounts.clear();
            fail("Expected UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            assertNotNull(e);
        }
        assertEquals(1, bank.getAccounts().size());
    }

    @Test
    void findAccountReturnsTheRightAccount() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        assertSame(aliyah, bank.findAccount(1001));
        assertSame(deo, bank.findAccount(1002));
    }

    @Test
    void findMissingAccountIsRejected() {
        Bank bank = new Bank("Test Bank");
        bank.createAccount("Aliyah", 500);
        try {
            bank.findAccount(9999);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void findAccountInEmptyBankIsRejected() {
        Bank bank = new Bank("Test Bank");
        try {
            bank.findAccount(1001);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void transferMovesMoney() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        bank.transfer(1001, 1002, 200);
        assertEquals(300, aliyah.getBalance());
        assertEquals(300, deo.getBalance());
    }

    @Test
    void transferWholeBalance() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        bank.transfer(1001, 1002, 500);
        assertEquals(0, aliyah.getBalance());
        assertEquals(600, deo.getBalance());
    }

    @Test
    void transferWorksInBothDirections() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        bank.transfer(1001, 1002, 100);
        bank.transfer(1002, 1001, 50);
        assertEquals(450, aliyah.getBalance());
        assertEquals(150, deo.getBalance());
    }

    @Test
    void transferKeepsTotalMoneyTheSame() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        bank.transfer(1001, 1002, 123);
        assertEquals(600, aliyah.getBalance() + deo.getBalance());
    }

    @Test
    void transferWithTooLittleMoneyChangesNothing() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        try {
            bank.transfer(1001, 1002, 501);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(500, aliyah.getBalance());
        assertEquals(100, deo.getBalance());
    }

    @Test
    void transferOfZeroChangesNothing() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        try {
            bank.transfer(1001, 1002, 0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(500, aliyah.getBalance());
        assertEquals(100, deo.getBalance());
    }

    @Test
    void negativeTransferChangesNothing() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        try {
            bank.transfer(1001, 1002, -50);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(500, aliyah.getBalance());
        assertEquals(100, deo.getBalance());
    }

    @Test
    void transferFromMissingAccountIsRejected() {
        Bank bank = new Bank("Test Bank");
        Account deo = bank.createAccount("Deo", 100);
        try {
            bank.transfer(9999, 1001, 10);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(100, deo.getBalance());
    }

    @Test
    void transferToMissingAccountChangesNothing() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        try {
            bank.transfer(1001, 9999, 10);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(500, aliyah.getBalance());
    }

    @Test
    void transferToSameAccountIsRejected() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        try {
            bank.transfer(1001, 1001, 10);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(500, aliyah.getBalance());
    }

    @Test
    void cannotTransferFromEmptyAccount() {
        Bank bank = new Bank("Test Bank");
        bank.createAccount("Aliyah", 500);
        bank.createAccount("Priest", 0);
        try {
            bank.transfer(1002, 1001, 1);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void manySmallTransfers() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        for (int i = 0; i < 10; i++) {
            bank.transfer(1001, 1002, 10);
        }
        assertEquals(400, aliyah.getBalance());
        assertEquals(200, deo.getBalance());
    }

    @Test
    void transfersAcrossThreeAccounts() {
        Bank bank = new Bank("Test Bank");
        Account aliyah = bank.createAccount("Aliyah", 500);
        Account deo = bank.createAccount("Deo", 100);
        Account priest = bank.createAccount("Priest", 0);
        bank.transfer(1001, 1002, 100);
        bank.transfer(1002, 1003, 150);
        assertEquals(400, aliyah.getBalance());
        assertEquals(50, deo.getBalance());
        assertEquals(150, priest.getBalance());
    }
}
