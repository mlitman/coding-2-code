// Reps1to3.java — "Read the Body, Write the Spec" (exercises.md Reps 1–3).
// Three bodies with NO Javadoc, on purpose: your rep is to write the contract
// for each by reading the body. gcd (pure function), addUnique (mutator), and
// sizeOf (a method whose name lies). Provided as-is for the spec-writing reps.
import java.util.ArrayList;
import java.util.List;

public class Reps1to3 {

    // Rep 1 — Spec a Pure Function.
    // Things to think about: negative inputs? gcd(0, 0)?
    public static int gcd(int a, int b) {
        if (b == 0) return Math.abs(a);
        return gcd(b, a % b);
    }

    // Rep 2 — Spec a Mutator.
    // What does the return value mean? What's the postcondition on `members`
    // when the return is true vs. false? Is "null returns false" the right contract?
    private final List<String> members = new ArrayList<>();

    public boolean addUnique(String name) {
        if (name == null) return false;
        if (members.contains(name)) return false;
        members.add(name);
        return true;
    }

    // Rep 3 — Spec a Method That Lies.
    // The name says "sizeOf"; the body counts non-whitespace characters.
    // Spec the actual behavior, then suggest a better name.
    public int sizeOf(String s) {
        int n = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isWhitespace(s.charAt(i))) n++;
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println("gcd(48, 18)        -> " + gcd(48, 18));      // 6
        System.out.println("gcd(-12, 8)        -> " + gcd(-12, 8));      // 4
        System.out.println("gcd(0, 0)          -> " + gcd(0, 0));        // 0

        Reps1to3 r = new Reps1to3();
        System.out.println("addUnique(\"Ada\")   -> " + r.addUnique("Ada"));   // true
        System.out.println("addUnique(\"Ada\")   -> " + r.addUnique("Ada"));   // false (dup)
        System.out.println("addUnique(null)    -> " + r.addUnique(null));      // false

        System.out.println("sizeOf(\"a b c\")    -> " + r.sizeOf("a b c"));     // 3
    }
}
