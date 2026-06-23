// JsonOut.java
// Chapter 6, Section 6.4 — a tiny, hand-rolled JSON writer for the catechism
// shape (an array of {number, question, answer} objects). Handles the JSON
// string escaping a correct writer must do (backslash, quote, newline, tab).

import java.util.List;

public class JsonOut {
    public static String escape(String s) {
        StringBuilder sb = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            switch (c) {
                case '\\' -> sb.append("\\\\");
                case '"'  -> sb.append("\\\"");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default   -> sb.append(c);
            }
        }
        sb.append("\"");
        return sb.toString();
    }

    public record Entry(int number, String question, String answer) {}

    public static String writeAll(List<Entry> entries) {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < entries.size(); i++) {
            Entry e = entries.get(i);
            sb.append("  {");
            sb.append(" \"number\": ").append(e.number()).append(",");
            sb.append(" \"question\": ").append(escape(e.question())).append(",");
            sb.append(" \"answer\": ").append(escape(e.answer()));
            sb.append(" }");
            if (i < entries.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]\n");
        return sb.toString();
    }
}
