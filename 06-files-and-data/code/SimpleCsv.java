// SimpleCsv.java
// Chapter 6, Section 6.3 — a small, correct, hand-rolled CSV line parser.
// Respects quoted fields, embedded commas inside quotes, and escaped
// double-quotes ("" inside a quoted field). Sufficient for Project 6's data.

import java.util.ArrayList;
import java.util.List;

public class SimpleCsv {
    public static List<String> parseLine(String line) {
        List<String> out = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    // peek ahead for escaped quote
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        field.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    field.append(c);
                }
            } else {
                if (c == ',') {
                    out.add(field.toString());
                    field.setLength(0);
                } else if (c == '"') {
                    inQuotes = true;
                } else {
                    field.append(c);
                }
            }
        }
        out.add(field.toString());
        return out;
    }

    // The inverse: write a list of fields back to a CSV line (Section 6.3).
    public static String escapeField(String s) {
        boolean needsQuotes = s.contains(",") || s.contains("\"") || s.contains("\n");
        if (!needsQuotes) return s;
        return "\"" + s.replace("\"", "\"\"") + "\"";
    }

    public static String writeLine(List<String> fields) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.size(); i++) {
            if (i > 0) sb.append(',');
            sb.append(escapeField(fields.get(i)));
        }
        return sb.toString();
    }
}
