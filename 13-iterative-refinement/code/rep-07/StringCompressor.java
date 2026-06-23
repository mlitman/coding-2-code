/*
 * StringCompressor.java — Chapter 13, Rep 7 (The rubber duck prompt).
 * compress(String) performs run-length encoding in the form
 * <char><count>, e.g. "aaabbc" -> "a3b2c1". BUG: it only appends the
 * count when the run length is greater than 1, so single-character runs
 * lose their "1" (e.g. "aabba" -> "a2b2a" instead of "a2b2a1").
 * Provided as-is; trace compress("aabba") to surface the bug.
 * Deliberate LOGIC bug; compiles and runs.
 */
public class StringCompressor {

    public static String compress(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        char current = input.charAt(0);
        int count = 1;
        for (int i = 1; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == current) {
                count++;
            } else {
                sb.append(current);
                // BUG: count only appended when > 1; single runs lose their "1".
                if (count > 1) {
                    sb.append(count);
                }
                current = c;
                count = 1;
            }
        }
        // flush the final run — same buggy condition
        sb.append(current);
        if (count > 1) {
            sb.append(count);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("aabba -> " + compress("aabba") + " (should be a2b2a1)");
        System.out.println("aaabbc -> " + compress("aaabbc") + " (should be a3b2c1)");
    }
}
