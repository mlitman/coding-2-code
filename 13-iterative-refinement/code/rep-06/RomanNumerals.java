/*
 * RomanNumerals.java — Chapter 13, Rep 6 (Show the test in the prompt).
 * toRoman(int) builds the numeral by additive subtraction of the simple
 * symbols only (M, D, C, L, X, V, I). It produces correct output for
 * values without subtractive notation but emits "IIII" for 4, "VIIII"
 * for 9, "XXXX" for 40, etc. Deliberate LOGIC bug; compiles and runs.
 */
public class RomanNumerals {

    public static String toRoman(int n) {
        if (n <= 0 || n > 3999) {
            throw new IllegalArgumentException("out of range (1..3999): " + n);
        }
        // BUG: missing the subtractive pairs 900/400/90/40/9/4.
        int[] values =   { 1000, 500, 100, 50, 10, 5, 1 };
        String[] syms =  { "M",  "D", "C", "L", "X", "V", "I" };
        StringBuilder sb = new StringBuilder();
        int remaining = n;
        for (int i = 0; i < values.length; i++) {
            while (remaining >= values[i]) {
                sb.append(syms[i]);
                remaining -= values[i];
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("4  -> " + toRoman(4) + "  (should be IV)");
        System.out.println("9  -> " + toRoman(9) + "  (should be IX)");
        System.out.println("14 -> " + toRoman(14) + " (should be XIV)");
        System.out.println("40 -> " + toRoman(40) + " (should be XL)");
    }
}
