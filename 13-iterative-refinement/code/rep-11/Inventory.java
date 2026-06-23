/*
 * Inventory.java — Chapter 13, Rep 11 (Two prompts, one bug, compare).
 * findItem(String name) compares strings with == (reference identity)
 * instead of .equals(), so a lookup by a freshly-built or non-interned
 * String fails to match. Provided as-is for the directive-vs-diagnostic
 * comparison rep. Deliberate LOGIC bug; compiles and runs.
 */
import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private final List<String> items = new ArrayList<>();

    public void add(String name) {
        items.add(name);
    }

    public boolean findItem(String name) {
        for (String item : items) {
            // BUG: == compares references, not contents. Use item.equals(name).
            if (item == name) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.add("sword");
        // Build a String that is equal but not the same reference:
        String query = new String("sword");
        System.out.println("findItem(sword) = " + inv.findItem(query) + " (should be true)");
    }
}
