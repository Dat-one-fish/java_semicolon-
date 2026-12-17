import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BankTest {

    private Bank bank;

    @BeforeEach
    void setUp() {
        bank = new Bank("  Test Bank  ");
        bank.registerCustomer("Aliyah", "Bello", "1111");
        bank.registerCustomer("Deo", "Okon", "2222");
        bank.deposit(1001, 500);
    }

    @Test
    void bankNameIsTrimmedAndRequired() {
        assertEquals("Test Bank", bank.getName());
        assertThrows(IllegalArgumentException.class, () -> new Bank(" "));
    }

    @Test
    void registerCustomerCreatesNumberedAccount() {
        Account account = bank.registerCustomer("Priest", "Ade", "3333");
        assertEquals(1003, account.getNumber());
        assertEquals("Priest Ade", account.getName());
        assertSame(account, bank.findAccount(1003));
    }

    @Test
    void failedRegistrationDoesNotUseUpANumber() {
        assertThrows(IllegalArgumentException.class, () -> bank.registerCustomer("", "Ade", "3333"));
        assertThrows(InvalidPinException.class, () -> bank.registerCustomer("Priest", "Ade", "1"));
        assertEquals(1003, bank.registerCustomer("Priest", "Ade", "3333").getNumber());
    }

    @Test
    void accountListCannotBeChangedFromOutside() {
        assertThrows(UnsupportedOperationException.class, () -> bank.getAccounts().clear());
    }

    @Test
    void withdrawTakesMoney() {
        bank.withdraw(1001, 200, "1111");
        assertEquals(300, bank.checkBalance(1001, "1111"));
    }

    @Test
    void transferMovesMoney() {
        bank.transfer(1001, 1002, 200, "1111");
        assertEquals(300, bank.checkBalance(1001, "1111"));
        assertEquals(200, bank.checkBalance(1002, "2222"));
    }

    @Test
    void failedTransfersChangeNothing() {
        assertThrows(InvalidPinException.class, () -> bank.transfer(1001, 1002, 10, "2222"));
        assertThrows(InsufficientFundsException.class, () -> bank.transfer(1001, 1002, 501, "1111"));
        assertThrows(InvalidAmountException.class, () -> bank.transfer(1001, 1002, -1, "1111"));
        assertThrows(IllegalArgumentException.class, () -> bank.transfer(1001, 9999, 10, "1111"));
        assertThrows(IllegalArgumentException.class, () -> bank.transfer(1001, 1001, 10, "1111"));
        assertEquals(500, bank.checkBalance(1001, "1111"));
        assertEquals(0, bank.checkBalance(1002, "2222"));
    }

    @Test
    void transferThatWouldOverflowIsRefunded() {
        bank.deposit(1002, Integer.MAX_VALUE);
        assertThrows(InvalidAmountException.class, () -> bank.transfer(1001, 1002, 10, "1111"));
        assertEquals(500, bank.checkBalance(1001, "1111"));
    }

    @Test
    void removeAccountNeedsCorrectPin() {
        assertThrows(InvalidPinException.class, () -> bank.removeAccount(1002, "0000"));
        assertEquals(2, bank.getAccounts().size());
        bank.removeAccount(1002, "2222");
        assertThrows(IllegalArgumentException.class, () -> bank.findAccount(1002));
    }

    @Test
    void removedNumberIsNotReused() {
        bank.removeAccount(1002, "2222");
        assertEquals(1003, bank.registerCustomer("Priest", "Ade", "3333").getNumber());
    }
}
