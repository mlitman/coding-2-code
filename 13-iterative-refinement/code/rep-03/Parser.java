/*
 * Parser.java — Chapter 13, Rep 3 (Oscillating fix).
 * Provided as-is for the loop-breaking rep. parse(String) splits on
 * commas. As written, parse("") returns ["" ] (a one-element list with
 * an empty string) instead of the empty list. The naive "fix" of
 * returning List.of() on empty input then breaks parse("a"); the
 * joint-constraint prompt (Template 4) is what breaks the oscillation.
 * Deliberate LOGIC bug — it compiles and runs.
 */
import java.util.List;

public class Parser {

    public static List<String> parse(String input) {
        // BUG: "".split(",") yields a single-element array [""], so parse("")
        // returns [""] instead of []. Special-casing only the empty string
        // tends to oscillate with the single-token case during a careless fix.
        String[] tokens = input.split(",");
        return List.of(tokens);
    }

    public static void main(String[] args) {
        System.out.println("parse(\"\")  = " + parse(""));      // [] expected, prints []? no -> [ ]
        System.out.println("parse(\"a\") = " + parse("a"));     // [a] expected
        System.out.println("parse(\"a,b\") = " + parse("a,b")); // [a, b] expected
    }
}
