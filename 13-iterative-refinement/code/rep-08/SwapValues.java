/*
 * SwapValues.java — Chapter 13, Rep 8 (Stop and write it).
 * swap(int[], int, int) is supposed to exchange two array elements but
 * omits the temp variable: it assigns a[i] = a[j] first, clobbering
 * a[i], so both slots end up holding the original a[j]. Provided as-is —
 * this rep has a ZERO-prompt budget; you type the one-line fix yourself.
 * Deliberate LOGIC bug; compiles and runs.
 */
public class SwapValues {

    public static void swap(int[] arr, int i, int j) {
        // BUG: no temp. a[i] is overwritten before it can be moved to a[j].
        arr[i] = arr[j];
        arr[j] = arr[i];
    }

    public static void main(String[] args) {
        int[] xs = { 10, 20, 30 };
        swap(xs, 0, 2);
        System.out.println(xs[0] + ", " + xs[1] + ", " + xs[2] + "  (should be 30, 20, 10)");
    }
}
