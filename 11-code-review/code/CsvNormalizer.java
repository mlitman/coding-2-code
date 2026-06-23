// CsvNormalizer.java — bug-hunt-1 for Project 11 (Theme: data processing).
// Spec the AI was given: "Given a list of raw strings, return a new list where each
// string has leading/trailing whitespace removed and internal runs of whitespace
// collapsed to a single space. Drop strings that are blank after normalizing. Reject a
// null list; a null element should be treated as a blank string and dropped."
// Provided as-is for the bug hunt — contains planted AI-shaped bugs. Do NOT clean it up.
import java.util.ArrayList;
import java.util.List;

public class CsvNormalizer {

    /**
     * Normalizes a list of raw CSV-ish strings.
     * Per the spec: trim ends, collapse internal whitespace runs to one space,
     * drop entries that are blank after normalizing.
     */
    public static List<String> normalize(List<String> rows) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < rows.size(); i++) {
            String row = rows.get(i);
            // Planted bug (null-handling): a null element NPEs here instead of being
            // treated as blank-and-dropped, even though the spec calls for that.
            String cleaned = collapse(row.trim());
            if (cleaned.length() > 0) {
                result.add(cleaned);
            }
        }
        return result;
    }

    // Collapses internal runs of whitespace to a single space.
    private static String collapse(String s) {
        StringBuilder sb = new StringBuilder();
        boolean lastWasSpace = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // Planted bug (plausible-but-wrong): only literal ' ' is treated as
            // whitespace, so tabs and newlines survive and are never collapsed.
            if (c == ' ') {
                if (!lastWasSpace) {
                    sb.append(' ');
                }
                lastWasSpace = true;
            } else {
                sb.append(c);
                lastWasSpace = false;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        List<String> rows = new ArrayList<>();
        rows.add("  hello   world  ");
        rows.add("clean");
        rows.add("   ");
        for (String r : normalize(rows)) {
            System.out.println("[" + r + "]");
        }
    }
}
