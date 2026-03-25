package st;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    void testAddAccountAndTotalAssets() {
        Bank bank = new Bank();

        bank.addAccount(new BankAccount("1", "A", 100));
        bank.addAccount(new BankAccount("2", "B", 200));

        assertEquals(300, bank.getTotalAssets());
    }

    @Test
    void testTransferSuccess() {
        Bank bank = new Bank();

        BankAccount a = new BankAccount("1", "A", 500);
        BankAccount b = new BankAccount("2", "B", 100);

        bank.transfer(a, b, 200);

        assertEquals(300, a.getBalance());
        assertEquals(300, b.getBalance());
    }

    @Test
    void testTransferFail() {
        Bank bank = new Bank();

        BankAccount a = new BankAccount("1", "A", 100);
        BankAccount b = new BankAccount("2", "B", 100);

        assertThrows(IllegalArgumentException.class, () ->
                bank.transfer(a, b, 200));

        assertEquals(100, a.getBalance());
        assertEquals(100, b.getBalance());
    }
}