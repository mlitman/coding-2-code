/*
 * CsvParser.java — Chapter 13, Rep 9 (Test as spec).
 * parseRow(String) splits a single CSV row into fields. It handles
 * unquoted fields correctly but BREAKS on quoted fields that contain
 * commas: it splits naively on every comma and never strips the
 * surrounding double-quotes. e.g. parseRow("a,\"b,c\",d") wrongly
 * yields [a, "b, c", d] (4 fields, quotes kept) instead of [a, b,c, d].
 * Provided as-is. Deliberate LOGIC bug; compiles and runs.
 */
import java.util.Arrays;
import java.util.List;

public class CsvParser {

    public static List<String> parseRow(String row) {
        // BUG: naive split ignores quoting. A quoted field containing a
        // comma is incorrectly broken into multiple fields, and the
        // surrounding quotes are never removed.
        return Arrays.asList(row.split(","));
    }

    public static void main(String[] args) {
        System.out.println(parseRow("a,b,c"));         // [a, b, c]  (ok)
        System.out.println(parseRow("a,\"b,c\",d"));   // should be [a, b,c, d]
    }
}
