/*
 * AccountLedger.java — Chapter 13, Rep 5 (Rewriting half the class).
 * A 5-method class. Only withdraw(double) is buggy: it allows the
 * balance to go negative instead of rejecting an overdraft. The other
 * four methods are correct. Provided as-is to teach scoped prompting —
 * "modify only withdraw". Deliberate LOGIC bug; it compiles and runs.
 */
public class AccountLedger {

    private double balance;

    public AccountLedger(double openingBalance) {
        this.balance = openingBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("deposit must be positive: " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("withdrawal must be positive: " + amount);
        }
        // BUG: no overdraft check. Should reject when amount > balance.
        balance -= amount;
    }

    public boolean isOverdrawn() {
        return balance < 0;
    }

    public static void main(String[] args) {
        AccountLedger a = new AccountLedger(100.0);
        a.withdraw(150.0); // should be rejected, but is silently allowed
        System.out.println("balance after over-withdraw: " + a.getBalance());
        System.out.println("isOverdrawn: " + a.isOverdrawn());
    }
}
