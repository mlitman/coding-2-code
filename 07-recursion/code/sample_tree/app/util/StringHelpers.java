package app.util;

// StringHelpers.java — the second .java file in app/util/, so the deepest
// directory in the tree contributes two files to the result, not one.
public class StringHelpers {
    public static String trimToEmpty(String s) {
        return s == null ? "" : s.trim();
    }

    public static boolean isBlank(String s) {
        return trimToEmpty(s).isEmpty();
    }
}
