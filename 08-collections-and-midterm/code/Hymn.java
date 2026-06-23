/*
 * Hymn.java — sample-solution domain record for the Chapter 8 practice midterm
 * (the "Hymnal Catalog" prompt in sample_midterm.txt). A validating record:
 * invalid hymns cannot be constructed. This is "validate at the door" (Ch. 6 +
 * Ch. 3) applied to the midterm shape. Read it AFTER your timed run, to compare.
 */

import java.util.Set;

/** An immutable hymn entry, validated at construction. */
public record Hymn(String title, String author, int year, String meter) {

    /** The five allowed meter-classes. */
    public static final Set<String> ALLOWED_METERS =
            Set.of("Common", "Long", "Short", "Irregular", "Chant");

    public Hymn {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must be non-blank");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("author must be non-blank");
        }
        if (year < 0) {
            throw new IllegalArgumentException("year must be non-negative, got " + year);
        }
        if (meter == null || !ALLOWED_METERS.contains(meter)) {
            throw new IllegalArgumentException(
                    "unknown meter: " + meter + " (allowed: " + ALLOWED_METERS + ")");
        }
    }
}
