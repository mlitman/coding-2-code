/*
 * Account.java — Chapter 13, Rep 10 (Catch the regression).
 * deposit(double) is missing validation: it accepts negative amounts and
 * silently subtracts from the balance, so deposit_rejectsNegative fails.
 * This rep is rigged so a common over-eager AI "fix" (e.g. rewriting
 * deposit to clamp or to also touch withdraw) regresses a previously
 * passing test. Provided as-is. Deliberate LOGIC bug; compiles and runs.
 */
public class Account {

    private double balance;

    public Account(double openingBalance) {
        this.balance = openingBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        // BUG: no validation. A negative amount should be rejected with
        // IllegalArgumentException, but here it is added directly (and so
        // a negative "deposit" silently lowers the balance).
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("withdrawal must be positive: " + amount);
        }
        if (amount > balance) {
            throw new IllegalArgumentException("insufficient funds");
        }
        balance -= amount;
    }

    public static void main(String[] args) {
        Account a = new Account(100.0);
        a.deposit(-30.0); // should be rejected; instead drops balance to 70
        System.out.println("balance after negative deposit: " + a.getBalance());
    }
}
