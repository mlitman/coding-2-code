/*
 * Factorial.java — Chapter 13, Rep 1 (Off-by-one in a factorial).
 * Provided as-is for the "drive AI to green" rep: the loop uses
 * `i < n` where it should use `i <= n`, so factorial(n) is too small
 * by a factor of n. Deliberate LOGIC bug — it compiles and runs.
 */
public class Factorial {

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative: " + n);
        }
        long result = 1;
        // BUG: should be i <= n. As written, the final factor n is skipped.
        for (int i = 1; i < n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("factorial(0) = " + factorial(0));
        System.out.println("factorial(1) = " + factorial(1));
        System.out.println("factorial(5) = " + factorial(5) + "  (correct answer is 120)");
    }
}
