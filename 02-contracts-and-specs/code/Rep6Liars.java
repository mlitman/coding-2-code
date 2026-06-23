// Rep6Liars.java — "Find the Mismatch" (exercises.md Rep 6).
// Each method's Javadoc LIES about its body. Your rep: for each, name the
// discrepancy and decide whether you'd fix the spec or the body.
// Provided as-is for the spot-the-liar rep — the lies are intentional.
import java.util.ArrayList;
import java.util.List;

public class Rep6Liars {

    private final List<String> items = new ArrayList<>();
    private final List<String> members = new ArrayList<>();

    // (a) Doc says "sum of all POSITIVE numbers"; body sums ALL numbers.
    /**
     * Returns the sum of all positive numbers in the array.
     *
     * @param arr the array; must not be null
     * @return the sum of positive elements
     */
    public static int sumPositive(int[] arr) {
        int total = 0;
        for (int v : arr) total += v;
        return total;
    }

    // (b) Doc says "or null if the list is empty"; body throws on empty.
    /**
     * Removes and returns the first element of the list.
     *
     * @return the removed element, or null if the list is empty
     */
    public String popFirst() {
        return items.remove(0);
    }

    // (c) Doc says "unmodifiable view"; body returns the live internal list.
    /**
     * Returns an unmodifiable view of the underlying members list.
     */
    public List<String> getMembers() {
        return members;
    }

    public static void main(String[] args) {
        System.out.println("sumPositive({1,-2,3}) -> " + sumPositive(new int[]{1, -2, 3}));
        // Body actually returns 2, not 4 — it sums everything, not just positives.

        Rep6Liars r = new Rep6Liars();
        r.members.add("Ada");
        System.out.println("getMembers() -> " + r.getMembers());
        // This list is live, not unmodifiable — mutating it corrupts the object.
    }
}
