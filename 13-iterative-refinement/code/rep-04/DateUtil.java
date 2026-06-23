/*
 * DateUtil.java — Chapter 13, Rep 4 (Hallucinated API).
 * Provided as-is for the API-constraint rep. parseDate(String) calls
 * LocalDate.fromString(s), which DOES NOT EXIST in java.time. The
 * correct method is LocalDate.parse(s). This file is INTENTIONALLY
 * UNCOMPILABLE — the informative compile error is the whole point of
 * the rep. Drive it to green by constraining the AI to real java.time.
 */
import java.time.LocalDate;

public class DateUtil {

    public static LocalDate parseDate(String s) {
        // BUG: LocalDate.fromString does not exist. Use LocalDate.parse.
        return LocalDate.fromString(s);
    }

    public static void main(String[] args) {
        System.out.println(parseDate("2026-05-24"));
    }
}
