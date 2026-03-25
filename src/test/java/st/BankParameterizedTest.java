package st;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class BankParameterizedTest {

    @ParameterizedTest
    @ValueSource(doubles = {50.0, 100.0, 250.75})
    void testDepositValid(double amount) {
        BankAccount acc = new BankAccount("1", "Test", 100);
        acc.deposit(amount);
        assertTrue(acc.getBalance() > 100);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.5})
    void testDepositInvalid(double amount) {
        BankAccount acc = new BankAccount("1", "Test", 100);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(amount));
    }
}