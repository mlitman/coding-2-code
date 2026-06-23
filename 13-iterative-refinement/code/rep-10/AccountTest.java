/*
 * AccountTest.java — Chapter 13, Rep 10. JUnit 5 test suite (4 tests).
 * deposit_rejectsNegative fails against the provided Account; the rest
 * pass. After your fix, re-run the FULL suite — a careless AI fix may
 * regress deposit_addsToBalance or withdraw_decreasesBalance. Do not edit.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    @Test
    void deposit_addsToBalance() {
        Account a = new Account(100.0);
        a.deposit(25.0);
        assertEquals(125.0, a.getBalance());
    }

    @Test
    void deposit_rejectsNegative() {
        Account a = new Account(100.0);
        assertThrows(IllegalArgumentException.class, () -> a.deposit(-30.0));
    }

    @Test
    void withdraw_decreasesBalance() {
        Account a = new Account(100.0);
        a.withdraw(40.0);
        assertEquals(60.0, a.getBalance());
    }

    @Test
    void deposit_acceptsZeroOrPositive_smallAmount() {
        Account a = new Account(0.0);
        a.deposit(0.01);
        assertEquals(0.01, a.getBalance());
    }
}
