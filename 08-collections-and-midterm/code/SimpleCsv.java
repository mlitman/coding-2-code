/*
 * SimpleCsv.java — careful CSV line parsing/quoting, the Chapter 6 helper reused
 * for the Chapter 8 practice midterm sample solution. Handles double-quoted
 * fields that contain commas, and doubled "" as an escaped quote. Read AFTER
 * your timed run to compare against your own parser.
 */

import java.util.ArrayList;
import java.util.List;

public final class SimpleCsv {

    private SimpleCsv() { }   // utility class — no instances

    /**
     * Parse a single CSV line into its fields.
     * Supports quoted fields ("...") that may contain commas, and a doubled
     * quote ("") inside a quoted field meaning a literal quote character.
     */
    public static List<String> parseLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean inQuotes = false;
        int i = 0;
        while (i < line.length()) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        cur.append('"');   // escaped quote
                        i += 2;
                        continue;
                    }
                    inQuotes = false;
                    i++;
                } else {
                    cur.append(c);
                    i++;
                }
            } else {
                if (c == '"') {
                    inQuotes = true;
                    i++;
                } else if (c == ',') {
                    fields.add(cur.toString());
                    cur.setLength(0);
                    i++;
                } else {
                    cur.append(c);
                    i++;
                }
            }
        }
        fields.add(cur.toString());
        return fields;
    }

    /**
     * Render one field for output, quoting it if it contains a comma, a quote,
     * or a newline. A literal quote inside is doubled.
     */
    public static String quoteField(String field) {
        boolean needsQuotes = field.contains(",") || field.contains("\"")
                || field.contains("\n") || field.contains("\r");
        if (!needsQuotes) {
            return field;
        }
        String escaped = field.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }

    /** Join already-stringified fields into one CSV line, quoting as needed. */
    public static String joinLine(String... fields) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(quoteField(fields[i]));
        }
        return sb.toString();
    }
}
