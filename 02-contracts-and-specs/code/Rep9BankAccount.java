// Rep9BankAccount.java — "The Constructor Invariant" (exercises.md Rep 9).
// This constructor establishes some state but FAILS to establish the invariants
// it should (owner != null; a sensible balance floor). No precondition checks,
// no Javadoc. Your rep: name the missing invariant, add the precondition checks,
// and write the corrected Javadoc. Provided as-is for the invariant rep.
public class Rep9BankAccount {

    private final String owner;
    private double balance;

    public Rep9BankAccount(String owner, double startingBalance) {
        this.owner = owner;
        this.balance = startingBalance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        // As written, both of these "succeed" — that's the bug. The constructor
        // accepts a null owner and a negative starting balance with no complaint.
        Rep9BankAccount good = new Rep9BankAccount("Grace", 100.0);
        System.out.println("owner=" + good.getOwner() + " balance=" + good.getBalance());

        Rep9BankAccount bad = new Rep9BankAccount(null, -50.0);
        System.out.println("owner=" + bad.getOwner() + " balance=" + bad.getBalance());
    }
}
