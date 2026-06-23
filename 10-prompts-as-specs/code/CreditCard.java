// CreditCard.java — the "vague prompt" output from Chapter 10, §10.8.
// This is what a one-sentence prompt ("Write code that checks credit card numbers")
// typically produces: half-right, riddled with unstated assumptions.
// Provided as-is for the Two-Prompts-Two-Outcomes worked example — do NOT clean it up.
// Known weak spot: Character.getNumericValue returns negative values for non-digit
// characters, but this code never checks that a character is a digit first.
import java.util.*;

public class CreditCard {
    public boolean isValid(String number) {
        if (number == null) return false;
        number = number.replaceAll(" ", "").replaceAll("-", "");
        if (number.length() < 13 || number.length() > 19) return false;
        // ... Luhn check ...
        int sum = 0;
        boolean alternate = false;
        for (int i = number.length() - 1; i >= 0; i--) {
            int n = Character.getNumericValue(number.charAt(i));
            if (alternate) {
                n *= 2;
                if (n > 9) n = (n % 10) + 1;
            }
            sum += n;
            alternate = !alternate;
        }
        return sum % 10 == 0;
    }
}
