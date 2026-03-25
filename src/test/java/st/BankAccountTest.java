package st;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    void testConstructorValid() {
        BankAccount acc = new BankAccount("1", "John", 100);
        assertEquals(100, acc.getBalance());
    }

    @Test
    void testConstructorNegative() {
        assertThrows(IllegalArgumentException.class, () ->
                new BankAccount("1", "John", -100));
    }

    @Test
    void testDepositValid() {
        BankAccount acc = new BankAccount("1", "John", 100);
        acc.deposit(50);
        assertEquals(150, acc.getBalance());
    }

    @Test
    void testDepositInvalid() {
        BankAccount acc = new BankAccount("1", "John", 100);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(-10));
    }

    @Test
    void testWithdrawValid() {
        BankAccount acc = new BankAccount("1", "John", 100);
        acc.withdraw(50);
        assertEquals(50, acc.getBalance());
    }

    @Test
    void testWithdrawFull() {
        BankAccount acc = new BankAccount("1", "John", 100);
        acc.withdraw(100);
        assertEquals(0, acc.getBalance());
    }

    @Test
    void testWithdrawInvalid() {
        BankAccount acc = new BankAccount("1", "John", 100);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(-10));
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(200));
    }
}