// Luhn.java — the "precise prompt" output from Chapter 10, §10.8.
// A utility class that validates a credit-card number via the Luhn checksum.
// Every decision (static utility, throw-on-bad-input, digit-only, length [12,19],
// no silent normalization) was specified by the prompt rather than guessed by the AI.
public final class Luhn {

    private Luhn() {}  // utility class

    public static boolean isValid(String number) {
        if (number == null) {
            throw new IllegalArgumentException("number must not be null");
        }
        int len = number.length();
        if (len < 12 || len > 19) {
            throw new IllegalArgumentException("length must be in [12, 19], got " + len);
        }
        int sum = 0;
        boolean doubleIt = false;
        for (int i = len - 1; i >= 0; i--) {
            char c = number.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("non-digit at position " + i + ": '" + c + "'");
            }
            int d = c - '0';
            if (doubleIt) {
                d *= 2;
                if (d >= 10) d -= 9;
            }
            sum += d;
            doubleIt = !doubleIt;
        }
        return sum % 10 == 0;
    }
}
